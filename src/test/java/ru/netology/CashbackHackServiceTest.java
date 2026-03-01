package ru.netology;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CashbackHackServiceTest {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldReturn100WhenAmount900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        assertEquals(actual, expected, "Для суммы 900 должен быть остаток 100");
    }

    @Test
    public void shouldReturn0WhenAmount1000() {
        int amount = 1000;
        int expected = 0;          // корректное поведение
        int actual = service.remain(amount);
        assertEquals(actual, expected, "Для суммы 1000 остаток должен быть 0");
    }

    @Test
    public void shouldReturn500WhenAmount500() {
        int amount = 500;
        int expected = 500;
        int actual = service.remain(amount);
        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn999WhenAmount1() {
        int amount = 1;
        int expected = 999;
        int actual = service.remain(amount);
        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn0WhenAmount2000() {
        int amount = 2000;
        int expected = 0;
        int actual = service.remain(amount);
        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn999WhenAmount1001() {
        int amount = 1001;
        int expected = 999;
        int actual = service.remain(amount);
        assertEquals(actual, expected);
    }
}