package br.com.ifsp;

public class Filme {
	
	private Integer id;
	private String titulo;
	private Integer duracao;
	private Integer ano;
	private String generos;
	private Integer idade;
	
	//Constructor e Getter
	public Filme(Integer id, String titulo, Integer duracao, Integer ano, String generos, Integer idade) {
		this.id = id;
		this.titulo = titulo;
		this.duracao = duracao;
		this.ano = ano;
		this.generos = generos;
		this.idade = idade;
	}
	
	public Integer getId() {
		return id;
	}
	public String getTitulo() {
		return titulo;
	}
	public Integer getDuracao() {
		return duracao;
	}
	public Integer getAno() {
		return ano;
	}
	public String getGeneros() {
		return generos;
	}
	public Integer getIdade() {
		return idade;
	}
	
	
}
