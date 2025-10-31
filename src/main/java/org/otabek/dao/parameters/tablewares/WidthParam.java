package org.otabek.dao.parameters.tablewares;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

import java.security.InvalidParameterException;
import java.util.Objects;

public record WidthParam<T extends Tablewares>(float width) implements Parameter<T> {
    public WidthParam {
        if (width < 0) {
            throw new InvalidParameterException("Width can not be less than 0");
        }
    }

    @Override
    public boolean test(T tableware) {
        return Objects.nonNull(tableware) &&  tableware.getWidth() == width;
    }
}