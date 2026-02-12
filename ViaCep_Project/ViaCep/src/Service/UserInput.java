package Service;

import Client.ClientHttp;
import Model.AddressOfUser;

import java.io.IOException;
import java.util.Scanner;
import Exception.*;

public class UserInput {

    private String name;
    private String cep;
    private AddressOfUser address;

    public void collectData() {
        Scanner input = new Scanner(System.in);

        System.out.print("What's your name? : ");
        this.name = input.nextLine();

        System.out.print("Enter a Cep, please: ");
        this.cep = input.nextLine().trim();

        if (this.cep.length() < 8 || this.cep.length() > 9) {
            throw new CepInvalidException("the length of the Cep is invalid");
        }

    }

    public void displayData() throws IOException, InterruptedException {

        System.out.println("Very nice " + this.name + ", Here are the Cep details you requested.");
        System.out.println("Cep: " + this.cep);

        ClientHttp client  = new ClientHttp(this.cep);




    }

}
