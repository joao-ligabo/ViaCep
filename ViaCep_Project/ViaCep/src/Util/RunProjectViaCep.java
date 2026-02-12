package Util;

import Service.UserInput;

import java.io.IOException;
import java.util.Scanner;

public class RunProjectViaCep {

    public RunProjectViaCep() throws IOException, InterruptedException {
        UserInput userInput = new UserInput();

        userInput.collectData();
        userInput.displayData();
    }
}
