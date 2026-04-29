package dev.vklimov.api.http.order;

public record OrderItemRequestDto(
        Long itemId,
        Integer quantity,
        String name
) {}
