package controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import model.Kuafor;
import service.KuaforService;

@RestController
@RequestMapping("/api/kuaforler")
@RequiredArgsConstructor
public class KuaforController {
	private final KuaforService kuaforService;

    @GetMapping
    public ResponseEntity<List<Kuafor>> getAll() {
        return ResponseEntity.ok(kuaforService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kuafor> getById(@PathVariable Integer id) {
        return kuaforService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Kuafor> create(@RequestBody Kuafor kuafor) {
        return ResponseEntity.ok(kuaforService.save(kuafor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        kuaforService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
