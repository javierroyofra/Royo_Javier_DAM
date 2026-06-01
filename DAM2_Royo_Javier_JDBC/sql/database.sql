CREATE TABLE LABORATORIOS (
    Id_laboratorio SERIAL,
    Nombre VARCHAR(50),
    Pais VARCHAR(50),
    Autor_Examen VARCHAR(50),
    CONSTRAINT PK_ID_LABORATORIOS PRIMARY KEY(Id_laboratorio),
    CONSTRAINT NN_AUTOR_EXAMEN CHECK (Autor_Examen IS NOT NULL)
);

CREATE TABLE MUESTRAS_ADN(
    Id_muestrasADN SERIAL,
    Codigo VARCHAR(50),
    Tipo VARCHAR(50),
    Fecha_extraccion DATE,
    Id_laboratorio INTEGER,
    Autor_Examen VARCHAR(50),
    CONSTRAINT PK_Id_muestrasADN PRIMARY KEY(Id_muestrasADN),
    CONSTRAINT FK_Id_laboratorio FOREIGN KEY(Id_laboratorio) REFERENCES LABORATORIOS(Id_laboratorio),
    CONSTRAINT NN_AUTOR_EXAMEN CHECK (Autor_Examen IS NOT NULL)
);

CREATE TABLE ANALISIS(
    Id_analisis SERIAL,
    Mutacion_detectada BOOLEAN DEFAULT FALSE,
    Porcentaje_coindencia NUMERIC(2),
    Observaciones VARCHAR(150),
    Id_muestrasADN INTEGER,
    Autor_Examen VARCHAR(50),
    CONSTRAINT PK_Id_analisis PRIMARY KEY(Id_analisis),
    CONSTRAINT FK_Id_muestrasADN FOREIGN KEY(Id_muestrasADN) REFERENCES MUESTRAS_ADN(Id_muestrasADN),
    CONSTRAINT NN_AUTOR_EXAMEN CHECK (Autor_Examen IS NOT NULL)
);




