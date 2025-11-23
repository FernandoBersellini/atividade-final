package com.unifil.atividadefinal.service;

import com.unifil.atividadefinal.model.Jogo;
import com.unifil.atividadefinal.repository.JogoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;

    public JogoService(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    public ResponseEntity<List<Jogo>> retornarCatalago() {
        List<Jogo> jogos = jogoRepository.findAll();

        return ResponseEntity.status(HttpStatus.OK).body(jogos);
    }

    public ResponseEntity<Optional<Jogo>> realizarConsultaJogo(int idJogo) {
        return ResponseEntity.ok(jogoRepository.findById(idJogo));
    }

    public ResponseEntity<String> criarJogo(Jogo jogo) {
        jogoRepository.save(jogo);
        return ResponseEntity.status(HttpStatus.CREATED).body("Jogo criado com sucesso");
    }

    public ResponseEntity<String> editarJogo(Jogo jogo) throws Exception {
        try {
            jogoRepository.save(jogo);
            return ResponseEntity.status(HttpStatus.OK).body("Jogo editado com sucesso");
        } catch (Exception e) {
            throw new Exception("Ocorreu um erro: " + e.getMessage());
        }
    }

    public ResponseEntity<String> excluirJogo(Integer idJogo) throws Exception {
        try {
            jogoRepository.deleteById(idJogo);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Jogo excluido com sucesso");
        } catch (Exception e) {
            throw new Exception("Ocorreu um erro: " + e.getMessage());
        }
    }

}
