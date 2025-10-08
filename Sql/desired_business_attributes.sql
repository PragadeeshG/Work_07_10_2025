create table if not exists desired_business_attributes(
desired_business_attributes_code bigint not null,
desired_business_attributes_name varchar(255) null,
desired_business_attributes_desc varchar(255) null,
remarks varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint desired_business_attributes_pk primary key(desired_business_attributes_code));