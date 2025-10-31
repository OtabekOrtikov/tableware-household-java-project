package org.otabek.dao.itemDAO;

import org.otabek.dao.TablewaresDAO;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Cup;
import org.otabek.entity.itemCategory.Plate;
import org.otabek.entity.itemCategory.Teapot;

public enum DAOFactory {
    CHECK_CLASS;

    public <A extends Tablewares> TablewaresDAO getTablewaresDAO(Class<A> tablewareClass) {
        if (Cup.class.equals(tablewareClass)) {
            return new CupDAO();
        }
        if (Plate.class.equals(tablewareClass)) {
            return new PlateDAO();
        }
        if (Teapot.class.equals(tablewareClass)) {
            return new TeapotDAO();
        }

        return null;
    }
}
