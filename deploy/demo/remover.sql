-- Apaga só os participantes fictícios de criar.sql.
BEGIN;
CREATE TEMP TABLE alvo ON COMMIT DROP AS SELECT id FROM participant WHERE phone LIKE '(61) 90000-00__';
DELETE FROM quiz_result WHERE participant_id IN (SELECT id FROM alvo);
DELETE FROM quiz_answer WHERE participant_id IN (SELECT id FROM alvo);
DELETE FROM initial_answer WHERE participant_id IN (SELECT id FROM alvo);
DELETE FROM participant WHERE id IN (SELECT id FROM alvo);
COMMIT;
