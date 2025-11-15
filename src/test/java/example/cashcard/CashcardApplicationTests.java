package example.cashcard;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;


// iniciara o servidor na porta randomica
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CashcardApplicationTests {

	@Autowired
	// solicita ao sprinf para criar um objeto para fazer requisicoes REST
	private TestRestTemplate restTemplate;

	@Test
	// testando o endpoint /cashcards/99
	void shouldReturnACashCardWhenDataIsSaved(){
		// o "restTemplate" faz a requisicao GET para o endpoint /cashcards/99
		//retornando a resposta como um objeto ResponseEntity capturado pela variavel "response"
		ResponseEntity<String> response = restTemplate.getForEntity("/cashcards/99", String.class);
		// verifica se o status da resposta e 200 OK
		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

		// analisa o corpo da resposta JSON usando JsonPath
		DocumentContext documentContext = JsonPath.parse(response.getBody());
		// extrai o valor do campo "id" do JSON
		Number id = documentContext.read("$.id");
		// verifica se o id retornado e igual a 99
		assertThat(id).isEqualTo(99);
		// extrai o valor do campo "amount" do JSON
		Double amount = documentContext.read("$.amount");
		// verifica se o amount retornado e igual a 123.45
		assertThat(amount).isEqualTo(123.45);
	}

}
