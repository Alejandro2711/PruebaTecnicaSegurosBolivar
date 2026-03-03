
    create table clientes (
        activo bit not null,
        fecha_actualizacion datetime2(7),
        fecha_creacion datetime2(7),
        id bigint identity not null,
        persona_id bigint not null,
        primary key (id)
    );

    create table personas (
        fecha_actualizacion datetime2(7),
        fecha_creacion datetime2(7),
        fecha_nacimiento datetime2(7) not null,
        id bigint identity not null,
        numero_documento varchar(15) not null,
        tipo_documento varchar(20) not null check ((tipo_documento in ('CC','CE','PASAPORTE','NIT'))),
        apellidos varchar(100) not null,
        email varchar(100) not null,
        nombres varchar(100) not null,
        telefono varchar(100) not null,
        primary key (id)
    );

    alter table clientes 
       add constraint UKs5rbagjv82ahvnk68pu5rky5i unique (persona_id);

    alter table personas 
       add constraint UKd42qrixq5p8o83yfc69e9lgsq unique (tipo_documento, numero_documento);

    alter table personas 
       add constraint UKlrw7flsg11d8nhgyvueqtnp8e unique (email);

    alter table personas 
       add constraint UK8kbmq008p7m4u7h9plo3dtimf unique (numero_documento);

    alter table clientes 
       add constraint FKqqdwv2x70kik01nxcgkxvh8ue 
       foreign key (persona_id) 
       references personas;
