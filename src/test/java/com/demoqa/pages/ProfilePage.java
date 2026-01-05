package com.demoqa.pages;

import com.demoqa.base.BasePage;
import com.demoqa.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public class ProfilePage extends BasePage {
    private final String baseUrl = ConfigReader.get("baseUrl");

    private final By usernameValue = By.id("userName-value");
    private final By logoutButton = By.id("submit");

    public ProfilePage() {
        super(ConfigReader.getLong("explicitWaitSeconds"));
    }

    public boolean isAt() {
        try {
            return wait.until(d -> {
                String url = d.getCurrentUrl();
                String username = textOf(usernameValue).trim();
                boolean hasProfileUrl = url != null && url.startsWith(baseUrl + "/profile");
                boolean hasProfileUi = isVisible(logoutButton) && !username.isBlank();
                return hasProfileUrl || hasProfileUi;
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getLoggedInUsername() {
        return textOf(usernameValue).trim();
    }
}


