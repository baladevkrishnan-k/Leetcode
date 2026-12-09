select a.name from Employee a
where (
    select count(*) from Employee b
    where b.managerId=a.id
)>4;