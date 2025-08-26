create table tarefas(
    id bigint not null auto_increment,
    nome varchar(100) not null,
    dataEntrega varchar(10) not null,
    responsavel varchar(100) not null,

    primary key(id)
);