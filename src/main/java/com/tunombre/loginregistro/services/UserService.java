package com.tunombre.loginregistro.services;

import com.tunombre.loginregistro.models.LoginUser;
import com.tunombre.loginregistro.models.User;
import com.tunombre.loginregistro.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public User registrar(User newUser, BindingResult result) {

        if(userRepo.findByNombreUsuario(newUser.getNombreUsuario()).isPresent()){
            result.rejectValue("nombreUsuario", "Unique", "Este nombre de usuario ya existe");
        }

        if(userRepo.findByCorreo(newUser.getCorreo()).isPresent()){
            result.rejectValue("correo", "Unique", "Este correo ya está registrado");
        }

        if(!newUser.getContrasena().equals(newUser.getConfirmacionContrasena())){
            result.rejectValue("confirmacionContrasena", "Match", "Las contraseñas no coinciden");
        }

        if(result.hasErrors()){
            return null;
        }

        String hashed = BCrypt.hashpw(newUser.getContrasena(), BCrypt.gensalt());
        newUser.setContrasena(hashed);

        return userRepo.save(newUser);
    }

    public User login(LoginUser loginUser, BindingResult result){

        Optional<User> optionalUser = userRepo.findByCorreo(loginUser.getCorreo());
        if(optionalUser.isEmpty()){
            result.rejectValue("contrasena", "Login", "Correo/contraseña inválidos");
            return null;
        }

        User user = optionalUser.get();

        if(!BCrypt.checkpw(loginUser.getContrasena(), user.getContrasena())){
            result.rejectValue("contrasena", "Login", "Correo/contraseña inválidos");
            return null;
        }

        if(result.hasErrors()){
            return null;
        }

        return user;
    }
}
