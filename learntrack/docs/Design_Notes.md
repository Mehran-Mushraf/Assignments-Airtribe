# Design notes

- **ArrayList instead of an array:** the number of students, courses, and
  enrollments changes at runtime. ArrayList grows as records are added, so
  there is no need to choose a fixed array size.
- **Static members:** `IdGenerator` uses separate static counters and methods
  for student, course, and enrollment IDs. Each counter is shared across
  instances and lasts only for the lifetime of the program.
- **Inheritance:** `Student` and `Trainer` extend `Person`, sharing identity
  and contact fields. `Student` calls the `Person` constructor using `super`
  and overrides `getDisplayName` to include its batch.
- **Separation of concerns:** entities hold data, services manage collections
  and business rules, and `Main` handles the console menus, input, and output.
