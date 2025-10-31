package org.otabek.dao.parameters.tablewares;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

import java.security.InvalidParameterException;
import java.util.Objects;

public record ColorParam<T extends Tablewares>(String color) implements Parameter<T> {
    public ColorParam {
        if (color == null || color.isBlank()) {
            throw new InvalidParameterException("Color cannot be empty");
        }
    }

    @Override
    public boolean test(T tableware) {
        return Objects.nonNull(tableware) && color.equals(tableware.getColor());
    }
}