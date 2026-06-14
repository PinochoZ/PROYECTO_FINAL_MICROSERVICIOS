const bcrypt = require('bcrypt');
const jwt = require('jsonwebtoken');
const userRepo = require('../repositories/userRepository');

const login = async (username, password) => {

  if (!username || !password) {
    throw new Error('Usuario y contraseña son obligatorios');
  }

  if (username.length > 50 || password.length > 100) {
    throw new Error('Tamaño de datos inválido');
  }

  const user = await userRepo.findByUsername(username);

  if (!user) {
    throw new Error('Usuario no encontrado');
  }

  console.log(user.estatus);
  if (user.estatus !== '1') {
    throw new Error('Usuario inactivo');
  }

  const validPassword = await bcrypt.compare(password, user.password);

  if (!validPassword) {
    throw new Error('Contraseña incorrecta');
  }

  const token = jwt.sign({
    idUsuario: user.idUsuario,
    username: user.username,
    idRol: user.idRol}, process.env.JWT_SECRET, {expiresIn: '1h'}
  );

  const nombreCompleto = `${user.nombre} ${user.apellidoPaterno} ${user.apellidoMaterno || ''}`;

  return {
    idUsuario: user.idUsuario,
    idRol: user.idRol,
    rol: "Usuario",
    usuario: user.username,
    nombreCompleto,
    idTipoUsuario: user.idTipoUsuario,
    tipoUsuario: "General",
    token
  };
};

module.exports = { login };