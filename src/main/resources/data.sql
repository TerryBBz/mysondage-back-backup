INSERT IGNORE INTO role (id, name) VALUES (1, 'USER');
INSERT IGNORE INTO role (id, name) VALUES (2, 'MANAGER');
INSERT IGNORE INTO role (id, name) VALUES (3, 'ADMIN');

INSERT IGNORE INTO category (id, category) VALUES (1, 'RH');
INSERT IGNORE INTO category (id, category) VALUES (2, 'Technique');
INSERT IGNORE INTO category (id, category) VALUES (3, 'Management');
INSERT IGNORE INTO category (id, category) VALUES (4, 'Santé');

-- Utilisateurs de test (mot de passe : password)
INSERT IGNORE INTO users (id, first_name, last_name, email, password, role_id) VALUES
(10, 'Alice',  'Martin',  'alice@test.com',  '$2y$10$gdkP9NKNd1W9Zeqx3cagGuggR12xX6JcCTCCn/u3iw7m8pzyMqUzm', 1),
(11, 'Bob',    'Dupont',  'bob@test.com',    '$2y$10$gdkP9NKNd1W9Zeqx3cagGuggR12xX6JcCTCCn/u3iw7m8pzyMqUzm', 1),
(12, 'Claire', 'Bernard', 'claire@test.com', '$2y$10$gdkP9NKNd1W9Zeqx3cagGuggR12xX6JcCTCCn/u3iw7m8pzyMqUzm', 1),
(13, 'David',  'Leroy',   'david@test.com',  '$2y$10$gdkP9NKNd1W9Zeqx3cagGuggR12xX6JcCTCCn/u3iw7m8pzyMqUzm', 1),
(14, 'Emma',   'Petit',   'emma@test.com',   '$2y$10$gdkP9NKNd1W9Zeqx3cagGuggR12xX6JcCTCCn/u3iw7m8pzyMqUzm', 1),
(15, 'Terry',  'Bouleau', 'a',              '$2a$10$rEysz.4k6ZIUTctXOmQ9vOaxbOGW5iLPlREo4nEd3XhGNO93UZAV.', 3);

-- Questions de test
INSERT IGNORE INTO question (id, content) VALUES
(10, 'Comment évaluez-vous l ambiance de travail ?'),
(11, 'Êtes-vous satisfait de votre manager ?'),
(12, 'Les outils techniques mis à disposition sont-ils adaptés ?'),
(13, 'Comment évaluez-vous la communication interne ?'),
(14, 'Recommanderiez-vous cette entreprise à vos proches ?'),
(15, 'Votre charge de travail est-elle raisonnable ?'),
(16, 'La qualité du code de votre équipe est-elle satisfaisante ?'),
(17, 'Les réunions sont-elles efficaces ?'),
(18, 'Votre bien-être au travail est-il pris en compte ?'),
(19, 'Les formations proposées sont-elles pertinentes ?');

-- Sondages de test
INSERT IGNORE INTO sondage (id, title, description, creator_id, category_id, creation_date, end_date) VALUES
(10, 'Satisfaction RH',         'Sondage sur la satisfaction des ressources humaines', 10, 1, '2026-01-15 10:00:00', '2026-06-30 23:59:59'),
(11, 'Environnement Technique', 'Sondage sur les outils et pratiques techniques',      10, 2, '2026-01-15 10:00:00', '2026-06-30 23:59:59'),
(12, 'Management Général',      'Sondage sur les pratiques managériales',              10, 3, '2026-01-15 10:00:00', '2026-06-30 23:59:59'),
(13, 'Conditions de Travail',   'Sondage sur les conditions de travail quotidiennes',  10, 1, '2026-01-15 10:00:00', '2026-06-30 23:59:59'),
(14, 'Bien-être et Formation',  'Sondage sur la santé et les opportunités de formation', 10, 4, '2026-01-15 10:00:00', '2026-06-30 23:59:59');

-- Association sondage <-> questions (2 questions par sondage)
INSERT IGNORE INTO sondage_questions (sondage_id, questions_id) VALUES
(10, 10), (10, 11),
(11, 12), (11, 13),
(12, 14), (12, 15),
(13, 16), (13, 17),
(14, 18), (14, 19);

-- Association sondage <-> utilisateurs (tous les users ont tous les sondages)
INSERT IGNORE INTO sondage_user (sondage_id, user_id) VALUES
(10, 10), (10, 11), (10, 12), (10, 13), (10, 14),
(11, 10), (11, 11), (11, 12), (11, 13), (11, 14),
(12, 10), (12, 11), (12, 12), (12, 13), (12, 14),
(13, 10), (13, 11), (13, 12), (13, 13), (13, 14),
(14, 10), (14, 11), (14, 12), (14, 13), (14, 14);

-- Réponses (distributions variées par question)
INSERT INTO response (user_id, question_id, sondage_id, response) VALUES
-- Q10 ambiance : majorité 4
(10, 10, 10, 4), (11, 10, 10, 4), (12, 10, 10, 3), (13, 10, 10, 4), (14, 10, 10, 3),
-- Q11 manager : tendance positive
(10, 11, 10, 5), (11, 11, 10, 4), (12, 11, 10, 5), (13, 11, 10, 2), (14, 11, 10, 4),
-- Q12 outils : très positif
(10, 12, 11, 5), (11, 12, 11, 4), (12, 12, 11, 5), (13, 12, 11, 4), (14, 12, 11, 3),
-- Q13 communication : plutôt négatif
(10, 13, 11, 2), (11, 13, 11, 3), (12, 13, 11, 2), (13, 13, 11, 4), (14, 13, 11, 2),
-- Q14 recommander : très positif
(10, 14, 12, 4), (11, 14, 12, 5), (12, 14, 12, 4), (13, 14, 12, 5), (14, 14, 12, 3),
-- Q15 charge de travail : mitigé
(10, 15, 12, 2), (11, 15, 12, 3), (12, 15, 12, 2), (13, 15, 12, 1), (14, 15, 12, 3),
-- Q16 qualité code : très positif
(10, 16, 13, 4), (11, 16, 13, 5), (12, 16, 13, 4), (13, 16, 13, 5), (14, 16, 13, 4),
-- Q17 réunions : mitigé
(10, 17, 13, 3), (11, 17, 13, 2), (12, 17, 13, 3), (13, 17, 13, 3), (14, 17, 13, 2),
-- Q18 bien-être : mixte
(10, 18, 14, 4), (11, 18, 14, 3), (12, 18, 14, 2), (13, 18, 14, 4), (14, 18, 14, 3),
-- Q19 formations : dispersé
(10, 19, 14, 2), (11, 19, 14, 4), (12, 19, 14, 3), (13, 19, 14, 2), (14, 19, 14, 1)
ON DUPLICATE KEY UPDATE response = VALUES(response);