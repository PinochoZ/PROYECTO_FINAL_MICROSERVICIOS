const pool = require('../config/db');

const findByEmailOrUsername = async (email, username) => {
    const result = await pool.query(
        `SELECT * FROM usuario 
        WHERE email = $1 OR username = $2`,
        [email, username]
    );

    return result.rows;
};

const createUser = async (user) => {
    const result = await pool.query(
        `INSERT INTO usuario (
        nombre, "apellidoPaterno", "apellidoMaterno",
        "claveUsuario", email, telefono,
        username, password, estatus,
        "idRol", "idTipoUsuario", "idProgramaEducativo",
        "tiempoCreacion"
        ) VALUES ($1,$2,$3,$4,$5,$6,$7,$8,$9,$10,$11,$12,NOW()
        ) RETURNING *`,
        [
        user.nombre,
        user.apellidoPaterno,
        user.apellidoMaterno,
        user.claveUsuario,
        user.email,
        user.telefono,
        user.username,
        user.password,
        user.estatus,
        user.idRol,
        user.idTipoUsuario, 
        user.idProgramaEducativo
        ]
    );

    return result.rows[0];
};

const getById = async (id) => {
    const result = await pool.query(
        `SELECT
        u."idUsuario",
        r.nombre AS rol,
        CONCAT(
            u.nombre,' ',
            u."apellidoPaterno",' ',
            COALESCE(u."apellidoMaterno",'')
        ) AS "nombreCompleto",
        tu.nombre AS "tipoUsuario",
        pe.nombre AS "programaEducativo",
        u.username,
        u.email,
        u.telefono,
        u.estatus,
        u."claveUsuario",
        u."tiempoCreacion",
        u."tempoActualizacion"
        FROM usuario u
        INNER JOIN rol r
        ON r.idrol = u."idRol"
        INNER JOIN "tipoUsuario" tu
        ON tu."idTipo" = u."idTipoUsuario"
        INNER JOIN "programaEducativo" pe
        ON pe."idPrograma" = u."idProgramaEducativo"
        WHERE u."idUsuario" = $1`,
        [id]
    );

    return result.rows[0];
};

const updateUser = async (id, user) => {
  const result = await pool.query(
    `UPDATE usuario
     SET nombre=$1,
         "apellidoPaterno"=$2,
         "apellidoMaterno"=$3,
         email=$4,
         telefono=$5,
         "idRol"=$6,
         "idTipoUsuario"=$7,
         "idProgramaEducativo"=$8,
         "tempoActualizacion"=NOW()
     WHERE "idUsuario"=$9
     RETURNING *`,
    [
      user.nombre,
      user.apellidoPaterno,
      user.apellidoMaterno,
      user.email,
      user.telefono,
      user.idRol,
      user.idTipoUsuario,
      user.idProgramaEducativo,
      id
    ]
  );

  return result.rows[0];
};

const updateStatus = async (id, estatus) => {
  const result = await pool.query(
    `UPDATE usuario
     SET estatus=$1,
         "tempoActualizacion"=NOW()
     WHERE "idUsuario"=$2
     RETURNING *`,
    [estatus, id]
  );

  return result.rows[0];
};

const findByEmail = async (email) => {
  const result = await pool.query(
    `SELECT * FROM usuario
     WHERE email = $1`,
    [email]
  );

  return result.rows[0];
};

module.exports = {
  findByEmailOrUsername,
  findByEmail,
  createUser,
  getById,
  updateUser,
  updateStatus
};