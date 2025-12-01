package com.tunombre.loginregistro.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tunombre.loginregistro.models.User;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    Optional<User> findByNombreUsuario(String nombreUsuario);
    Optional<User> findByCorreo(String correo);
}
