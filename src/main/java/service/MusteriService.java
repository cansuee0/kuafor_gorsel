package service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import model.Musteri;
import repository.MusteriRepository;

@Service
@RequiredArgsConstructor
public class MusteriService {

	private final MusteriRepository musteriRepository;

    public List<Musteri> findAll() {
        return musteriRepository.findAll();
    }

    public Optional<Musteri> findById(Integer id) {
        return musteriRepository.findById(id);
    }

    public Musteri save(Musteri musteri) {
        return musteriRepository.save(musteri);
    }

    public void delete(Integer id) {
        musteriRepository.deleteById(id);
    }
}