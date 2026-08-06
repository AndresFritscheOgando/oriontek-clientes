package org.oriontekclientes.exception;

public class ClientExistsWithPhoneException extends RuntimeException {

    public ClientExistsWithPhoneException(String phone) {
        super("Client already exists with phone: " + phone);
    }
}
