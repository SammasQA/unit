package ru.netology;

import org.junit.Test;
import static org.junit.Assert.*;

public class CashbackHackServiceTest {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldReturn100WhenAmount900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        assertEquals(expected, actual);  // JUnit4: expected, actual
    }

    @Test
    public void shouldReturn0WhenAmount1000() {
        int amount = 1000;
        int expected = 0;          // корректное поведение
        int actual = service.remain(amount);
        assertEquals("Для суммы 1000 остаток должен быть 0", expected, actual);
    }

    @Test
    public void shouldReturn500WhenAmount500() {
        int amount = 500;
        int expected = 500;
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturn999WhenAmount1() {
        int amount = 1;
        int expected = 999;
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturn0WhenAmount2000() {
        int amount = 2000;
        int expected = 0;
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturn999WhenAmount1001() {
        int amount = 1001;
        int expected = 999;
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
}
