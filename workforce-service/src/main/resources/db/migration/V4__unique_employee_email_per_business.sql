-- Also covers deactivated employees: they keep their email within the business.
CREATE UNIQUE INDEX uq_employee_business_email ON employee (business_id, lower(email));
