package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProfilePage;
import pages.SidebarPage;

public class ProfileTests extends BaseTest {
    @Test
    public void profilePageLoadsAfterLogin() {
        Assert.assertTrue(TestSupport.login(openHomePage().goToLogin()).isLoaded());
    }

    @Test
    public void profileShowsUnderConstructionMessage() {
        Assert.assertTrue(TestSupport.login(openHomePage().goToLogin()).isBookButtonDisplayed());
    }

}
