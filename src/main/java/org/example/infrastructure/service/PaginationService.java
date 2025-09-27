package org.example.infrastructure.service;

import org.example.infrastructure.payload.pagination.PagedResult;

import java.util.ArrayList;
import java.util.List;

public class PaginationService {

    /**
     * Create a sample paged result for demonstration
     * @param allItems All items to paginate
     * @param page Current page (0-based)
     * @param size Page size
     * @param <T> Type of items
     * @return PagedResult with the requested page
     */
    public static <T> PagedResult<T> createPagedResult(List<T> allItems, int page, int size) {
        if (allItems == null) {
            allItems = new ArrayList<>();
        }

        int totalElements = allItems.size();
        int startIndex = page * size;
        int endIndex = Math.min(startIndex + size, totalElements);

        List<T> pageItems;
        if (startIndex >= totalElements) {
            pageItems = new ArrayList<>();
        } else {
            pageItems = allItems.subList(startIndex, endIndex);
        }

        return new PagedResult<>(pageItems, page, size, totalElements);
    }

    /**
     * Example method showing pagination with sample data
     */
    public static void demonstratePagination() {
        // Create sample data
        List<String> allUsers = new ArrayList<>();
        for (int i = 1; i <= 25; i++) {
            allUsers.add("User" + i + " - user" + i + "@example.com");
        }

        int pageSize = 5;
        System.out.println("=== PAGINATION DEMONSTRATION ===\n");

        // Show different pages
        for (int page = 0; page < 3; page++) {
            System.out.printf("--- SHOWING PAGE %d ---\n", page + 1);
            PagedResult<String> pagedResult = createPagedResult(allUsers, page, pageSize);
            pagedResult.Display();
            System.out.println();
        }

        // Show last page
        int lastPage = (int) Math.ceil((double) allUsers.size() / pageSize) - 1;
        System.out.printf("--- SHOWING LAST PAGE (%d) ---\n", lastPage + 1);
        PagedResult<String> lastPageResult = createPagedResult(allUsers, lastPage, pageSize);
        lastPageResult.Display();
    }

}
