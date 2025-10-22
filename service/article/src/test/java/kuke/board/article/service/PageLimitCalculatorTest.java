package kuke.board.article.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PageLimitCalculatorTest {

    @Test
    void calculatePageLimitTest() {
        calculatePateLimitTest(1L, 30L, 10L, 301L);
        calculatePateLimitTest(7L, 30L, 10L, 301L);
        calculatePateLimitTest(10L, 30L, 10L, 301L);
        calculatePateLimitTest(11L, 30L, 10L, 601L);
        calculatePateLimitTest(12L, 30L, 10L, 601L);
    }

    void calculatePateLimitTest(Long page, Long pageSize, Long movablePageCount, Long expected) {
        Long result = PageLimitCalculator.calculatePageLimit(page, pageSize, movablePageCount);
        assertThat(result).isEqualTo(expected);
    }
}