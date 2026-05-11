    package com.skg.gestao_eventos.controller;

    import com.skg.gestao_eventos.dto.request.AuthenticationDTO;
    import com.skg.gestao_eventos.dto.request.RegisterDTO;
    import com.skg.gestao_eventos.dto.response.LoginResponseDTO;
    import com.skg.gestao_eventos.entity.User;
    import com.skg.gestao_eventos.enums.RoleUser;
    import com.skg.gestao_eventos.infra.security.TokenService;
    import com.skg.gestao_eventos.repository.UserRepository;
    import com.skg.gestao_eventos.service.UserService;
    import jakarta.validation.Valid;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/auth")
    public class AuthenticationController {
        @Autowired
        private PasswordEncoder passwordEncoder;
        @Autowired
        private AuthenticationManager authenticationManager;
        @Autowired
        private UserRepository userRepository;
        @Autowired
        private TokenService tokenService;
        @Autowired
        private UserService userService;
        @PostMapping("/login")
        public ResponseEntity login(@RequestBody @Valid AuthenticationDTO authenticationDTO){
            var usernamePassword = new UsernamePasswordAuthenticationToken(authenticationDTO.login(), authenticationDTO.password());
            var auth = this.authenticationManager.authenticate(usernamePassword);
            var token = tokenService.generationToken((User) auth.getPrincipal());
            return ResponseEntity.ok(new LoginResponseDTO(token));
        }
        @PostMapping("/register")
        public ResponseEntity register(@RequestBody @Valid RegisterDTO registerDTO){
            if (this.userRepository.findByEmail(registerDTO.email()).isPresent()){
                return ResponseEntity.badRequest().build();
            }
            String encryptedPassword = passwordEncoder.encode(registerDTO.senha());
            User user = new User(registerDTO);
            user.setSenha(encryptedPassword);
            userRepository.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        @PatchMapping("/{id}/role")
        public ResponseEntity alterarRole(
                @PathVariable Long id,
                @RequestParam RoleUser role
        ){
            userService.alterarRole(id, role);
            return ResponseEntity.noContent().build();
        }
    }
