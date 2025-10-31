package org.otabek.dao.parameters.plate;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Plate;

import java.security.InvalidParameterException;
import java.util.Objects;

public record RadiusParam(float radius) implements Parameter<Plate> {
    public RadiusParam {
        if (radius < 0) {
            throw new InvalidParameterException("Radius can not be less than 0");
        }
    }

    @Override
    public boolean test(Plate plate) {
        return Objects.nonNull(plate) &&  plate.getRadius() == radius;
    }
}