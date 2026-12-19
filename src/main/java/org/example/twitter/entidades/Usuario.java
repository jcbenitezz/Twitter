package org.example.twitter.entidades;


import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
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

