package org.otabek.dao.searchCriteria;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractCriteria<A extends Tablewares> implements SearchCriteria<A> {

    protected final Map<Class<?>, Parameter<A>> parameters = new HashMap<>();

    @Override
    public <F extends Parameter<A>> SearchCriteria<A> add(F parameter) {
        parameters.put(parameter.getClass(), parameter);
        return this;
    }

    @Override
    public boolean test(A tableware) {
        return parameters.values().stream().allMatch(i-> i.test(tableware));
    }
}

