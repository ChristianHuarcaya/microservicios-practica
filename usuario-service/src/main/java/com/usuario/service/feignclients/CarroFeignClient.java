package com.usuario.service.feignclients;


import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


import com.usuario.service.modelos.Carro;
@FeignClient(name = "carro-service", url = "http://localhost:8080")
public interface CarroFeignClient {

	@PostMapping("/carro")
    Carro save(@RequestBody Carro carro);

    @GetMapping("/carro/usuario/{usuarioId}")
    List<Carro> getCarros(@PathVariable("usuarioId") Long usuarioId);

}
