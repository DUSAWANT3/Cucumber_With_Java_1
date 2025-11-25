package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {

    @Before("@NetBanking")
    public void NetBankingSetup(){
        System.out.println("Setup the entries in NetBanking database");
    }

    @After
    public void tearDown(){
        System.out.println("Clear the entries");
    }

    @Before("@Mortgage")
    public void MortgageSetup(){
        System.out.println("Setup the entries in Mortgage database");
    }
}
