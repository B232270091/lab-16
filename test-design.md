# Лаб 16 — Тестийн дизайн

Хүлээлтийг `TicketPricing.java`-гийн Javadoc-д өгсөн тасалбарын үнийн дүрмээс тооцсон. Эхлээд насны анги бүрийг тусад нь шалгана. Бүлгийн заагийг 30 настай хүнээр тусгаарлаж, дараа нь амралтын өдөр ба бүлгийн хөнгөлөлт хамт үйлчлэх жишээг шалгана.

## 1. Equivalence partitioning

### Насны ангилал

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | `age < 0` | `IllegalArgumentException` |
| E2 | Багачууд | `0 <= age <= 5` | 0 ₮ |
| E3 | Хүүхэд | `6 <= age <= 17` | 5000 ₮ |
| E4 | Том хүн | `18 <= age <= 64` | 10000 ₮ |
| E5 | Ахмад | `65 <= age <= 120` | 4000 ₮ |
| E6 | Хүчингүй дээд | `age > 120` | `IllegalArgumentException` |

### Эцсийн үнэд нөлөөлөх ангилал

| № | Анги | Муж эсвэл утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| W1 | Ажлын өдөр | `weekend = false` | Суурь үнэд нэмэгдэл орохгүй |
| W2 | Амралтын өдөр | `weekend = true` | Суурь үнэ дээр 20% нэмнэ |
| G1 | Хүчингүй бүлэг | `groupSize < 1` | `IllegalArgumentException` |
| G2 | Энгийн тоо | `1 <= groupSize <= 9` | Бүлгийн хөнгөлөлтгүй |
| G3 | Том бүлэг | `groupSize >= 10` | Нэмэгдлийн дараах үнээс 15% хасна |

Жишээ нь 30 настай хүн амралтын өдөр 10 хүнтэй ирвэл 10000 + 2000 = 12000 ₮. Хөнгөлөлт 12000 × 15 / 100 = 1800 ₮ тул эцсийн үнэ 10200 ₮.

## 2. Boundary value analysis

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| E1 / E2, −1 / 0 | −2, −1, 0, 1 | Хүчингүй сөрөг наснаас үнэгүй үнэд шилжинэ. |
| E2 / E3, 5 / 6 | 4, 5, 6, 7 | 5 нас хүртэл үнэгүй, 6 наснаас 5000 ₮. |
| E3 / E4, 17 / 18 | 16, 17, 18, 19 | 18 наснаас том хүний үнэ үйлчилнэ. |
| E4 / E5, 64 / 65 | 63, 64, 65, 66 | 65 наснаас ахмадын үнэ үйлчилнэ. |
| E5 / E6, 120 / 121 | 119, 120, 121, 122 | 120 багтана, 121-ээс эхлэн оролт хүчингүй. |
| G1 / G2, 0 / 1 | −1, 0, 1, 2 | Бүлгийн хүчинтэй хамгийн бага утга 1. |
| G2 / G3, 9 / 10 | 8, 9, 10, 11 | Хөнгөлөлт 10 дахь хүнээс эхэлнэ. |
| W1 / W2 | `false`, `true` | Нэмэгдлийн хоёр төлөв болон бүлгийн заагтай хамт үйлчлэхийг шалгана. |

## 3. JUnit тестийн төлөвлөгөө

