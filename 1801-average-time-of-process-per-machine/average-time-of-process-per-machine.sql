select a.machine_id,round(avg(a.timestamp-b.timestamp),3) processing_time from Activity a
join Activity b
on a.machine_id=b.machine_id and a.process_id=b.process_id
where b.activity_type='start' and a.activity_type='end'
group by a.machine_id;