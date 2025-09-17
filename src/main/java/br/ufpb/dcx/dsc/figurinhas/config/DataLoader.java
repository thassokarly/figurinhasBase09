package br.ufpb.dcx.dsc.figurinhas.config;

import br.ufpb.dcx.dsc.figurinhas.models.User;
import br.ufpb.dcx.dsc.figurinhas.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verifica se já existe algum usuário para não duplicar
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setNome("Admin");
            admin.setEmail("admin@exemplo.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            // Você pode adicionar um campo 'role' se quiser diferenciar admin de users normais

            userRepository.save(admin);
            System.out.println("Usuário admin criado: admin@exemplo.com / admin123");
        }
    }
}