package controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import model.Kullanici;
import model.LoginRequest;
import service.KullaniciService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LoginController {
	 private final KullaniciService kullaniciService;

	 @PostMapping("/giris")
	 public ResponseEntity<?> login(@RequestBody LoginRequest request) {
	     Optional<Kullanici> kullaniciOptional = kullaniciService.login(request.getKullaniciAdi(), request.getSifre());

	     if (kullaniciOptional.isPresent()) {
	         return ResponseEntity.ok(kullaniciOptional.get());
	     } else {
	         return ResponseEntity.status(401).body("Geçersiz kullanıcı adı veya şifre");
	     }
	 }
	 

}
