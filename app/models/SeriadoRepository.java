package models;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import javax.inject.Inject;
import javax.inject.Singleton;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.typesafe.config.Config;

import play.inject.ApplicationLifecycle;

@Singleton
public class SeriadoRepository {

	private final MongoCollection<Document> collection;

	@Inject
	public SeriadoRepository(Config config,ApplicationLifecycle lifecycle) {
		MongoClient client = MongoClients.create("mongodb://" + config.getString("mongodb.servers"));
		lifecycle.addStopHook(() -> {
			client.close();
			return CompletableFuture.completedFuture(null);
		});
		collection = client.getDatabase(config.getString("mongodb.database")).getCollection("seriados");
	}

	public List<Seriado> all() {
		return collection.find().map(SeriadoRepository::paraSeriado).into(new ArrayList<>());
	}

	/**
	 * Seriado com o id informado, ou null se nao existir
	 */
	public Seriado findById(String id) {
		System.out.println("Busca por id = " + id);
		if (!ObjectId.isValid(id)) { return null; }
		Document documento = collection.find(porId(id)).first();
		Seriado seriado = documento == null ? null : paraSeriado(documento);
		System.out.println("seriado= " + seriado);
		return seriado;
	}

	public void insert(Seriado seriado) {
		System.out.println("Adicionando seriado:" + seriado);
		collection.insertOne(paraDocumento(seriado));
	}

	public void update(Seriado seriado) {
		System.out.println("Alterando seriado:" + seriado);
		collection.replaceOne(porId(seriado.getId()),paraDocumento(seriado));
	}

	public void remove(String id) {
		System.out.println("Removendo id = " + id);
		if (ObjectId.isValid(id)) {
			collection.deleteOne(porId(id));
		}
	}

	private static org.bson.conversions.Bson porId(String id) {
		return Filters.eq("_id",new ObjectId(id));
	}

	private static Seriado paraSeriado(Document documento) {
		Seriado seriado = new Seriado();
		seriado.setId(String.valueOf(documento.get("_id")));
		seriado.setNome(documento.getString("nome"));
		seriado.setPersonagens(documento.getList("personagens",String.class));
		return seriado;
	}

	private static Document paraDocumento(Seriado seriado) {
		return new Document("nome",seriado.getNome()).append("personagens",seriado.getPersonagens());
	}

}
