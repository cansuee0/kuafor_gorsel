package model;

import lombok.Data;

@Data
public class KullaniciKayitRequest {

	
	private String kullaniciAdi;
    private String sifre;
    private String type;

    private String ad;
    private String soyad;
    private String email;
    private String telefon;

    // Kuafor için
    private String uzmanlikAlani;
    private Integer deneyimYili;

    // Musteri için
    private String adres;
    
    
}
