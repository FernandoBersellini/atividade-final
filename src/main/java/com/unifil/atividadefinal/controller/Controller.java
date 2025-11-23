package com.unifil.atividadefinal.controller;

import com.unifil.atividadefinal.model.Jogo;
import com.unifil.atividadefinal.service.JogoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jogos/")
public class Controller {

    private final JogoService jogoService;

    public Controller(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @GetMapping("catalago-jogos")
    public ResponseEntity<?> exibirJogos() {
        return jogoService.retornarCatalago();
    }

    @GetMapping("pesquisar-jogo/{id}")
    public ResponseEntity<?> pesquisarJogo(@PathVariable Integer id) {
        return jogoService.realizarConsultaJogo(id);
    }

    @PostMapping("cadastrar-jogo")
    public ResponseEntity<?> cadastrarJogo(@RequestBody Jogo jogo) {
        return jogoService.criarJogo(jogo);
    }

    @PutMapping("editar-jogo")
    public ResponseEntity<?> editarJogo(@RequestBody Jogo jogo) throws Exception {
        return jogoService.editarJogo(jogo);
    }

    @DeleteMapping("deletar-jogo")
    public ResponseEntity<?> deletarJogo(@PathVariable Integer id) throws Exception {
        return jogoService.excluirJogo(id);
    }
}
