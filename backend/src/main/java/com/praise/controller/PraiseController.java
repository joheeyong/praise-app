package com.praise.controller;

import com.praise.config.HtmlSanitizer;
import com.praise.dto.PraiseRequest;
import com.praise.entity.Praise;
import com.praise.service.PraiseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/praises")
@RequiredArgsConstructor
public class PraiseController {

    private final PraiseService praiseService;

    @PostMapping
    public ResponseEntity<Praise> create(@Valid @RequestBody PraiseRequest request) {
        Praise praise = new Praise();
        praise.setSender(HtmlSanitizer.sanitize(request.getSender().trim()));
        praise.setReceiver(HtmlSanitizer.sanitize(request.getReceiver().trim()));
        praise.setMessage(HtmlSanitizer.sanitize(request.getMessage().trim()));
        return ResponseEntity.ok(praiseService.create(praise));
    }

    @GetMapping
    public ResponseEntity<List<Praise>> getAll() {
        return ResponseEntity.ok(praiseService.getAll());
    }

    @GetMapping("/receiver/{receiver}")
    public ResponseEntity<List<Praise>> getByReceiver(@PathVariable String receiver) {
        return ResponseEntity.ok(praiseService.getByReceiver(receiver));
    }
}
