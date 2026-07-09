package festa_planner_api.com.festaplanner.service.impl;

import org.springframework.stereotype.Service;

import festa_planner_api.com.festaplanner.dto.AuthResponse;
import festa_planner_api.com.festaplanner.dto.LoginRequest;
import festa_planner_api.com.festaplanner.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {


    @Override
    public AuthResponse login(LoginRequest request) {

        // Temporário (depois faremos com JWT e banco)
        return new AuthResponse(
                "token-teste",
                "Administrador",
                request.getEmail(),
                "ADMIN"
        );
    }
}
