-- src/main/resources/db/migration/V1__create_sales_table.sql

-- Create the table
CREATE TABLE sales (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    salesamount NUMERIC(10, 2) DEFAULT 0.00,
    salesdate TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create a reusable trigger function for updating timestamps
CREATE OR REPLACE FUNCTION trigger_set_timestamp()
RETURNS TRIGGER AS $$
BEGIN
  NEW.updated_at = NOW();
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Attach the trigger to the sales table
CREATE TRIGGER set_timestamp_sales
BEFORE UPDATE ON sales
FOR EACH ROW
EXECUTE FUNCTION trigger_set_timestamp();
