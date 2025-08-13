package model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="musteri")

public class Musteri extends Kullanici {
	

    @Column(nullable = false)
    private String adres;

    @Column(nullable = false)
    private boolean aktif; // sistemde aktif mi değil mi

    @Column(length = 1000)
    private String musteriNot; // kuaförün müşteriyle ilgili notları

    private LocalDate kayitTarihi;
	
}
