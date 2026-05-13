package com.example.veiculos.controller;



import com.example.veiculos.Veiculo;
import org.springframework.web.bind.annotation.*;
import java.util.*;




@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private List<Veiculo> lista = new ArrayList<>();
    private int contador = 1;

    @GetMapping
    public List<Veiculo> listar() {
        return lista;
    }

    @PostMapping
    public Veiculo criar(@RequestBody Veiculo veiculo) {
        veiculo.setId(contador++);
        lista.add(veiculo);
        return veiculo;
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable int id, @RequestBody Veiculo novo) {
        for (Veiculo v : lista) {
            if (v.getId() == id) {
                v.setModelo(novo.getModelo());
                v.setMarca(novo.getMarca());
                v.setAno(novo.getAno());
                v.setCor(novo.getCor());
                v.setPreco(novo.getPreco());
                v.setQuilometragem(novo.getQuilometragem());
                v.setStatus(novo.getStatus());
                return v;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        lista.removeIf(v -> v.getId() == id);
    }

    @GetMapping("/status/{status}")
    public List<Veiculo> filtrar(@PathVariable String status) {
        List<Veiculo> resultado = new ArrayList<>();
        for (Veiculo v : lista) {
            if (v.getStatus().equalsIgnoreCase(status)) {
                resultado.add(v);
            }
        }
        return resultado;
    }
}