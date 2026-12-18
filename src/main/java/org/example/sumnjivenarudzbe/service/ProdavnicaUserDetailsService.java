package org.example.sumnjivenarudzbe.service;

import org.example.sumnjivenarudzbe.model.Prodavnica;
import org.example.sumnjivenarudzbe.repository.ProdavnicaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProdavnicaUserDetailsService implements UserDetailsService {
    private final ProdavnicaRepository repo;
    private final PasswordEncoder passwordEncoder;
    private final String adminEmail;
    private final String adminPasswordHash;

    public ProdavnicaUserDetailsService(ProdavnicaRepository repo, PasswordEncoder passwordEncoder,
                                        @Value("${admin.email}") String adminEmail,
                                        @Value("${admin.password}") String adminPassword) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.adminEmail = adminEmail;
        this.adminPasswordHash = passwordEncoder.encode(adminPassword);
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException{

        if(email.equals(adminEmail)){
            return User.withUsername(adminEmail)
                    .password(adminPasswordHash)
                    .roles("ADMIN")
                    .build();
        }

        Prodavnica prodavnica = repo.findByEmail(email)
                .orElseThrow(()->
                        new UsernameNotFoundException("Prodavnica nije pronađena!")
                );

        return User.withUsername(prodavnica.getEmail())
                .password(prodavnica.getLozinka())
                .roles("PRODAVNICA")
                .build();
    }
}