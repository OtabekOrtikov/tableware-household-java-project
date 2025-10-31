package org.otabek.test.dao;

import org.junit.Test;
import org.otabek.dao.itemDAO.TeapotDAO;
import org.otabek.dao.parameters.Parameter;
import org.otabek.dao.searchCriteria.TeapotCriteria;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Teapot;

import java.util.Comparator;
import java.util.function.IntFunction;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNotNull;

public class TeapotDaoTest {
    interface ParameterExtTest<A extends Tablewares> extends Parameter<A> {
        static <A extends Tablewares> Parameter<A> any() {
            return appliance -> true;
        }

        static <A extends Tablewares> Parameter<A> none() {
            return appliance -> false;
        }
    }

    @Test
    public void shouldFindAll() {
        // arrange
        Teapot teapot1 = new Teapot();
        teapot1.setId(9);
        teapot1.setName("Classic Teapot");
        teapot1.setWidth(6.0F);
        teapot1.setColor("Silver");
        teapot1.setPrice(20.0F);
        teapot1.setStyle("Turkish");
        Teapot teapot2 = new Teapot();
        teapot2.setId(10);
        teapot2.setName("Floral Teapot");
        teapot2.setWidth(7.0F);
        teapot2.setColor("White");
        teapot2.setPrice(25.0F);
        teapot2.setStyle("Uzbek");
        Teapot teapot3 = new Teapot();
        teapot3.setId(11);
        teapot3.setName("Elegant Teapot");
        teapot3.setWidth(5.0F);
        teapot3.setColor("Black");
        teapot3.setPrice(30.0F);
        teapot3.setStyle("Europe");
        Teapot teapot4 = new Teapot();
        teapot4.setId(12);
        teapot4.setName("Traditional Teapot");
        teapot4.setWidth(8.0F);
        teapot4.setColor("Brown");
        teapot4.setPrice(22.0F);
        teapot4.setStyle("Classic");

        TeapotDAO dao = new TeapotDAO();
        Teapot[] expected = new Teapot[] {
                teapot1,
                teapot2,
                teapot3,
                teapot4
        };

        // action
        Iterable<Teapot> iterable = dao.find(
                new TeapotCriteria().add(ParameterExtTest.any()));

        // assert
        assertNotNull(iterable);
        Teapot[] ovens = toArray(iterable, Teapot[]::new);
        assertArrayEquals(expected, ovens);
    }

    @Test
    public void shouldFindNone() {
        // arrange
        TeapotDAO dao = new TeapotDAO();
        // action
        Iterable<Teapot> iterable = dao.find(
                new TeapotCriteria().add(ParameterExtTest.none()));
        // assert
        assertNotNull(iterable);
        Teapot[] ovens = toArray(iterable, Teapot[]::new);
        assertArrayEquals(new Teapot[0], ovens);
    }

    private <A extends Tablewares> A[] toArray(Iterable<A> iterable,
                                               IntFunction<A[]> arrayGen) {
        ArrayList<A> list = new ArrayList<>();
        iterable.forEach(list::add);
        A[] arr = list.toArray(arrayGen);
        Arrays.sort(arr, Comparator.comparingInt(Tablewares::getId));
        return arr;
    }
}
