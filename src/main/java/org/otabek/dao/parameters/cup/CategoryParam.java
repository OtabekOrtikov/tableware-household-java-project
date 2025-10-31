package org.otabek.dao.parameters.cup;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.itemCategory.Cup;

import java.security.InvalidParameterException;
import java.util.Objects;

public record CategoryParam(String category) implements Parameter<Cup> {
    public CategoryParam {
        if (category == null || category.isBlank()) {
            throw new InvalidParameterException("Category can not be empty");
        }
    }

    @Override
    public boolean test(Cup cup) {
        return Objects.nonNull(cup) && category.equals(cup.getCategory());
    }
}