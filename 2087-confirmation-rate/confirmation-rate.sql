select s.user_id, 
    round(ifnull((select count(*) from Confirmations c
    where s.user_id=c.user_id and c.action='confirmed')/
    (select count(*) from Confirmations c
    where s.user_id=c.user_id ),0),2)
confirmation_rate from Signups s;