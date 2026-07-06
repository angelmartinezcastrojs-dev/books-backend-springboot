package com.angelmartinezcastrojs_dev.books_api.modules.auth.services;

import com.angelmartinezcastrojs_dev.books_api.exception.UserAlreadyExistsException;
import com.angelmartinezcastrojs_dev.books_api.modules.auth.dtos.RegisterRequest;
import com.angelmartinezcastrojs_dev.books_api.modules.user.models.User;
import com.angelmartinezcastrojs_dev.books_api.modules.user.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {
        // 1. Validar si el usuario ya existe
        if (userRepository.existsByUsername(request.username())) {
            throw new UserAlreadyExistsException("El nombre de usuario ya está en uso");
        }

        // 2. Validar si el email ya existe
        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("El email ya está registrado");
        }

        // 3. Crear la entidad y encriptar la contraseña
        User newUser = new User();
        newUser.setUsername(request.username());
        newUser.setEmail(request.email());

        // ¡NUNCA guardes la contraseña en texto plano!
        String encryptedPassword = passwordEncoder.encode(request.password());
        newUser.setPassword(encryptedPassword);

        newUser.setRole("ROLE_USER"); // Rol por defecto para clientes

        // 4. Guardar en la base de datos
        userRepository.save(newUser);
    }
}
