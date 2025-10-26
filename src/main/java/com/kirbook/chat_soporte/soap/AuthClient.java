package com.kirbook.chat_soporte.soap;

import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import com.kirbook.auth.ValidateTokenRequest;
import com.kirbook.auth.ValidateTokenResponse;

@Component
public class AuthClient extends WebServiceGatewaySupport {

    public ValidateTokenResponse validateToken(String token) {
        ValidateTokenRequest request = new ValidateTokenRequest();
        request.setToken(token);

        ValidateTokenResponse response = (ValidateTokenResponse) getWebServiceTemplate()
                .marshalSendAndReceive("http://localhost:8081/ws", request, // <-- URL de tu servicio SOAP
                        new SoapActionCallback("http://kirbook.com/auth/ValidateTokenRequest"));
        return response;
    }
}