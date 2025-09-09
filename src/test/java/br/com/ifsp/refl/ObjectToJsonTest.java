package br.com.ifsp.refl;
import br.com.ifsp.Filme;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class ObjectToJsonTest {
	private final ObjectMapper om = new ObjectMapper();
	@Test
	void shouldConvertFilmeToJson() throws Exception {
		// arrange
		Filme filme = new Filme(1, "Nightmare on Elm Street", 120, 1981, "Terror", 18);
		ObjectToJson converter = new ObjectToJson();
		// act
		String json = converter.transform(filme);
		// assert (parseando para evitar dependência de formatação/ordem)
		JsonNode node = om.readTree(json);
		Assertions.assertEquals(1, node.get("id").asInt());
		Assertions.assertEquals("Nightmare on Elm Street", node.get("titulo").asText());
		Assertions.assertEquals(120, node.get("duracao").asInt());
		Assertions.assertEquals(1981, node.get("ano").asInt());
		Assertions.assertEquals("Terror", node.get("generos").asText());
		Assertions.assertEquals(18, node.get("idade").asInt());
	}
}