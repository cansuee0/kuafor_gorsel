package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.Kuafor;

@Repository
public interface KuaforRepository extends JpaRepository<Kuafor, Integer>{
	
}
