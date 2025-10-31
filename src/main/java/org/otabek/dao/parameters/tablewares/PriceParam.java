package org.otabek.dao.parameters.tablewares;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

import java.security.InvalidParameterException;
import java.util.Objects;

public record PriceParam<T extends Tablewares>(float price) implements Parameter<T> {
    public PriceParam {
        if (price < 0) {
            throw new InvalidParameterException("Price can not be less than 0");
        }
    }

    @Override
    public boolean test(T tableware) {
        return Objects.nonNull(tableware) &&  tableware.getPrice() == price;
    }
}