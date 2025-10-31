package org.otabek.controller;

import org.otabek.dao.itemDAO.DAOFactory;
import org.otabek.dao.parameters.Parameter;
import org.otabek.dao.searchCriteria.CupCriteria;
import org.otabek.dao.searchCriteria.PlateCriteria;
import org.otabek.dao.searchCriteria.TeapotCriteria;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Cup;
import org.otabek.entity.itemCategory.Plate;
import org.otabek.entity.itemCategory.Teapot;
import org.otabek.service.ServiceFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public class ItemProvider {
    public Collection<Tablewares> findAll() {
        return ServiceFactory.INSTANCE.getTablewaresService().findAll();
    }

    public Collection<Tablewares> find(Parameter parameter) {
        Collection<Cup> cups = Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(Cup.class)).find(new CupCriteria().add(parameter));
        Collection<Plate> plates = Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(Plate.class)).find(new PlateCriteria().add(parameter));
        Collection<Teapot> teapots = Objects.requireNonNull(DAOFactory.CHECK_CLASS.getTablewaresDAO(Teapot.class)).find(new TeapotCriteria().add(parameter));

        Collection<Tablewares> collection = new ArrayList<>();
        collection.addAll(cups);
        collection.addAll(plates);
        collection.addAll(teapots);

        return collection;
    }

    public Collection<Tablewares> findCategory(Parameter parameter) {
        return new ArrayList<>(ServiceFactory.INSTANCE.getTablewaresService().find(new CupCriteria().add(parameter)));
    }
    public Collection<Tablewares> findRadius(Parameter parameter) {
        return new ArrayList<>(ServiceFactory.INSTANCE.getTablewaresService().find(new PlateCriteria().add(parameter)));
    }
    public Collection<Tablewares> findStyle(Parameter parameter) {
        return new ArrayList<>(ServiceFactory.INSTANCE.getTablewaresService().find(new TeapotCriteria().add(parameter)));
    }
}
