package org.otabek.test.dao;

import org.junit.Test;
import org.otabek.dao.TablewaresDAO;
import org.otabek.dao.itemDAO.CupDAO;
import org.otabek.dao.itemDAO.DAOFactory;
import org.otabek.dao.itemDAO.PlateDAO;
import org.otabek.dao.itemDAO.TeapotDAO;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Cup;
import org.otabek.entity.itemCategory.Plate;
import org.otabek.entity.itemCategory.Teapot;

import static org.junit.Assert.*;

public class DaoFactoryTest {

    @Test
    public void shouldReturnNullWhenUnknownClassIsPassed() {
        class T extends Tablewares {}
        TablewaresDAO<T> dao =
                DAOFactory.CHECK_CLASS.getTablewaresDAO(T.class);
        assertNull(dao);
    }

    @Test
    public void shouldReturnCupDao() {
        TablewaresDAO<Cup> dao = DAOFactory.CHECK_CLASS.getTablewaresDAO(Cup.class);
        assertNotNull(dao);
        assertTrue(dao instanceof CupDAO);
    }
    @Test
    public void shouldReturnPlateDao() {
        TablewaresDAO<Plate> dao = DAOFactory.CHECK_CLASS.getTablewaresDAO(Plate.class);
        assertNotNull(dao);
        assertTrue(dao instanceof PlateDAO);
    }
    @Test
    public void shouldReturnTeapotDao() {
        TablewaresDAO<Teapot> dao = DAOFactory.CHECK_CLASS.getTablewaresDAO(Teapot.class);
        assertNotNull(dao);
        assertTrue(dao instanceof TeapotDAO);
    }
}

