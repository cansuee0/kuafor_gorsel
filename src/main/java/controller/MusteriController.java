package controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import model.Musteri;
import service.MusteriService;

@RestController
@RequestMapping("/musteriler")
@RequiredArgsConstructor
public class MusteriController {
	 private final MusteriService musteriService;

	    @GetMapping
	    public ResponseEntity<List<Musteri>> getAll() {
	        return ResponseEntity.ok(musteriService.findAll());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Musteri> getById(@PathVariable Integer id) {
	        return musteriService.findById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @PostMapping
	    public ResponseEntity<Musteri> create(@RequestBody Musteri musteri) {
	        return ResponseEntity.ok(musteriService.save(musteri));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Integer id) {
	        musteriService.delete(id);
	        return ResponseEntity.noContent().build();
	    }
}
