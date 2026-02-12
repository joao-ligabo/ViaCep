package Client;

import Model.AddressOfUser;
import Model.DataAddressUser;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;

import Exception.*;
import com.google.gson.GsonBuilder;


import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ClientHttp {



    public  ClientHttp (String cep) throws IOException, InterruptedException {

        try {

            HttpClient client = HttpClient.newBuilder()
             .version(HttpClient.Version.HTTP_1_1)
            .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://viacep.com.br/ws/" + cep + "/json/"))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            Gson gson = new Gson();
            DataAddressUser informations = gson.fromJson(response.body(), DataAddressUser.class);

            AddressOfUser addressOfUser = new AddressOfUser();
            addressOfUser.dataCollection(informations);
            System.out.println(addressOfUser);

            Gson gson1 = new GsonBuilder()
                    .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                    .setPrettyPrinting()
                    .create();

            FileWriter writer = new FileWriter("CEP.Json");
            writer.write( gson1.toJson(addressOfUser));
            writer.close();

        } catch (CepInvalidException e){
            System.out.println(e.getMessage());
        } catch (CepNotFoundException e){
            System.out.println(e.getMessage());
        }


    }

}
