package model;

import model.Role;

import java.sql.JDBCType;
import java.util.Optional;

import org.unbescape.json.JsonEscapeType;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@JsonTypeInfo(
		use = JsonTypeInfo.Id.NAME,
		include = JsonTypeInfo.As.PROPERTY,
		property = "type",
		visible = true
		)
@JsonSubTypes({
	@JsonSubTypes.Type(value=Musteri.class, name= "musteri"),
	@JsonSubTypes.Type(value=Kuafor.class, name = "kuafor")
})

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="kullanici")

public abstract class Kullanici {
	@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(nullable = false, length =40)
	private String ad;
	@Column(nullable = false, length =40)
	private String soyad;
	
	@Column(unique= true, nullable = false, length =40)
	private String kullaniciAdi;
	
	@Column(unique = true)
	private String email;
	
	private String sifre;
	private String telefon;
	
	@Enumerated(EnumType.STRING)
	private Role role;

	
}
