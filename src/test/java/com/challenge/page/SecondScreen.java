package com.challenge.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SecondScreen {

    @FindBy(xpath = "//*[@id=\"__layout\"]/section/div[1]/section/section[1]/div[1]/div/div/div[4]/div/div/div[2]/div[1]/div/div[9]/button")
    public WebElement planBtn;

    @FindBy(xpath = "//*[@id=\"__layout\"]/section/div[1]/section/section[1]/div[1]/div/div/div[6]/button")
    public WebElement continueBtn;
}
