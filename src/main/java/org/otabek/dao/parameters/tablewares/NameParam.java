package org.otabek.dao.parameters.tablewares;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

import java.security.InvalidParameterException;
import java.util.Objects;

public record NameParam<T extends Tablewares>(String name) implements Parameter<T> {
    public NameParam {
        if (name == null || name.isBlank()) {
            throw new InvalidParameterException("Name cannot be empty");
        }
    }

    @Override
    public boolean test(T tableware) {
        return Objects.nonNull(tableware) && name.equals(tableware.getName());
    }
}