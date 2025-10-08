create table if not exists modular_desired_business_attributes(
desired_business_attributes_code bigint not null,
modular_data varchar(255) null,
data_reqion varchar(255) null,
desired_business_attributes_team varchar(255) null,
contact varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint modular_desired_business_attributes_pk primary key(desired_business_attributes_code));