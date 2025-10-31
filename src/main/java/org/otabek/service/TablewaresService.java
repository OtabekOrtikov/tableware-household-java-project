package org.otabek.service;

import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.entity.Tablewares;

import java.util.Collection;

public interface TablewaresService {
    <A extends Tablewares> Collection<A> find(SearchCriteria<A> criteria);

    Collection<Tablewares> findAll();
}
