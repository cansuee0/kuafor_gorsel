package repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.Kullanici;

@Repository
public interface KullaniciRepository extends JpaRepository<Kullanici, Integer> {

	Optional<Kullanici> findByKullaniciAdi(String kullaniciAdi);
}
