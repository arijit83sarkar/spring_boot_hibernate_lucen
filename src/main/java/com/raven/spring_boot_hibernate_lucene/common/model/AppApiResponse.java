package com.raven.spring_boot_hibernate_lucene.common.model;

public record AppApiResponse<T>(
        String code,
        T data,
        String message
) {
}
