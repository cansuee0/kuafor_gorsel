package service;

import java.util.List;
import java.util.Optional;

import model.Kullanici;
import model.KullaniciKayitRequest;
import model.Kuafor;
import model.Musteri;
import model.Role;
import repository.KullaniciRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class KullaniciService {

    private final KullaniciRepository kullaniciRepository;

    @Autowired
    public KullaniciService(KullaniciRepository kullaniciRepository) {
        this.kullaniciRepository = kullaniciRepository;
    }

    public List<Kullanici> findAll() {
        return kullaniciRepository.findAll();
    }

    public Optional<Kullanici> findById(Integer id) {
        return kullaniciRepository.findById(id);
    }

    public Kullanici save(Kullanici kullanici) {
        return kullaniciRepository.save(kullanici);
    }

    public void delete(Integer id) {
        kullaniciRepository.deleteById(id);
    }

    public Optional<Kullanici> login(String kullaniciAdi, String sifre) {
        return kullaniciRepository.findByKullaniciAdi(kullaniciAdi)
                .filter(kullanici -> sifre.equals(kullanici.getSifre())); // null güvenli
    }

    public ResponseEntity<String> kayitOl(KullaniciKayitRequest dto) {
        if (kullaniciRepository.findByKullaniciAdi(dto.getKullaniciAdi()).isPresent()) {
            return ResponseEntity.badRequest().body("Bu kullanıcı adı zaten alınmış.");
        }

        Kullanici kullanici;

        if ("kuafor".equalsIgnoreCase(dto.getType())) {
            Kuafor kuafor = new Kuafor();
            kuafor.setAd(dto.getAd());
            kuafor.setSoyad(dto.getSoyad());
            kuafor.setKullaniciAdi(dto.getKullaniciAdi());
            kuafor.setEmail(dto.getEmail());
            kuafor.setTelefon(dto.getTelefon());
            kuafor.setSifre(dto.getSifre());
            kuafor.setUzmanlikAlani(dto.getUzmanlikAlani());
            kuafor.setDeneyimYili(dto.getDeneyimYili());
            kuafor.setRole(Role.KUAFOR);
            kullanici = kuafor;

        } else if ("musteri".equalsIgnoreCase(dto.getType())) {
            Musteri musteri = new Musteri();
            musteri.setAd(dto.getAd());
            musteri.setSoyad(dto.getSoyad());
            musteri.setKullaniciAdi(dto.getKullaniciAdi());
            musteri.setEmail(dto.getEmail());
            musteri.setTelefon(dto.getTelefon());
            musteri.setSifre(dto.getSifre());
            musteri.setAdres(dto.getAdres());
            musteri.setRole(Role.MUSTERI);
            kullanici = musteri;

        } else {
            return ResponseEntity.badRequest().body("Geçersiz kullanıcı tipi.");
        }

        kullaniciRepository.save(kullanici);
        return ResponseEntity.ok("Kayıt başarılı!");
    }
}
