package com.praise.service;

import com.praise.entity.Praise;
import com.praise.repository.PraiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PraiseService {

    private final PraiseRepository praiseRepository;

    public Praise create(Praise praise) {
        return praiseRepository.save(praise);
    }

    public List<Praise> getAll() {
        return praiseRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Praise> getByReceiver(String receiver) {
        return praiseRepository.findByReceiverOrderByCreatedAtDesc(receiver);
    }
}
