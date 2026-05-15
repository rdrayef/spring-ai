package com.upf.readersblog.repository;

import com.upf.readersblog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByAuthorIdInOrderByCreatedAtDesc(List<Long> authorIds);
}
