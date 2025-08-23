package com.raven.spring_boot_hibernate_lucene.core.controller;

import com.raven.spring_boot_hibernate_lucene.common.model.AppApiResponse;
import com.raven.spring_boot_hibernate_lucene.core.service.ArticleSearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(description = "API related to Article search.", name = "Article Search")
@RequestMapping("/article")
public class ArticleController {
    private final ArticleSearchService articleSearchService;

    @Autowired
    public ArticleController(ArticleSearchService articleSearchService) {
        this.articleSearchService = articleSearchService;
    }

    @Operation(summary = "Article search.", description = "Article search.")
    @PostMapping(value = "/v1/search")
    public ResponseEntity<AppApiResponse<String>> search(@RequestParam String keyword) {
        return new ResponseEntity<>(new AppApiResponse<>("SUCCESS", "", "Data fetched successfully."),
                HttpStatus.OK);
    }
}
