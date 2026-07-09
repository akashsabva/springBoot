package com.codewithsky.store.PMS;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FestivalDiscountService implements DiscountService {

    @Value("${pms.defaultDiscount}")
    private int defaultDiscount;

    @Override
    public int calculateDiscount(Double price) {
        if (price > 1000)
            return 10;
        return defaultDiscount;
    }
}
