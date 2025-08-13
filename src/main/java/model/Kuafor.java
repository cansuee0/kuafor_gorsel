package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="kuafor")
public class Kuafor extends Kullanici {
	
	@Column(nullable = false)
	private String uzmanlikAlani;
	
	private int deneyimYili;
	
}
