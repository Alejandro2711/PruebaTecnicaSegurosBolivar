
    create table beneficiarios (
        porcentaje_beneficio int,
        fecha_actualizacion datetime2(7),
        fecha_creacion datetime2(7),
        id bigint identity not null,
        persona_id bigint not null,
        poliza_vida_id bigint not null,
        parentesco varchar(50),
        primary key (id)
    );

    create table miembros_familia (
        tarifa_adicional numeric(38,2),
        fecha_actualizacion datetime2(7),
        fecha_creacion datetime2(7),
        id bigint identity not null,
        persona_id bigint not null,
        poliza_salud_id bigint not null,
        parentesco varchar(20) not null,
        primary key (id)
    );


    create table polizas (
        fecha_fin date,
        fecha_inicio date not null,
        prima_mensual numeric(15,2) not null,
        cliente_id bigint not null,
        fecha_actualizacion datetime2(7),
        fecha_creacion datetime2(7),
        id bigint identity not null,
        estado varchar(20) not null check ((estado in ('ACTIVA','INACTIVA','CANCELADA','VENCIDA'))),
        tipo_poliza varchar(31) not null check ((tipo_poliza in ('SALUD','VEHICULO','VIDA'))),
        numero_poliza varchar(50) not null,
        primary key (id)
    );

    create table polizas_salud (
        id bigint not null,
        cobertura varchar(30) not null check ((cobertura in ('SOLO_CLIENTE','CLIENTE_PADRES','CLIENTE_FAMILIA'))),
        primary key (id)
    );

    create table polizas_vehiculo (
        id bigint not null,
        primary key (id)
    );

    create table polizas_vida (
        monto_asegurado numeric(15,2) not null,
        id bigint not null,
        primary key (id)
    );

    create table vehiculos (
        anio int not null,
        fecha_actualizacion datetime2(7),
        fecha_creacion datetime2(7),
        id bigint identity not null,
        poliza_vehiculo_id bigint not null,
        placa varchar(10) not null,
        vin varchar(20),
        color varchar(30),
        marca varchar(50) not null,
        modelo varchar(50) not null,
        primary key (id)
    );


    alter table polizas 
       add constraint UKoxejx5x0mbuyk2ehwfoax70hk unique (numero_poliza);

    alter table vehiculos 
       add constraint UKa8w6omovfa10q8eyjalqas391 unique (placa);

    alter table beneficiarios 
       add constraint FKq7j1efcbi0h1s51sxh7ama8d2 
       foreign key (persona_id) 
       references personas;

    alter table beneficiarios 
       add constraint FKstqyxl12hxndgt8gw4hr6fnd8 
       foreign key (poliza_vida_id) 
       references polizas_vida;

    alter table miembros_familia 
       add constraint FK9fruk5vy79mf2vg4cw9ycsur9 
       foreign key (persona_id) 
       references personas;

    alter table miembros_familia 
       add constraint FK9avkbsxr88sbc62noai9wc8kg 
       foreign key (poliza_salud_id) 
       references polizas_salud;

    alter table polizas 
       add constraint FKh8ykjbaix0ku0a9fk1qx8ygbm 
       foreign key (cliente_id) 
       references clientes;

    alter table polizas_salud 
       add constraint FK1m2dbqu3t2o4f4gapnwbp1hxr 
       foreign key (id) 
       references polizas;

    alter table polizas_vehiculo 
       add constraint FKsn15oyyydas8a80mnx28na4rv 
       foreign key (id) 
       references polizas;

    alter table polizas_vida 
       add constraint FKlpuynp122io0nkuv3m3bjq5aa 
       foreign key (id) 
       references polizas;

    alter table vehiculos 
       add constraint FK6vg850nfjjb2j3gydr24e04xt 
       foreign key (poliza_vehiculo_id) 
       references polizas_vehiculo;
