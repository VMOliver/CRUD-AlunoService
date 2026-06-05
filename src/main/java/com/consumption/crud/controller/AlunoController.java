package com.consumption.crud.controller;

import com.consumption.crud.models.AlunoModel;
import com.consumption.crud.repositories.AlunoRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@CrossOrigin("*")
@AllArgsConstructor
public class AlunoController {
    private AlunoRepository alunoRepository;

    @GetMapping
    public ResponseEntity<List<AlunoModel>> pegarTodosAlunos(){
        return new ResponseEntity<>(alunoRepository.findAll(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<AlunoModel> criarNovoAluno(@RequestBody AlunoModel novoAluno){
        novoAluno.setId(null);
        return new ResponseEntity<>(alunoRepository.save(novoAluno), HttpStatus.OK);
    }
    @PutMapping
    public ResponseEntity<AlunoModel> atualizarAluno(@PathVariable Integer id,
                                                     @RequestBody AlunoModel alunoAtualizado){
        return alunoRepository.findById(id).map(alunoExistente ->{

            alunoExistente.setNomeALuno(alunoAtualizado.getNomeALuno());
            alunoExistente.setSobreNomeAluno(alunoAtualizado.getSobreNomeAluno());
            alunoExistente.setEmailALuno(alunoAtualizado.getEmailALuno());
            alunoExistente.setCpfAluno(alunoAtualizado.getCpfAluno());
            alunoExistente.setRgALuno(alunoAtualizado.getRgALuno());

            AlunoModel registroAtualizado = alunoRepository.save(alunoExistente);
            return new ResponseEntity<>(registroAtualizado, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @DeleteMapping
    public ResponseEntity<AlunoModel> deletarAluno(@PathVariable Integer id){
        alunoRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
