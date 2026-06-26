CREATE DATABASE GAMEZONE;
GO

USE GAMEZONE;
GO



CREATE TABLE Usuario(

    id_usuario INT PRIMARY KEY IDENTITY(1,1),

    nombre VARCHAR(50) NOT NULL,

    apellido VARCHAR(50) NOT NULL,

    correo VARCHAR(100) UNIQUE NOT NULL,

    password VARCHAR(255) NOT NULL,

    rol VARCHAR(20) DEFAULT 'JUGADOR'
);

CREATE TABLE Jugador(

    id_jugador INT PRIMARY KEY IDENTITY(1,1),

    nickname VARCHAR(40) NOT NULL,

    nivel INT DEFAULT 1,

    puntos INT DEFAULT 0,

    id_usuario INT NOT NULL,

    FOREIGN KEY(id_usuario)
    REFERENCES Usuario(id_usuario)
);

CREATE TABLE Videojuego(

    id_videojuego INT PRIMARY KEY IDENTITY(1,1),

    nombre VARCHAR(50),

    genero VARCHAR(50),

    plataforma VARCHAR(50)
);

CREATE TABLE Equipo(

    id_equipo INT PRIMARY KEY IDENTITY(1,1),

    nombre_equipo VARCHAR(50),

    fecha_creacion DATE
);


CREATE TABLE EquipoJugador(

    id_equipo_jugador INT PRIMARY KEY IDENTITY(1,1),

    id_equipo INT,

    id_jugador INT,

    FOREIGN KEY(id_equipo)
    REFERENCES Equipo(id_equipo),

    FOREIGN KEY(id_jugador)
    REFERENCES Jugador(id_jugador)
);

CREATE TABLE Torneo(

    id_torneo INT PRIMARY KEY IDENTITY(1,1),

    nombre VARCHAR(50),

    fecha_inicio DATE,

    premio MONEY,

    estado VARCHAR(30),

    id_videojuego INT,

    FOREIGN KEY(id_videojuego)
    REFERENCES Videojuego(id_videojuego)
);

CREATE TABLE Inscripcion(

    id_inscripcion INT PRIMARY KEY IDENTITY(1,1),

    fecha_inscripcion DATE,

    id_equipo INT,

    id_torneo INT,

    FOREIGN KEY(id_equipo)
    REFERENCES Equipo(id_equipo),

    FOREIGN KEY(id_torneo)
    REFERENCES Torneo(id_torneo)
);

CREATE TABLE Partida(

    id_partida INT PRIMARY KEY IDENTITY(1,1),

    fecha_partida DATE,

    equipo1 INT,

    equipo2 INT,

    ganador INT,

    id_torneo INT,

    FOREIGN KEY(equipo1)
    REFERENCES Equipo(id_equipo),

    FOREIGN KEY(equipo2)
    REFERENCES Equipo(id_equipo),

    FOREIGN KEY(id_torneo)
    REFERENCES Torneo(id_torneo)
);



CREATE TABLE Ranking(

    id_ranking INT PRIMARY KEY IDENTITY(1,1),

    puntos INT,

    posicion INT,

    id_equipo INT UNIQUE,

    FOREIGN KEY(id_equipo)
    REFERENCES Equipo(id_equipo)
);

INSERT INTO Videojuego(nombre,genero,plataforma)
VALUES
('Valorant','FPS','PC'),
('League of Legends','MOBA','PC'),
('Counter Strike 2','FPS','PC');