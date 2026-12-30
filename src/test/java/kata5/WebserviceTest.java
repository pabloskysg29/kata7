
package kata5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WebserviceTest {

    @Test
    void emptySequence() {
        assertArrayEquals(
                new long[]{},
                Webservice.sequence(0)
        );
    }

    @Test
    void singleTerm() {
        assertArrayEquals(
                new long[]{0},
                Webservice.sequence(1)
        );
    }

    @Test
    void firstTenTerms() {
        assertArrayEquals(
                new long[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34},
                Webservice.sequence(10)
        );
    }

    @Test
    void maximumLength() {
        long[] result = Webservice.sequence(50);

        assertEquals(50, result.length);
        assertEquals(7778742049L, result[49]);
    }

    @Test
    void negativeInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Webservice.sequence(-1)
        );
    }

    @Test
    void inputAboveMaximum() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Webservice.sequence(51)
        );
    }
}
