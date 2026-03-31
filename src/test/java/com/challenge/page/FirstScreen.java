package com.challenge.page;

import org.openqa.selenium.By;



public class FirstScreen {

    public static By makeInput = By.xpath("//*[@id=\"make\"]");

    public static By modelInput = By.xpath("//*[@id=\"model\"]");

    public static By carInfo = By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/section[1]/div[1]/div/div/div[1]/div[1]/div[2]/div/h5[2]");

    public static By editButton = By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/section[1]/div[1]/div/div/div[1]/div[1]/div[2]/span");

    public static By modal = By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[1]");
    public static By okButton = By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[3]/button");

}
