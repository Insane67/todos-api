package com.isa.todosapi.service;

import com.isa.todosapi.request.PasswordUpdateRequest;
import com.isa.todosapi.response.UserResponse;

public interface UserService {

    UserResponse getUserInfo();
    void deleteUser();
    void updatePassword(PasswordUpdateRequest passwordUpdateRequest);

}
