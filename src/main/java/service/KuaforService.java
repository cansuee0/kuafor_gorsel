package service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import model.Kuafor;
import repository.KuaforRepository;

@Service
@RequiredArgsConstructor
public class KuaforService {
	 private final KuaforRepository kuaforRepository;

	    public List<Kuafor> findAll() {
	        return kuaforRepository.findAll();
	    }

	    public Optional<Kuafor> findById(Integer id) {
	        return kuaforRepository.findById(id);
	    }

	    public Kuafor save(Kuafor kuafor) {
	        return kuaforRepository.save(kuafor);
	    }

	    public void delete(Integer id) {
	        kuaforRepository.deleteById(id);
	    }
	    
	    
}
