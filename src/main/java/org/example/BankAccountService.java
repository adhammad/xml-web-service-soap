package org.example;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@WebService
public class BankAccountService {

    @WebMethod(operationName="conversionEuroToDh")
    public Double conversionToDh(@WebParam(name="montant") double amount) {
        return amount*11;
    }

    public Account getAccount(@WebParam(name="code") int code) {
        return new Account(code, 9000, new Date());
    }
}
