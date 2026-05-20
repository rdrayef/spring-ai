package com.upf.readersblog.service;

import com.upf.readersblog.dto.recommendation.RecommendationResponse;
import com.upf.readersblog.entity.LibraryEntry;
import com.upf.readersblog.entity.Review;
import com.upf.readersblog.entity.User;
import com.upf.readersblog.repository.LibraryEntryRepository;
import com.upf.readersblog.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final AuthenticatedUserService authenticatedUserService;
    private final ReviewRepository reviewRepository;
    private final LibraryEntryRepository libraryEntryRepository;
    private final ObjectProvider<ChatClient.Builder> chatClientBuilderProvider;

    public RecommendationResponse generateRecommendations() {
        User currentUser = authenticatedUserService.getCurrentUser();
        List<Review> reviews = reviewRepository.findTop10ByAuthorIdOrderByUpdatedAtDesc(currentUser.getId());
        List<LibraryEntry> history = libraryEntryRepository.findByUserIdOrderByUpdatedAtDesc(currentUser.getId());

        String prompt = buildPrompt(currentUser, reviews, history);
        String responseText = askModel(prompt);
        List<String> titles = extractSuggestedTitles(reviews, history, currentUser.getFavoriteGenres());
        return new RecommendationResponse(responseText, titles);
    }

    private String askModel(String prompt) {
        ChatClient.Builder builder = chatClientBuilderProvider.getIfAvailable();
        if (builder == null) {
            return fallbackText();
        }

        try {
            return builder.build()
                    .prompt()
                    .user(prompt)
                    .call()
                    .content();
        } catch (Exception exception) {
            return fallbackText();
        }
    }

    private String buildPrompt(User user, List<Review> reviews, List<LibraryEntry> history) {
        return """
                You are a book recommendation assistant.
                Suggest 5 personalized book recommendations for this reader.
                Keep the answer concise and friendly.
                Include why each suggestion matches the reader.

                Favorite genres: %s
                Recently reviewed books: %s
                Reading history: %s
                """.formatted(
                user.getFavoriteGenres(),
                reviews.stream().map(review -> review.getBook().getTitle() + " (" + review.getRating() + "/5)").toList(),
                history.stream().map(entry -> entry.getBook().getTitle() + " - " + entry.getStatus()).toList()
        );
    }

    private String fallbackText() {
        return "Voici une selection simple basee sur vos genres favoris, vos lectures recentes et les livres que vous avez apprecies. Ajoutez plus d'avis pour des recommandations encore plus precises.";
    }

    private List<String> extractSuggestedTitles(List<Review> reviews, List<LibraryEntry> history, Set<String> favoriteGenres) {
        Set<String> titles = new LinkedHashSet<>();
        if (favoriteGenres != null) {
            favoriteGenres.stream()
                    .filter(genre -> genre != null && !genre.isBlank())
                    .forEach(genre -> titles.add("A new " + genre + " discovery"));
        }
        if (reviews != null) {
            reviews.stream()
                    .filter(review -> review.getBook() != null && review.getBook().getTitle() != null && !review.getBook().getTitle().isBlank())
                    .limit(2)
                    .forEach(review -> titles.add("If you liked " + review.getBook().getTitle() + ", try a similar modern classic"));
        }
        if (history != null) {
            history.stream()
                    .filter(entry -> entry.getBook() != null && entry.getBook().getTitle() != null && !entry.getBook().getTitle().isBlank())
                    .limit(2)
                    .forEach(entry -> titles.add("Readers who enjoy " + entry.getBook().getTitle() + " also like thoughtful literary fiction"));
        }
        if (titles.isEmpty()) {
            titles.add("The Midnight Library");
            titles.add("A Man Called Ove");
            titles.add("Atomic Habits");
        }
        return new ArrayList<>(titles).stream().limit(5).toList();
    }
}
