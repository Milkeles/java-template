package repository;

// import jakarta.ejb.Stateless;
// import jakarta.persistence.EntityManager;
// import jakarta.persistence.PersistenceContext;
// import jakarta.persistence.TypedQuery;
// import java.util.List;

/*
 * REPOSITORY (persistence layer): wraps the EntityManager and holds all
 * data-access logic for one entity. @Stateless gives container-managed
 * transactions, so methods commit/rollback automatically.
 */
// @Stateless                                  // EJB: transactions handled by the container
// public class RepositoryTemplate {

    // @PersistenceContext(unitName = "JPADefaultDataBaseConnection")  // must match persistence.xml
    // private EntityManager em;               // the JPA gateway for all DB operations

    // public EntityTemplate save(EntityTemplate e) {     // create or update
        // if (e.getId() == null) {            // no id yet -> it's a new row
            // em.persist(e);                  // INSERT
            // return e;
        // }
        // return em.merge(e);                 // existing row -> UPDATE
    // }

    // public EntityTemplate findById(Long id) {          // read one by primary key
        // return em.find(EntityTemplate.class, id);
    // }

    // public List<EntityTemplate> findAll() {            // read all rows
        // JPQL queries the ENTITY name, not the table name
        // TypedQuery<EntityTemplate> q =
            // em.createQuery("SELECT e FROM EntityTemplate e", EntityTemplate.class);
        // return q.getResultList();
    // }

    // public void delete(Long id) {                      // delete by id
        // EntityTemplate e = em.find(EntityTemplate.class, id);  // load it first
        // if (e != null) em.remove(e);        // remove only if it exists
    // }
// }