package com.ebank.core.service;

import com.ebank.core.dto.ClientCreateRequest;
import com.ebank.core.dto.ClientResponse;
import com.ebank.core.entity.Client;
import com.ebank.core.entity.Role;
import com.ebank.core.entity.User;
import com.ebank.core.repository.ClientRepository;
import com.ebank.core.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepo;
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;

    public ClientResponse createClient(ClientCreateRequest req) {
        // RG_4 identité unique
        if (clientRepo.existsByIdentityNumber(req.getIdentityNumber())) {
            throw new IllegalArgumentException("Numéro d’identité déjà utilisé");
        }
        // RG_6 email unique
        if (clientRepo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Adresse mail déjà utilisée");
        }

        String login = generateLogin(req);
        String rawPassword = generatePassword();

        if (userRepo.existsByLogin(login)) {
            // ultra rare, mais on sécurise
            login = login + "_" + UUID.randomUUID().toString().substring(0, 6);
        }

        User user = User.builder()
                .login(login)
                .password(encoder.encode(rawPassword)) // RG_1 (déjà respecté)
                .role(Role.CLIENT)
                .build();

        Client client = Client.builder()
                .identityNumber(req.getIdentityNumber())
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .birthDate(req.getBirthDate())
                .email(req.getEmail())
                .postalAddress(req.getPostalAddress())
                .user(user)
                .build();

        Client saved = clientRepo.save(client);

        // RG_7 : envoyer mail login/mdp -> on mock ici (console)
        System.out.println("EMAIL MOCK -> to: " + saved.getEmail()
                + " | login: " + login + " | password: " + rawPassword);

        return new ClientResponse(
                saved.getId(),
                saved.getIdentityNumber(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getEmail(),
                saved.getPostalAddress(),
                login,
                rawPassword
        );
    }

    private String generateLogin(ClientCreateRequest req) {
        // simple: prenom.nom + 4 chars
        String base = (req.getFirstName() + "." + req.getLastName())
                .toLowerCase()
                .replace(" ", "");
        String suffix = UUID.randomUUID().toString().substring(0, 4);
        return base + suffix;
    }

    private String generatePassword() {
        // simple et suffisant pour projet (tu peux complexifier)
        return UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }
}
