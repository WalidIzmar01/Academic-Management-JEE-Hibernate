package model;

 // Import JPA annotations
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "filiere") // Map the class to the "filiere" table
public class filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate primary key
    private int id;

    @Column(name = "nom", nullable = false, length = 100) // Map the "nom" field
    private String nom;

    @Column(name = "nom_chef_filiere", nullable = false, length = 100) // Map "nomChefFiliere"
    private String nomChefFiliere;

    @Column(name = "capacite") // Map the "capacite" field
    private int capacite;

    @ManyToOne
    @JoinColumn(name = "departement_id", nullable = false) // Foreign key column in the "filiere" table
    private departement departement;

    // Constructors
    public filiere(int id, String nom, String nomChefFiliere, int capacite, departement departement) {
        super();
        this.id = id;
        this.nom = nom;
        this.nomChefFiliere = nomChefFiliere;
        this.capacite = capacite;
        this.departement = departement;
    }
 


    public filiere(String nom, String nomChefFiliere, int capacite, departement departement) {
        super();
        this.nom = nom;
        this.nomChefFiliere = nomChefFiliere;
        this.capacite = capacite;
        this.departement = departement;
    }

    public filiere() {
        // Default constructor
    }

    // Getters and setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNomChefFiliere() {
        return nomChefFiliere;
    }

    public void setNomChefFiliere(String nomChefFiliere) {
        this.nomChefFiliere = nomChefFiliere;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public departement getDepartement() {
        return departement;
    }

    public void setDepartement(departement departement) {
        this.departement = departement;
    }
}
