package org.otabek.dao.parameters;

import org.otabek.entity.Tablewares;

public interface Parameter<E extends Tablewares> {
    boolean test(E tablewares);
}
