# Inputs to try by hand

Type these into the running program. None of them may crash it.

| Menu | You type | Expected |
|---|---|---|
| Add | ID `S001` twice | Second time: "Not saved: ID S001 already exists." |
| Add | ID `1001` | Not saved: ID must look like S001 |
| Add | ID `s009` (lower case) | Saved as S009 (the program upper-cases IDs) |
| Add | name `A` | Not saved: name must be 2-50 characters |
| Add | course `MBA` | Not saved: course must be B.Tech, BCA or B.Sc. |
| Add | year `abc`, then `7`, then `3` | Asks again twice, then accepts 3 |
| Add | marks `101`, then `-1`, then `88` | Asks again twice, then accepts 88 |
| Search | `ra` | S001, S004, S007 |
| Update | ID `S099` | "No student with ID S099" |
| Delete | `S008`, then `n` | Nothing deleted |
| Summary | (with the 8 sample students) | 8 students, average 77.75, top three S002, S006, S004 |
| Exit | Ctrl+D or end of input | The program stops cleanly, no stack trace |
