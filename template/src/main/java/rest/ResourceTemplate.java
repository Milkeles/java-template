package rest;

// import jakarta.inject.Inject;
// import jakarta.ws.rs.*;
// import jakarta.ws.rs.core.MediaType;
// import jakarta.ws.rs.core.Response;
// import java.util.List;

/*
 * JAX-RS RESOURCE: a REST endpoint class. Each method maps an HTTP verb +
 * path to a Java method, returning JSON. This is the API counterpart to the
 * JSF bean — both call the same repository, but this serves machines, not pages.
 */
// @Path("/items")                             // base path: /api/items
// @Produces(MediaType.APPLICATION_JSON)       // responses serialized to JSON
// @Consumes(MediaType.APPLICATION_JSON)       // request bodies parsed from JSON
// public class ResourceTemplate {

    // @Inject                                 // share the same persistence layer as the bean
    // private RepositoryTemplate repository;

    // @GET                                    // GET /api/items -> list all
    // public List<EntityTemplate> getAll() {
        // return repository.findAll();
    // }

    // @GET                                    // GET /api/items/{id} -> one by id
    // @Path("/{id}")                          // {id} is a path variable
    // public Response getById(@PathParam("id") Long id) {   // bind {id} to the parameter
        // EntityTemplate e = repository.findById(id);
        // if (e == null)                      // not found -> 404
            // return Response.status(Response.Status.NOT_FOUND).build();
        // return Response.ok(e).build();      // 200 + the object as JSON
    // }

    // @POST                                   // POST /api/items -> create
    // public Response create(EntityTemplate e) {            // JSON body -> object
        // EntityTemplate saved = repository.save(e);
        // return Response.status(Response.Status.CREATED).entity(saved).build();  // 201
    // }

    // @PUT                                    // PUT /api/items/{id} -> update
    // @Path("/{id}")
    // public Response update(@PathParam("id") Long id, EntityTemplate e) {
        // e.setId(id);                        // force the id from the URL onto the object
        // return Response.ok(repository.save(e)).build();
    // }

    // @DELETE                                 // DELETE /api/items/{id}
    // @Path("/{id}")
    // public Response delete(@PathParam("id") Long id) {
        // repository.delete(id);
        // return Response.noContent().build();  // 204, empty body
    // }
// }