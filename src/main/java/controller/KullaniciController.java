package controller;

import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import model.Kuafor;
import model.Kullanici;
import model.KullaniciKayitRequest;
import model.Musteri;
import service.KullaniciService;

@RestController
@RequestMapping("/api/kullanicilar")
@AllArgsConstructor
public class KullaniciController {

    private final KullaniciService kullaniciService;

    @GetMapping
    public ResponseEntity<List<Kullanici>> getAll() {
        return ResponseEntity.ok(kullaniciService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kullanici> getById(@PathVariable Integer id) {
        return kullaniciService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Kullanici> create(@RequestBody Kullanici kullanici) {
        return ResponseEntity.ok(kullaniciService.save(kullanici));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        kullaniciService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/kayit")
    public ResponseEntity<?> register(@RequestBody KullaniciKayitRequest request) {
        Kullanici yeniKullanici;

        if (request.getType().equalsIgnoreCase("musteri")) {
            Musteri musteri = new Musteri();
            musteri.setKullaniciAdi(request.getKullaniciAdi());
            musteri.setSifre(request.getSifre());
            musteri.setAdres(request.getAdres());
            yeniKullanici = musteri;

        } else if (request.getType().equalsIgnoreCase("kuafor")) {
            Kuafor kuafor = new Kuafor();
            kuafor.setKullaniciAdi(request.getKullaniciAdi());
            kuafor.setSifre(request.getSifre());
            kuafor.setUzmanlikAlani(request.getUzmanlikAlani());
            kuafor.setDeneyimYili(request.getDeneyimYili());
            yeniKullanici = kuafor;

        } else {
            return ResponseEntity.badRequest().body("Geçersiz kullanıcı türü");
        }

        Kullanici kayitli = kullaniciService.save(yeniKullanici);
        return ResponseEntity.ok(kayitli);
    }
    
    
}
