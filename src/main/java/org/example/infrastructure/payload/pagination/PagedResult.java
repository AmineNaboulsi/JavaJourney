package org.example.infrastructure.payload.pagination;

import java.util.List;

/**
 * PagedResult
 *
 * @param <T> Template Clazz
 * @author f.ghemari
 * @version 1.1
 */
public class PagedResult<T> {
    private int page; // current page
    private int size; // current size
    private long totalElements; // total of elements
    private int totalPages; // total pages
    private boolean last;// is last page ?
    private boolean first;
    private List<T> entities; // db entities

    public PagedResult() {}
    public PagedResult(List<T> entities, int page, int size, long totalElements) {
        this.entities = entities;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = (int) Math.ceil((double) totalElements / size);
        this.last = page >= (totalPages - 1);
        this.first = page == 0;
    }

    /**
     * Display the paged results with pagination information
     */
    public void Display() {
        Display(true, true);
    }

    /**
     * Display the paged results with optional components
     * @param showHeader Whether to show pagination header
     * @param showFooter Whether to show pagination footer
     */
    public void Display(boolean showHeader, boolean showFooter) {
        if (showHeader) {
            displayHeader();
        }

        displayEntities();

        if (showFooter) {
            displayFooter();
        }
    }

    /**
     * Display pagination header with summary information
     */
    private void displayHeader() {
        System.out.println("=".repeat(60));
        System.out.printf("📄 Page %d of %d | Showing %d of %d total items%n",
                page + 1, totalPages, entities.size(), totalElements);
        System.out.println("=".repeat(60));
    }

    /**
     * Display the entities in the current page
     */
    private void displayEntities() {
        if (entities == null || entities.isEmpty()) {
            System.out.println("No items to display.");
            return;
        }

        for (int i = 0; i < entities.size(); i++) {
            int globalIndex = (page * size) + i + 1;
            System.out.printf("%d. %s%n", globalIndex, entities.get(i));
        }
    }

    /**
     * Display pagination footer with navigation info
     */
    private void displayFooter() {
        System.out.println("-".repeat(60));

        // Navigation indicators
        StringBuilder nav = new StringBuilder();
        nav.append("Navigation: ");

        if (!first) {
            nav.append("⬅️  Previous");
        } else {
            nav.append("   (First Page)");
        }

        nav.append(" | ");

        if (!last) {
            nav.append("Next ➡️");
        } else {
            nav.append("(Last Page)");
        }

        System.out.println(nav.toString());

        // Page indicators
        displayPageIndicators();
        System.out.println("-".repeat(60));
    }

    /**
     * Display page number indicators (like: [1] 2 3 ... 10)
     */
    private void displayPageIndicators() {
        if (totalPages <= 1) return;

        System.out.print("Pages: ");

        int start = Math.max(0, page - 2);
        int end = Math.min(totalPages - 1, page + 2);

        // Show first page if not in range
        if (start > 0) {
            System.out.print("1 ");
            if (start > 1) System.out.print("... ");
        }

        // Show page range
        for (int i = start; i <= end; i++) {
            if (i == page) {
                System.out.printf("[%d] ", i + 1);
            } else {
                System.out.printf("%d ", i + 1);
            }
        }

        // Show last page if not in range
        if (end < totalPages - 1) {
            if (end < totalPages - 2) System.out.print("... ");
            System.out.printf("%d ", totalPages);
        }

        System.out.println();
    }

    /**
     * Display compact summary (one line)
     */
    public void displaySummary() {
        System.out.printf("Page %d/%d (%d items) - %s%n",
                page + 1, totalPages, entities.size(),
                last ? "Last Page" : "More pages available");
    }

    // Getters and setters
    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
        this.first = page == 0;
        this.last = page >= (totalPages - 1);
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
        // Recalculate total pages when size changes
        if (totalElements > 0) {
            this.totalPages = (int) Math.ceil((double) totalElements / size);
            this.last = page >= (totalPages - 1);
        }
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
        this.totalPages = (int) Math.ceil((double) totalElements / size);
        this.last = page >= (totalPages - 1);
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
        this.last = page >= (totalPages - 1);
    }

    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public List<T> getEntities() {
        return entities;
    }

    public void setEntities(List<T> entities) {
        this.entities = entities;
    }

    /**
     * Check if there are more pages after current one
     * @return true if has next page
     */
    public boolean hasNext() {
        return !last;
    }

    /**
     * Check if there are pages before current one
     * @return true if has previous page
     */
    public boolean hasPrevious() {
        return !first;
    }

    /**
     * Get the number of elements in current page
     * @return number of elements
     */
    public int getNumberOfElements() {
        return entities != null ? entities.size() : 0;
    }
}
