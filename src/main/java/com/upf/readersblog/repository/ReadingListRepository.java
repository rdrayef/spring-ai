package com.upf.readersblog.repository;

import com.upf.readersblog.entity.ReadingList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReadingListRepository extends JpaRepository<ReadingList, Long> {

    List<ReadingList> findByOwnerIdOrderByUpdatedAtDesc(Long ownerId);

    List<ReadingList> findByOwnerIdAndIsPublicTrueOrderByUpdatedAtDesc(Long ownerId);

    Optional<ReadingList> findByIdAndIsPublicTrue(Long id);
}
