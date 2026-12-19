package org.example.twitter.entidades;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombreUsuario;
    private String contrasenia;


    @OneToMany
    private Set<Tweet> tweets = new HashSet<>();


    @ManyToMany
    private Set<Usuario> seguidores = new HashSet<>();

}

