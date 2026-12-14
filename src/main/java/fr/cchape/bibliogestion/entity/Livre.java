package fr.cchape.bibliogestion.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "livre")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String auteur;

    private String editeur;

    private Integer anneeEdition;

    @Column(unique = true, length = 20)
    private String isbn;

    @Column(length = 2000)
    private String resume;

    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
    }
}
