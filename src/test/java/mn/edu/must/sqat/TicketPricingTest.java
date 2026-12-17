package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * ЭХЛЭЛИЙН тестүүд — ангиудын ДУНДААС авсан "аюулгүй" утгууд.
 *
 * <p>Эдгээр бүгд ногоон. Гэхдээ Лаб 9, 11-ийн сургамжийг сана:
 * хамралт өндөр, тест ногоон байлаа гээд код зөв гэсэн үг БИШ.
 * Таны ажил: спецификациас ЗААГ утгын тестүүд нэмж зөрүүг илрүүлэх.</p>
 */
class TicketPricingTest {

    private final TicketPricing tp = new TicketPricing();

    @Test
    @DisplayName("basePrice: багачууд (3 нас) үнэгүй")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("basePrice: хүүхэд (12 нас) 5000")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("basePrice: том хүн (30 нас) 10000")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("basePrice: ахмад (70 нас) 4000")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    @DisplayName("basePrice: сөрөг нас exception")
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("finalPrice: groupSize 0 exception")
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("finalPrice: амралтын өдөр үнэ нэмэгддэг (СУЛ тест!)")
    void weekendCostsMore() {
        // Лаб 11-ийн 'сул assert'-ын жишээ: чиглэлийг л шалгаж байна, ХЭМЖЭЭГ биш.
        // Спецификаци яг хэд гэж хэлж байгааг тестээр шалгах нь ТАНЫ даалгавар.
        assertTrue(tp.finalPrice(30, true, 1) > tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("finalPrice: 10 хүний бүлэг, энгийн өдөр 8500")
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T01, 0, 0",
        "T02, 1, 0",
        "T03, 4, 0",
        "T04, 5, 0",
        "T05, 6, 5000",
        "T06, 7, 5000",
        "T07, 16, 5000",
        "T08, 17, 5000",
        "T09, 18, 10000",
        "T10, 19, 10000",
        "T11, 63, 10000",
        "T12, 64, 10000",
        "T13, 65, 4000",
        "T14, 66, 4000",
        "T15, 119, 4000",
        "T16, 120, 4000"
    })
    void basePriceAtBoundary(String id, int age, int expected) {
        assertEquals(expected, tp.basePrice(age), id + " age=" + age);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T17, -2",
        "T18, -1",
        "T19, 121",
        "T20, 122"
    })
    void invalidAgeThrows(String id, int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T21, 30, false, 1, 10000",
        "T22, 30, false, 2, 10000",
        "T23, 30, false, 8, 10000",
        "T24, 30, false, 9, 10000",
        "T25, 30, false, 10, 8500",
        "T26, 30, false, 11, 8500",
        "T27, 30, true, 1, 12000",
        "T28, 30, true, 9, 12000",
        "T29, 30, true, 10, 10200",
        "T30, 17, true, 11, 5100",
        "T31, 65, false, 10, 3400"
    })
    void finalPriceAtBoundary(String id, int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize), id);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "T32, 30, false, -1",
        "T33, 30, false, 0",
        "T34, -1, false, 1",
        "T35, 121, true, 10"
    })
    void invalidFinalInputThrows(String id, int age, boolean weekend, int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, weekend, groupSize), id);
    }
}
