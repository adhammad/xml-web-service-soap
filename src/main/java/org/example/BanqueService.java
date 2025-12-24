package org.example;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;

@WebService(serviceName = "BanqueWS")
public class BanqueService {

    @WebMethod(operationName="conversionEuroToDh")
    public double conversionToDh(@WebParam(name="montant") double amount) {
        return amount*11;
    }


    public Compte getCompte(@WebParam(name="code") int code) {
        return new Compte(code, 9000, new Date());
    }
}
