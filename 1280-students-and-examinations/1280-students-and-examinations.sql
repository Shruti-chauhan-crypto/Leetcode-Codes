# Write your MySQL query statement below
select
    sd.student_id,
    sd.student_name,
    sd.subject_name,
    case
        when e.exams is null then 0
        else e.exams
    end as attended_exams
from (select 
        student_id,
        subject_name,
        count(*) as exams
    from Examinations
    group by student_id, subject_name) as e
right join (select 
        s.student_id,
        s.student_name,
        sub.subject_name
    from Students as s
    cross join Subjects as sub) as sd
on e.student_id = sd.student_id
and e.subject_name = sd.subject_name

order by sd.student_id, sd.subject_name
