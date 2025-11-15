package example.cashcard;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


// identifica a classe como um controlador REST
@RestController
// mapeia as requisicoes para o caminho /cashcards
@RequestMapping("/cashcards")
public class CashCardController {

    //informa o tipo de requisição (GET) e qual endereço sera mapeado 
    @GetMapping("/{requestedId}")
    //mapeia o parametro de caminho {requestedId} para o parametro do metodo findById
    public ResponseEntity<CashCard> findById(@PathVariable Long requestedId){
        // cria um novo objeto CashCard com o id solicitado e um valor fixo de 123.45
        CashCard cashCard = new CashCard(requestedId, 123.45);
        // retorna a resposta HTTP com o objeto CashCard no corpo
        return ResponseEntity.ok(cashCard);
    }
    
}
