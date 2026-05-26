package entity;

// import jakarta.persistence.*;

/*
 * JPA ENTITY: a plain Java class mapped to a database table.
 * Each instance = one row. JPA reads/writes these via the EntityManager.
 */
// @Entity                                    // marks the class as a JPA-managed table
// @Table(name = "table_name")                // optional: set an explicit table name
// public class EntityTemplate {

    // @Id                                     // marks the primary key field
    // @GeneratedValue(strategy = GenerationType.IDENTITY)  // DB auto-generates the id
    // private Long id;

	//@Column(nullable = false)              // adds a NOT NULL constraint
	//@Column(name = "full_name")            // column name differs from the field name
	//@Column(length = 500)                  // VARCHAR length (default is 255)
	//@Column(unique = true)                 // adds a UNIQUE constraint
	//@Column(precision = 10, scale = 2)     // for BigDecimal money fields
	//@Column(updatable = false)             // value set on insert, never updated
    // @Column(nullable = false)               // maps a field to a column (here: NOT NULL)
    // private String someText;

    // @Column                                 // a plain column, default settings
    // private double someNumber;

    // @Enumerated(EnumType.STRING)            // store an enum as its name, not its ordinal
    // private SomeEnum someEnum;

    // @ManyToOne                              // many of these rows point to one other entity
    // @JoinColumn(name = "other_id")          // the foreign-key column holding the relation
    // private OtherEntity other;

    // @OneToMany(mappedBy = "other")          // inverse side; "other" is the field on the child
    // private List<ChildEntity> children;

    // public EntityTemplate() {}              // JPA requires a no-arg constructor

    // public Long getId() { return id; }      // getters/setters: JPA + JSF both need them
    // public void setId(Long id) { this.id = id; }

    // public String getSomeText() { return someText; }
    // public void setSomeText(String someText) { this.someText = someText; }
// }