INSERT IGNORE INTO institucion (id, emri, lloji, kontakti) VALUES
(1, 'Komuna e Prishtinës', 'KOMUNA', 'info@prishtina.example'),
(2, 'Ujësjellësi Rajonal Prishtina', 'UJESJELLESI', 'info@ujesjellesi.example'),
(3, 'Operatori i Energjisë', 'ENERGJETIKA', 'info@energjia.example'),
(4, 'Operatori i Telekomit', 'TELEKOMI', 'info@telekomi.example');

INSERT IGNORE INTO rruge (id, emri, komuna) VALUES
(1, 'Bulevardi Bill Klinton', 'Prishtinë'),
(2, 'Rruga Agim Ramadani', 'Prishtinë');

INSERT IGNORE INTO segment_rruge (id, kodi, km_fillimi, km_mbarimi, rruga_id) VALUES
(1, 'BK-01', 0.0, 1.5, 1),
(2, 'BK-02', 1.5, 3.2, 1),
(3, 'AR-01', 0.0, 0.8, 2);

INSERT IGNORE INTO koordinator (id, emri, mbiemri, email, institucion_id) VALUES
(1, 'Arben', 'Krasniqi', 'koordinatori@einfra.example', 1);

INSERT IGNORE INTO rregull_prioriteti (id, emertimi, pershkrimi, prioriteti, aktiv) VALUES
(1, 'NentokesoriParaSiperfaqesorit', 'Punimet nëntokësore kryhen para atyre sipërfaqësore.', 1, true),
(2, 'MeIHershmiIPari', 'Punimi që fillon më herët kryhet i pari.', 2, true);

INSERT IGNORE INTO perdorues (id, email, fjalekalimi, roli, institucion_id, koordinator_id) VALUES
(1, 'komuna@einfra.example', 'c8b1d66e2b1842a2b6eade0e2bcdf822b3797e16ecb9306bc4e1bef4cb1728ef', 'INSTITUCION', 1, NULL),
(2, 'ujesjellesi@einfra.example', '5df16a3f53aeac523cb35ec9ad31478bf7203dac5bcbe71ca5e2efe713b81fee', 'INSTITUCION', 2, NULL),
(3, 'energjia@einfra.example', 'b3dcf1bb77c11e1e1a8b9b422e88553786facb7509e6d015df3ef475ffcf2d69', 'INSTITUCION', 3, NULL),
(4, 'telekomi@einfra.example', 'd1baddc4c06fcae7adfbcebf3dd7453e1c56176a605b71fdd05ade0a1ab53ac5', 'INSTITUCION', 4, NULL),
(5, 'koordinatori@einfra.example', 'bdd8526dea37e798f108d132ba3da994665a1c74e0559ce9c71162e4cc06c592', 'KOORDINATOR', NULL, 1),
(6, 'admin@einfra.example', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN', NULL, NULL);