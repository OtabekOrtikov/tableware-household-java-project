package org.otabek.dao;

import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.entity.Tablewares;

import java.util.Collection;

public interface TablewaresDAO<A extends Tablewares> {
    Collection<A> find(SearchCriteria<A> criteria);
}