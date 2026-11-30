
ALTER TABLE employee_skill DROP CONSTRAINT employee_skill_pkey;
ALTER TABLE employee_skill ADD COLUMN id BIGSERIAL PRIMARY KEY;
ALTER TABLE employee_skill
    ADD CONSTRAINT uq_employee_skill UNIQUE (employee_id, skill_id);