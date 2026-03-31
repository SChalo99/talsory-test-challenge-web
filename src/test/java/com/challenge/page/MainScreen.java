package com.challenge.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MainScreen {

    @FindBy(xpath = "//*[@id=\"plate\"]")
    public WebElement plateInput;

    @FindBy(xpath = "//*[@id=\"home\"]/div[2]/div/div[1]/div[3]/div[1]/div/div[1]/button")
    public WebElement cotizarBtn;
}
