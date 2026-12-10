# Write your MySQL query statement below

select max(salary) as SecondHighestSalary from Employee where salary not in (Select max(salary) from Employee) order by salary desc;