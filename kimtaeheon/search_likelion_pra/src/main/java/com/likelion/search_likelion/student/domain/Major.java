package com.likelion.search_likelion.student.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.likelion.search_likelion.exception.CustomException;
import com.likelion.search_likelion.exception.status.ErrorStatus;
import java.util.stream.Stream;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Major {
    COMPUTER_SCIENCE("컴퓨터공학"),
    BUSINESS("경영학");

    @JsonValue
    private final String description;

    @JsonCreator
    public static Major from(String value) {
        if (value == null) {
            return null;
        }
        return Stream.of(Major.values())
                .filter(major -> major.name().equals(value) || major.description.equals(value))
                .findFirst()
                .orElseThrow(() -> new CustomException(ErrorStatus.INVALID_MAJOR));
    }
}
