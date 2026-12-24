package models;

import java.util.List;

public class Seriado {

	private String id;

	private String nome;

	private List<String> personagens;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<String> getPersonagens() {
		return personagens;
	}

	public void setPersonagens(List<String> personagens) {
		this.personagens = personagens;
	}

	/**
	 * Personagem na posicao informada, ou vazio se nao existir
	 */
	public String personagem(int posicao) {
		if (personagens == null || posicao >= personagens.size() || personagens.get(posicao) == null) { return ""; }
		return personagens.get(posicao);
	}

	@Override
	public String toString() {
		return "Seriado [id=" + id + ", nome=" + nome + ", personagens=" + personagens + "]";
	}

}
