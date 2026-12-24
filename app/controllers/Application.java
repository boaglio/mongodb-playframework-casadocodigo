package controllers;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import models.Seriado;
import models.SeriadoRepository;
import play.data.DynamicForm;
import play.data.FormFactory;
import play.mvc.Controller;
import play.mvc.Http;
import play.mvc.Result;

public class Application extends Controller {

	private static final int TOTAL_DE_PERSONAGENS = 6;

	private final SeriadoRepository repository;

	private final FormFactory formFactory;

	@Inject
	public Application(SeriadoRepository repository,FormFactory formFactory) {
		this.repository = repository;
		this.formFactory = formFactory;
	}

	/**
	 * GET /
	 */
	public Result index(Http.Request request) {
		return ok(views.html.index.render(repository.all()));
	}

	/**
	 * GET /novo
	 */
	public Result novo(Http.Request request) {
		return ok(views.html.novo.render(request));
	}

	/**
	 * GET /:id
	 */
	public Result detalhar(Http.Request request,String id) {
		Seriado seriado = repository.findById(id);
		if (seriado == null) { return notFound("Seriado não encontrado"); }
		return ok(views.html.alterar.render(seriado,request));
	}

	/**
	 * POST /:id
	 */
	public Result alterar(Http.Request request,String id) {
		if (repository.findById(id) == null) { return notFound("Seriado não encontrado"); }
		Seriado seriado = doFormulario(request);
		seriado.setId(id);
		repository.update(seriado);
		return redirect(routes.Application.index());
	}

	/**
	 * POST /
	 */
	public Result gravar(Http.Request request) {
		repository.insert(doFormulario(request));
		return redirect(routes.Application.index());
	}

	/**
	 * POST /:id/remover
	 */
	public Result remover(String id) {
		repository.remove(id);
		return redirect(routes.Application.index());
	}

	private Seriado doFormulario(Http.Request request) {
		DynamicForm form = formFactory.form().bindFromRequest(request);
		List<String> personagens = new ArrayList<>();
		for (int i = 1; i <= TOTAL_DE_PERSONAGENS; i++) {
			personagens.add(form.get("personagem" + i));
		}
		Seriado seriado = new Seriado();
		seriado.setNome(form.get("nome"));
		seriado.setPersonagens(personagens);
		return seriado;
	}

}
