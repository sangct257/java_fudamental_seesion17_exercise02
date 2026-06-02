create database todo_db;

create table tasks(
    id serial primary key ,
    task_name varchar(100) not null ,
    status varchar(100) not null
);

create or replace procedure proc_add_task(
    p_task_name varchar(100),
    p_status varchar(100)
)
language plpgsql
as $$
    begin
        insert into tasks(task_name, status) values (p_task_name,p_status);
    end ;
$$;

create or replace procedure proc_list_tasks(
    inout p_result_set refcursor
)
language plpgsql
as $$
    begin
        open p_result_set for
        select * from tasks;
    end ;
$$;

create or replace procedure pro_update_task_status(
    p_id int,
    p_status varchar(100)
)
language plpgsql
as $$
    begin
        update tasks
        set status = p_status
        where id = p_id;
    end ;
$$;

create or replace procedure proc_delete_task(
    p_id int
)
language plpgsql
as $$ begin
    delete from tasks where id = p_id;
    end; $$;

create or replace procedure proc_search_task_by_name(
    p_task_name varchar(100),
    inout p_result refcursor
)
language plpgsql
as $$
    begin
        open p_result for
        select * from tasks where task_name ilike p_task_name;
    end ;
    $$;
end;

create or replace procedure proc_task_statistics(
    inout p_result refcursor
)
language plpgsql
as $$
    begin
        open p_result for
        select status,count(*) as "total" from tasks
        group by status;
    end ;
$$;
