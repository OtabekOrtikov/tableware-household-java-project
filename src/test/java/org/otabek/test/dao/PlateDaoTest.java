package org.otabek.test.dao;

import org.junit.Test;
import org.otabek.dao.itemDAO.PlateDAO;
import org.otabek.dao.parameters.Parameter;
import org.otabek.dao.searchCriteria.PlateCriteria;
import org.otabek.entity.Tablewares;
import org.otabek.entity.itemCategory.Plate;

import java.util.Comparator;
import java.util.function.IntFunction;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNotNull;

public class PlateDaoTest {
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
        Plate plate1 = new Plate();
        plate1.setId(5);
        plate1.setName("Classic White Plate");
        plate1.setWidth(10.0F);
        plate1.setColor("White");
        plate1.setPrice(12.0F);
        plate1.setRadius(6);
        Plate plate2 = new Plate();
        plate2.setId(6);
        plate2.setName("Ocean Blue Plate");
        plate2.setWidth(8.0F);
        plate2.setColor("Blue");
        plate2.setPrice(9.0F);
        plate2.setRadius(5);
        Plate plate3 = new Plate();
        plate3.setId(7);
        plate3.setName("Emerald Green Plate");
        plate3.setWidth(12.0F);
        plate3.setColor("Green");
        plate3.setPrice(15.0F);
        plate3.setRadius(7);
        Plate plate4 = new Plate();
        plate4.setId(8);
        plate4.setName("Ruby Red Plate");
        plate4.setWidth(9.0F);
        plate4.setColor("Red");
        plate4.setPrice(11.0F);
        plate4.setRadius(5);

        PlateDAO dao = new PlateDAO();
        Plate[] expected = new Plate[] {
                plate1,
                plate2,
                plate3,
                plate4
        };

        // action
        Iterable<Plate> iterable = dao.find(
                new PlateCriteria().add(ParameterExtTest.any()));

        // assert
        assertNotNull(iterable);
        Plate[] ovens = toArray(iterable, Plate[]::new);
        assertArrayEquals(expected, ovens);
    }

    @Test
    public void shouldFindNone() {
        // arrange
        PlateDAO dao = new PlateDAO();
        // action
        Iterable<Plate> iterable = dao.find(
                new PlateCriteria().add(ParameterExtTest.none()));
        // assert
        assertNotNull(iterable);
        Plate[] ovens = toArray(iterable, Plate[]::new);
        assertArrayEquals(new Plate[0], ovens);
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

