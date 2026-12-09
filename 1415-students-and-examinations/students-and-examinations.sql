select st.student_id,st.student_name,s.subject_name,(
    select count(*) from Examinations e
    where e.student_id=st.student_id and e.subject_name=s.subject_name
) as attended_exams from Students as st
cross join Subjects s
order by st.student_id,s.subject_name;