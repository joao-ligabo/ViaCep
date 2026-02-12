package Model;

import Exception.*;

public class AddressOfUser {

    private String cep;
    private String streetName;
    private String neighborhood;
    private String city;
    private String state;
    private String region;
    private Boolean erro;

    public void dataCollection(DataAddressUser informations) {
        this.cep = informations.cep();
        this.streetName = informations.logradouro();
        this.neighborhood = informations.bairro();
        this.city = informations.localidade();
        this.state = informations.estado();
        this.region = informations.regiao();
        this.erro = informations.erro();

        if (Boolean.TRUE.equals(this.erro)) {
            throw new CepNotFoundException("Erro, Not found a address of your CEP");
        }
    }

    public String getCep() {
        return cep;
    }

    public String getStreetName() {
        return streetName;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getRegion() {
        return region;
    }
    public Boolean getErro() {
        return erro;
    }

    @Override
    public String toString() {
        return "Street name: " + this.streetName + ", Neighborhood: " + this.neighborhood + ", City: " + this.city + ", State: " + this.state + ", Region: " + this.region;
    }
}
