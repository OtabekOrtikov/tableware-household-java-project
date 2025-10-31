package org.otabek.dao.parameters.tablewares;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

import java.security.InvalidParameterException;
import java.util.Objects;

public record IdParam<T extends Tablewares>(int id) implements Parameter<T> {
    public IdParam {
        if (id < 0) {
            throw new InvalidParameterException("Id can not be less than 0");
        }
    }

    @Override
    public boolean test(T tableware) {
        return Objects.nonNull(tableware) &&  tableware.getId() == id;
    }
}
