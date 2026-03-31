package com.challenge.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class FirstScreen {

    @FindBy(xpath = "//*[@id=\"make\"]")
    public WebElement makeInput;

    @FindBy(xpath = "//*[@id=\"model\"]")
    public WebElement modelInput;

    @FindBy(xpath = "//*[@id=\"__layout\"]/section/div[1]/section/section[1]/div[1]/div/div/div[1]/div[1]/div[2]/div/h5[2]")
    public WebElement carInfo;

    @FindBy(xpath = "//*[@id=\"__layout\"]/section/div[1]/section/section[1]/div[1]/div/div/div[1]/div[1]/div[2]/span")
    public WebElement editButton;
}
