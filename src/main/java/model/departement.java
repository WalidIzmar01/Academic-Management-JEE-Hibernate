package model;

import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "departement") // Map the class to the "departement" table
public class departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate primary key
    private int id;

    @Column(name = "nom", nullable = false, length = 100) // Map the "nom" field
    private String nom;

    @Column(name = "description", length = 255) // Map the "description" field
    private String description;

    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL, fetch = FetchType.EAGER)

    private Collection<filiere> filieres; // One departement has many filieres

    // Constructors
    public departement(int id, String nom, String description, Collection<filiere> filieres) {
        super();
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.filieres = filieres;
    }

    public departement(String nom, String description) {
        super();
        this.nom = nom;
        this.description = description;
    }

    public departement() {
        // Default constructor
    }

    // Getters and setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Collection<filiere> getFilieres() {
        return filieres;
    }

    public void setFilieres(Collection<filiere> filieres) {
        this.filieres = filieres;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
