package controller;

import model.Kuafor;
import model.Musteri;
import model.Kullanici;
import model.KullaniciKayitRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.KullaniciService;

@RestController
@RequestMapping("/api/kullanicilar")
public class KullaniciKayitController {

	// @Autowired
	  //  private KullaniciService kullaniciService;

	   // @PostMapping("/kayit")
	   // public String kayitOl(@RequestBody KullaniciKayitRequest dto) {
	   //     return kullaniciService.kayitOl(dto);
	   // }
}
