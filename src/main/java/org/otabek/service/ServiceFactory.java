package org.otabek.service;

import org.otabek.dao.itemDAO.DAOFactory;
import org.otabek.dao.searchCriteria.CupCriteria;
import org.otabek.dao.searchCriteria.PlateCriteria;
import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.dao.searchCriteria.TeapotCriteria;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Cup;
import org.otabek.entity.itemCategory.Plate;
import org.otabek.entity.itemCategory.Teapot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public enum ServiceFactory {
    INSTANCE;

    public TablewaresService getTablewaresService() {
        return new TablewaresService() {
            @Override
            public <A extends Tablewares> Collection<A> find(SearchCriteria<A> criteria) {
                return Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(criteria.getTablewaresType()))
                        .find(criteria);
            }
            @Override
            public Collection<Tablewares> findAll() {
                return getTablewares();
            }

            private static Collection<Tablewares> getTablewares() {
                Collection<Cup> cups = Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(Cup.class)).find(new CupCriteria());
                Collection<Plate> plates = Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(Plate.class)).find(new PlateCriteria());
                Collection<Teapot> teapots = Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(Teapot.class)).find(new TeapotCriteria());

                Collection<Tablewares> collection = new ArrayList<>();
                collection.addAll(cups);
                collection.addAll(plates);
                collection.addAll(teapots);
                return collection;
            }
        };
    }

}