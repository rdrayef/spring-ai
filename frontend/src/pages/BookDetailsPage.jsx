import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

export default function BookDetailsPage() {
  const { bookId } = useParams();
  const [book, setBook] = useState(null);
  const [reviews, setReviews] = useState([]);
  const [review, setReview] = useState({ rating: 5, content: "" });

  const load = async () => {
    const [bookRes, reviewsRes] = await Promise.all([
      api.get(`/books/${bookId}`),
      api.get(`/reviews/book/${bookId}`)
    ]);
    setBook(bookRes.data);
    setReviews(reviewsRes.data);
  };

  useEffect(() => {
    load();
  }, [bookId]);

  const submitReview = async (event) => {
    event.preventDefault();
    await api.post("/reviews", {
      bookId: Number(bookId),
      rating: Number(review.rating),
      content: review.content
    });
    setReview({ rating: 5, content: "" });
    load();
  };

  if (!book) return null;

  return (
    <section>
      <PageHeader eyebrow={book.genre || "Book"} title={book.title} subtitle={`by ${book.author}`} />
      <div className="grid two-columns">
        <article className="card stack">
          <p>{book.description || "No description provided."}</p>
          <p className="muted">Published: {book.publishedYear || "Unknown"}</p>
        </article>

        <form className="card stack" onSubmit={submitReview}>
          <h3>Add your review</h3>
          <input type="number" min="1" max="5" value={review.rating} onChange={(e) => setReview({ ...review, rating: e.target.value })} />
          <textarea placeholder="What did you think?" value={review.content} onChange={(e) => setReview({ ...review, content: e.target.value })} />
          <button className="button" type="submit">
            Submit review
          </button>
        </form>
      </div>

      <div className="stack">
        {reviews.map((item) => (
          <article className="card" key={item.id}>
            <div className="post-meta">
              <strong>{item.authorUsername}</strong>
              <span className="tag">{item.rating}/5</span>
            </div>
            <p>{item.content}</p>
          </article>
        ))}
      </div>
    </section>
  );
}
