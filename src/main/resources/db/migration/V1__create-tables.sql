create table if not exists cursos(
    id bigint not null auto_increment,
    nombre varchar(100) not null,
    categoria varchar(100) not null,
    primary key(id)
);

create table if not exists usuarios(
    id bigint not null auto_increment,
    nombre varchar(100) not null,
    correo_electronico varchar(150) not null unique,
    contrasena varchar(255) not null,
    primary key(id)

);

create table if not exists perfiles(
    id bigint not null auto_increment,
    nombre varchar(100) not null,
    primary key(id)
);

-- Relacion muchos a muchos entre usuario y perfiles
create table if not exists usuarios_perfiles(
    usuario_id bigint not null,
    perfil_id bigint not null,
    primary key(usuario_id,perfil_id),
    constraint fk_usuario foreign key (usuario_id) references usuarios(id),
    constraint fk_perfil foreign key (perfil_id) references perfiles(id)
);
create table if not exists topicos(
    id bigint not null auto_increment,
    titulo varchar(200) not null,
    mensaje text not null,
    fecha_creacion datetime not null,
    status varchar(50) not null,
    autor_id bigint not null,
    curso_id bigint not null,

    -- Define un id como la clave primaria (PK) de la tabla , es el identificador unico para cada consulta
    primary key(id),
    -- constraint -> sirve para nombrar una restriccion (regla de integridad) en la BD
    -- fk_topico_autor → es el nombre que le estás dando a la clave foránea (foreign key).
    -- autor_id es una clave foranea apunta a la columna id de la tabla usuarios
    constraint fk_topico_autor foreign key (autor_id) references usuarios(id),
    constraint fk_topico_curso foreign key (curso_id) references cursos(id)

);
create table if not exists respuestas(
    id bigint not null auto_increment,
    mensaje text not null,
    fecha_creacion datetime not null,
    solucion boolean not null default false,
    autor_id bigint not null,
    topico_id bigint not null,
    primary key (id),
    constraint fk_respuesta_autor foreign key (autor_id) references usuarios(id),
    constraint fk_respuesta_topico foreign key (topico_id) references topicos(id)
);