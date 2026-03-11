INSERT INTO movie (title, director, genre, release_year, description) VALUES
                                                                          ('Psycho', 'Alfred Hitchcock', 'Horror', 1960, 'Who want to spend a nice evening in the Bates Motel?'),
                                                                          ('On The Beach', 'Stanley Kramer', 'Dystopia', 1959, 'The war is over, no won! Contaminated air current will slowly contaminate the entire hemisphere and the Earth will be wiped out.'),
                                                                          ('Baader Meinhof-Komplex', 'Uli Edel', 'Action', 2008, 'The true story of RAF');

INSERT INTO review (rating, comment, reviewer, created_date, movie_id) VALUES
                                                                           (5, 'The best Hitchcock ever!', 'Per', '2026-01-15 10:00:00', 1),
                                                                           (4, 'My favourite film', 'Bob', '2026-01-16 14:00:00', 1),
                                                                           (5, 'Everyone should watch this film!', 'Charlie', '2026-02-01 09:00:00', 2),
                                                                           (4, 'Scary film', 'Diana', '2026-02-02 11:00:00', 2),
                                                                           (5, 'Very improving film about the terrorism in West-Germany', 'Eve', '2026-02-10 16:00:00', 3),
                                                                           (4, 'Very interesting film!', 'Frank', '2026-02-11 12:00:00', 3);