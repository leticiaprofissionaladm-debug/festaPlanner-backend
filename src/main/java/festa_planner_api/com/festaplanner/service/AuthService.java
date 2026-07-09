package festa_planner_api.com.festaplanner.service;

import festa_planner_api.com.festaplanner.dto.AuthResponse;
import festa_planner_api.com.festaplanner.dto.LoginRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);

}