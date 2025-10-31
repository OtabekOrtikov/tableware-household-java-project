package org.otabek.test.dao;

import org.junit.Test;
import org.otabek.dao.itemDAO.CupDAO;
import org.otabek.dao.parameters.Parameter;
import org.otabek.dao.searchCriteria.CupCriteria;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Cup;

import java.util.Comparator;
import java.util.function.IntFunction;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNotNull;

public class CupDaoTest {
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
        Cup cup1 = new Cup();
        cup1.setId(1);
        cup1.setName("Classic Mug");
        cup1.setWidth(4.0F);
        cup1.setColor("White");
        cup1.setPrice(8.0F);
        cup1.setCategory("Classic");
        Cup cup2 = new Cup();
        cup2.setId(2);
        cup2.setName("Elegant Teacup");
        cup2.setWidth(3.0F);
        cup2.setColor("Blue");
        cup2.setPrice(6.0F);
        cup2.setCategory("Classic");
        Cup cup3 = new Cup();
        cup3.setId(3);
        cup3.setName("Kids' Tumbler");
        cup3.setWidth(3.0F);
        cup3.setColor("Yellow");
        cup3.setPrice(5.0F);
        cup3.setCategory("Kids");
        Cup cup4 = new Cup();
        cup4.setId(4);
        cup4.setName("Stylish Espresso Cup");
        cup4.setWidth(2.0F);
        cup4.setColor("Black");
        cup4.setPrice(10.0F);
        cup4.setCategory("Stylish");

        CupDAO dao = new CupDAO();
        Cup[] expected = new Cup[] {
                cup1,
                cup2,
                cup3,
                cup4
        };

        // action
        Iterable<Cup> iterable = dao.find(
                new CupCriteria().add(ParameterExtTest.any()));

        // assert
        assertNotNull(iterable);
        Cup[] cups = toArray(iterable, Cup[]::new);
        assertArrayEquals(expected, cups);
    }

    @Test
    public void shouldFindNone() {
        // arrange
        CupDAO dao = new CupDAO();
        // action
        Iterable<Cup> iterable = dao.find(
                new CupCriteria().add(ParameterExtTest.none()));
        // assert
        assertNotNull(iterable);
        Cup[] ovens = toArray(iterable, Cup[]::new);
        assertArrayEquals(new Cup[0], ovens);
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

