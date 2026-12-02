# Write your MySQL query statement below
-- Select firstName, lastName, city, state from Person left outer join Address On (Person.personId =  Address.personId);

select p.firstName, p.lastName, a.city, a.state
from Person p
left join address a
on p.personId=a.personId