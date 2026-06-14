const pool = require('../config/db');

const findByUsername = async (username) => {
  const result = await pool.query(
    `SELECT 
      u."idUsuario",
      u.username,
      u.password,
      u.nombre,
      u."apellidoPaterno",
      u."apellidoMaterno",
      u."idRol",
      u."idTipoUsuario",
      u.estatus
     FROM usuario u
     WHERE u.username = $1`,
    [username]
  );

  return result.rows[0];
};

module.exports = { findByUsername };