Мөр бүр параметрчилсэн тестийн нэг ажиллуулалт болно. Дугаар нь тестийн нэр болон уналтын мессежид харагдана.

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх | JUnit метод |
|---|---|---|---|---|
| T01 | `basePrice(0)` | 0 ₮ | E2 · -1/0 | basePriceAtBoundary |
| T02 | `basePrice(1)` | 0 ₮ | E2 · -1/0 | basePriceAtBoundary |
| T03 | `basePrice(4)` | 0 ₮ | E2 · 5/6 | basePriceAtBoundary |
| T04 | `basePrice(5)` | 0 ₮ | E2 · 5/6 | basePriceAtBoundary |
| T05 | `basePrice(6)` | 5000 ₮ | E3 · 5/6 | basePriceAtBoundary |
| T06 | `basePrice(7)` | 5000 ₮ | E3 · 5/6 | basePriceAtBoundary |
| T07 | `basePrice(16)` | 5000 ₮ | E3 · 17/18 | basePriceAtBoundary |
| T08 | `basePrice(17)` | 5000 ₮ | E3 · 17/18 | basePriceAtBoundary |
| T09 | `basePrice(18)` | 10000 ₮ | E4 · 17/18 | basePriceAtBoundary |
| T10 | `basePrice(19)` | 10000 ₮ | E4 · 17/18 | basePriceAtBoundary |
| T11 | `basePrice(63)` | 10000 ₮ | E4 · 64/65 | basePriceAtBoundary |
| T12 | `basePrice(64)` | 10000 ₮ | E4 · 64/65 | basePriceAtBoundary |
| T13 | `basePrice(65)` | 4000 ₮ | E5 · 64/65 | basePriceAtBoundary |
| T14 | `basePrice(66)` | 4000 ₮ | E5 · 64/65 | basePriceAtBoundary |
| T15 | `basePrice(119)` | 4000 ₮ | E5 · 120/121 | basePriceAtBoundary |
| T16 | `basePrice(120)` | 4000 ₮ | E5 · 120/121 | basePriceAtBoundary |
| T17 | `basePrice(-2)` | `IllegalArgumentException` | E1 · -1/0 | invalidAgeThrows |
| T18 | `basePrice(-1)` | `IllegalArgumentException` | E1 · -1/0 | invalidAgeThrows |
| T19 | `basePrice(121)` | `IllegalArgumentException` | E6 · 120/121 | invalidAgeThrows |
| T20 | `basePrice(122)` | `IllegalArgumentException` | E6 · 120/121 | invalidAgeThrows |
| T21 | `finalPrice(30, false, 1)` | 10000 ₮ | G2 · 0/1 · W1 | finalPriceAtBoundary |
| T22 | `finalPrice(30, false, 2)` | 10000 ₮ | G2 · 0/1 · W1 | finalPriceAtBoundary |
| T23 | `finalPrice(30, false, 8)` | 10000 ₮ | G2 · 9/10 · W1 | finalPriceAtBoundary |
| T24 | `finalPrice(30, false, 9)` | 10000 ₮ | G2 · 9/10 · W1 | finalPriceAtBoundary |
| T25 | `finalPrice(30, false, 10)` | 8500 ₮ | G3 · 9/10 · W1 | finalPriceAtBoundary |
| T26 | `finalPrice(30, false, 11)` | 8500 ₮ | G3 · 9/10 · W1 | finalPriceAtBoundary |
| T27 | `finalPrice(30, true, 1)` | 12000 ₮ | W2 · G2 | finalPriceAtBoundary |
| T28 | `finalPrice(30, true, 9)` | 12000 ₮ | W2 · G2 · 9/10 | finalPriceAtBoundary |
| T29 | `finalPrice(30, true, 10)` | 10200 ₮ | W2 · G3 · 9/10 | finalPriceAtBoundary |
| T30 | `finalPrice(17, true, 11)` | 5100 ₮ | E3 · W2 · G3 | finalPriceAtBoundary |
| T31 | `finalPrice(65, false, 10)` | 3400 ₮ | E5 · W1 · G3 | finalPriceAtBoundary |
| T32 | `finalPrice(30, false, -1)` | `IllegalArgumentException` | G1 · 0/1 | invalidFinalInputThrows |
| T33 | `finalPrice(30, false, 0)` | `IllegalArgumentException` | G1 · 0/1 | invalidFinalInputThrows |
| T34 | `finalPrice(-1, false, 1)` | `IllegalArgumentException` | E1 · хүчингүй нас дамжина | invalidFinalInputThrows |
| T35 | `finalPrice(121, true, 10)` | `IllegalArgumentException` | E6 · хүчингүй нас дамжина | invalidFinalInputThrows |
