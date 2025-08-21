Write SQL Query to create users
----------------------------------
create database userdb

use userdb

create table user
(
  id int primary key,
  username varchar(45),
  name varchar(45),
  email varchar(128),
  password varchar(20)
)

insert into user values(1,"mike","mike","mike@gmail.com","testing")
insert into user values(2,"adam","adam","adam@gmail.com","testing")

select * from user

Create registration table
-------------------------
create database userdb

use userdb

create table user
(
  id int primary key,
  username varchar(45),
  name varchar(45),
  email varchar(128),
  password varchar(20),
 
)

insert into user values(2,"mike","mike","mike@gmail.com","testing")

select * from user where email='mike@gmail.com' and password='testing'

create table registration
(
id int auto_increment primary key,
name varchar(45),
course varchar(60),
email varchar(145),
mobile varchar(10),
 user_id int
)
