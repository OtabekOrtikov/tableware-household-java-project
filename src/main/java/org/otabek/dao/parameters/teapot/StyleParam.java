package org.otabek.dao.parameters.teapot;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.itemCategory.Cup;
import org.otabek.entity.itemCategory.Teapot;

import java.security.InvalidParameterException;
import java.util.Objects;

public record StyleParam(String style) implements Parameter<Teapot> {
    public StyleParam {
        if (style == null || style.isBlank()) {
            throw new InvalidParameterException("Style can not be empty");
        }
    }

    @Override
    public boolean test(Teapot teapot) {
        return Objects.nonNull(teapot) && style.equals(teapot.getStyle());
    }
}