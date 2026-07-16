package com.ketan.ems.service;

import com.ketan.ems.dto.AuthResponse;
import com.ketan.ems.dto.LoginRequest;
import com.ketan.ems.dto.RegisterRequest;

public interface AuthService {




    void register(RegisterRequest registerRequest);
    AuthResponse login(LoginRequest loginRequest);



    
}
