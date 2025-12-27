package tn.sesame.saveat.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public final class PaginationUtils {
    private PaginationUtils() {}

    private static final int MAX_SIZE = 100;

    public static Pageable page(int page, int size) {
        page = Math.max(0, page);
        size = Math.min(Math.max(1, size), MAX_SIZE);
        return PageRequest.of(page, size);
    }
}

