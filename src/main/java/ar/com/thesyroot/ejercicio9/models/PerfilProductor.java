package ar.com.thesyroot.ejercicio9.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilProductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String contactoEmergencia;

    @Column(nullable = false, length = 500)
    private String observaciones;

    @OneToOne(mappedBy = "perfilProductor")
    private Productor productor;
}