package com.praise.repository;

import com.praise.entity.Praise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PraiseRepository extends JpaRepository<Praise, Long> {
    List<Praise> findByReceiverOrderByCreatedAtDesc(String receiver);
    List<Praise> findAllByOrderByCreatedAtDesc();
}
