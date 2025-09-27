package org.example.infrastructure.payload.pagination;

import org.example.domaine.enums.SortDirectionEnum;

/**
 * PagedRequest
 *
 * @param <T> Template Clazz
 * @author f.ghemari
 * @version 1.1
 */
public class PagedRequest<T> {
    private int size;
    private int page;
    private SortDirectionEnum sort;
    private T filter;

}
