package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.Musteri;

@Repository
public interface MusteriRepository extends JpaRepository<Musteri, Integer> {

}
