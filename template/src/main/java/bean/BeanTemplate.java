package bean;

// import jakarta.annotation.PostConstruct;
// import jakarta.enterprise.context.RequestScoped;
// import jakarta.inject.Inject;
// import jakarta.inject.Named;
// import java.util.List;

/*
 * JSF MANAGED BEAN: the glue between an .xhtml view and the backend.
 * Holds page state, exposes data via getters, and runs action methods
 * when buttons/links are clicked. @Named makes it reachable from EL.
 */
// @Named                                      // expose to views as #{beanTemplate}
// @RequestScoped                              // new instance per request (@ViewScoped survives postbacks)
// public class BeanTemplate {

    // @Inject                                 // CDI supplies the repository (no "new")
    // private RepositoryTemplate repository;

    // private List<EntityTemplate> items;     // data shown in the view
    // private EntityTemplate current = new EntityTemplate();  // backs an input form

    // @PostConstruct                          // runs once after injection; load initial data here
    // public void init() {
        // items = repository.findAll();
		// current = new EntityTemplate();
    // }

    // action method for <h:commandButton action="#{beanTemplate.save}"/>
    // public String save() {
        // repository.save(current);           // persist the form data
        // current = new EntityTemplate();     // clear the form
        // items = repository.findAll();       // refresh the list
        // return null;                        // null = stay on the same page
    // }

    // public List<EntityTemplate> getItems() { return items; }   // read by #{beanTemplate.items}

    // public EntityTemplate getCurrent() { return current; }     // form binding
    // public void setCurrent(EntityTemplate current) { this.current = current; }
// }