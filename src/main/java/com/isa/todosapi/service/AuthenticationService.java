package com.isa.todosapi.service;

import com.isa.todosapi.request.AuthenticationRequest;
import com.isa.todosapi.request.RegisterRequest;
import com.isa.todosapi.response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input);
    AuthenticationResponse login(AuthenticationRequest request);
}
