package org.otabek.dao.searchCriteria;

import org.otabek.dao.parameters.Parameter;
import org.otabek.entity.Tablewares;

public interface SearchCriteria<A extends Tablewares> {
    Class<A> getTablewaresType();
    <P extends Parameter<A>> SearchCriteria<A> add(P parameter);
    boolean test(A tableware);
}