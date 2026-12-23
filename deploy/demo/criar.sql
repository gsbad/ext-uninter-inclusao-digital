-- 20 participantes FICTÍCIOS para demonstrar o painel. Não são resultados reais.
-- Marcados pelo telefone (61) 90000-00xx; apagar com remover.sql.
BEGIN;
CREATE TEMP TABLE demo (n int, nome text, idade text, inicial text, quiz text) ON COMMIT DROP;
INSERT INTO demo VALUES
  (1, 'Maria Aparecida Lopes', 'SIXTY_TO_SIXTY_NINE', '12121', '21223'),
  (2, 'José Raimundo Farias', 'SEVENTY_TO_SEVENTY_NINE', '33221', '21213'),
  (3, 'Antônia Ferreira Dias', 'SEVENTY_TO_SEVENTY_NINE', '23322', '11223'),
  (4, 'Francisco Alves Moura', 'SIXTY_TO_SIXTY_NINE', '11111', '21223'),
  (5, 'Terezinha Batista Rocha', 'EIGHTY_OR_MORE', '22323', '22123'),
  (6, 'Sebastião Nunes Prado', 'EIGHTY_OR_MORE', '22323', '11312'),
  (7, 'Luzia Cardoso Vieira', 'SIXTY_TO_SIXTY_NINE', '13231', '21221'),
  (8, 'Raimunda Teixeira Leal', 'SEVENTY_TO_SEVENTY_NINE', '31221', '21123'),
  (9, 'João Evangelista Pires', 'SEVENTY_TO_SEVENTY_NINE', '32333', '22223'),
  (10, 'Ivone Marques Duarte', 'SIXTY_TO_SIXTY_NINE', '11211', '21223'),
  (11, 'Benedito Ramos Coelho', 'EIGHTY_OR_MORE', '23322', '32131'),
  (12, 'Conceição Barros Lima', 'SEVENTY_TO_SEVENTY_NINE', '31211', '21222'),
  (13, 'Geraldo Peixoto Neves', 'SIXTY_TO_SIXTY_NINE', '11131', '21223'),
  (14, 'Neuza Fonseca Aguiar', 'SEVENTY_TO_SEVENTY_NINE', '33323', '11213'),
  (15, 'Osvaldo Tavares Brito', 'EIGHTY_OR_MORE', '32323', '21131'),
  (16, 'Zilda Monteiro Reis', 'SIXTY_TO_SIXTY_NINE', '11211', '21323'),
  (17, 'Manoel Siqueira Campos', 'SEVENTY_TO_SEVENTY_NINE', '22321', '12221'),
  (18, 'Dalva Azevedo Cunha', 'SIXTY_TO_SIXTY_NINE', '31231', '23223'),
  (19, 'Aparecida Guedes Melo', 'EIGHTY_OR_MORE', '22323', '21'),
  (20, 'Valdemar Queiroz Santana', 'SEVENTY_TO_SEVENTY_NINE', '33322', '');

INSERT INTO participant (full_name, age_range, phone, created_at)
SELECT nome, idade, '(61) 90000-00' || lpad(n::text, 2, '0'), now() - (21 - n) * interval '7 minutes'
FROM demo ORDER BY n;

CREATE TEMP TABLE dp ON COMMIT DROP AS
SELECT d.*, p.id AS pid, p.created_at AS t
FROM demo d JOIN participant p ON p.phone = '(61) 90000-00' || lpad(d.n::text, 2, '0');

-- ids das opções: pergunta * 100 + posição (V3 e V5)
INSERT INTO initial_answer (participant_id, question_id, option_id, answered_at)
SELECT pid, q, q * 100 + substr(inicial, q, 1)::int, t + q * interval '20 seconds'
FROM dp, generate_series(1, 5) q WHERE length(inicial) >= q;

INSERT INTO quiz_answer (participant_id, question_id, option_id, answered_at)
SELECT pid, q, q * 100 + substr(quiz, q, 1)::int, t + interval '4 minutes' + q * interval '25 seconds'
FROM dp, generate_series(1, 5) q WHERE length(quiz) >= q;

INSERT INTO quiz_result (participant_id, score, total_questions, completed_at)
SELECT dp.pid, count(*) FILTER (WHERE o.is_correct), 5, max(a.answered_at)
FROM dp JOIN quiz_answer a ON a.participant_id = dp.pid JOIN quiz_option o ON o.id = a.option_id
GROUP BY dp.pid HAVING count(*) = 5;
COMMIT;
