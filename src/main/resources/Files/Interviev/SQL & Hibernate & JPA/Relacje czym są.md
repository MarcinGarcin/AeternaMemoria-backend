Relacje odnoszą się do powiązań między tabelami w bazie danych oraz ich odwzorowania w obiektowym modelu aplikacji.

Zarówno w SQL jak i hibernate mamy 3 rodzaje relacji
- Jeden do jednego (1:1) – każdemu rekordowi w jednej tabeli odpowiada dokładnie jeden rekord w drugiej tabeli.
```
	@Entity
class Passport {
    @Id @GeneratedValue
    private Long id;
    private String number;

    @OneToOne(mappedBy = "passport")
    private Student student;
}

@Entity
class Student {
    @Id @GeneratedValue
    private Long id;
    private String name;

    @OneToOne
    @JoinColumn(name = "passport_id")
    private Passport passport;
}

```


- Jeden do wielu (1:N) – jednemu rekordowi w jednej tabeli może odpowiadać wiele rekordów w drugiej tabeli.
```
	@Entity
class Teacher {
    @Id @GeneratedValue
    private Long id;
    private String name;

    @OneToMany(mappedBy = "teacher")
    private List<Course> courses;
}

@Entity
class Course {
    @Id @GeneratedValue
    private Long id;
    private String title;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;
}

```

- Wiele do wielu (N:M) – wiele rekordów z jednej tabeli może być powiązanych z wieloma rekordami z drugiej tabeli, zwykle poprzez tabelę pośredniczącą.
```
	@Entity
class Student {
    @Id @GeneratedValue
    private Long id;
    private String name;

    @ManyToMany
    @JoinTable(
        name = "student_course",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;
}

@Entity
class Course {
    @Id @GeneratedValue
    private Long id;
    private String title;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;
}

```