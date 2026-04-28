package ru.netology;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Selenide.*;

class RegistrationTest {
    private SelenideElement form = $$("form").find(Condition.visible);

    public String generationData(int days){
        return LocalDate.now()
                .plusDays(days)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    @Test
    void shouldTestFormWithValidData() {
        open("http://localhost:9999");  //открытие страници формы

        $("[data-test-id='city'] input").setValue("Ставрополь");    //ввод названия Города

        SelenideElement dateInput = $("[data-test-id='date'] input");
        dateInput.doubleClick();    //двойной клик по полю ввода
        dateInput.press(Keys.DELETE);   //удаление данных из поля ввода
        String planningDate = generationData(4);    //генерация даты отличной от текущей
        dateInput.setValue(planningDate);   //ввод сгенерированой даты

        $("[data-test-id='name'] input").setValue("Пупкин Василий");    //Ввод Фамилии и Имени

        $("[data-test-id='phone'] input").setValue("+79687777777"); //ввод номера телефона

        $("[data-test-id='agreement']").click();    //нажатие чекбокса

        $(".button").click();   //нажатие на кнопку "Забронировать"

        $(".notification__content")
                .shouldBe(Condition.visible, Duration.ofSeconds(15))    //таймер ожидания
                .shouldHave(Condition.text("Встреча успешно забронирована на " + planningDate));    //проверка наличия сообщения об успешной брони на дату
    }

}
