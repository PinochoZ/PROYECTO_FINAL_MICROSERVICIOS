const bcrypt = require('bcrypt');
const userRepo = require('../repositories/userRepository');

const generarClave = () => {
  const num = Math.floor(Math.random() * 999);
  return `USR-${num.toString().padStart(3, '0')}`;
};

const register = async (data, userAuth) => {

  if (userAuth.idRol !== 1) {
    throw new Error('Acceso denegado: solo administradores pueden registrar usuarios');
  }

  const {
    nombre,
    apellidoPaterno,
    apellidoMaterno,
    email,
    telefono,
    username,
    password,
    idRol,
    idTipoUsuario,
    idProgramaEducativo
  } = data;

  if (!nombre || !apellidoPaterno || !email || !username || !password) {
    throw new Error('Datos obligatorios faltantes');
  }

  const existing = await userRepo.findByEmailOrUsername(email, username);

  if (existing.length > 0) {
    throw new Error('Usuario o correo ya existe');
  }

  const hashedPassword = await bcrypt.hash(password, 10);

  const claveUsuario = generarClave();

  await userRepo.createUser({
    nombre,
    apellidoPaterno,
    apellidoMaterno,
    claveUsuario,
    email,
    telefono,
    username,
    password: hashedPassword,
    estatus: '1',
    idRol,
    idTipoUsuario,
    idProgramaEducativo
  });

  return {
    message: 'Usuario registrado correctamente'
  };
};

const getProfile = async (id) => {

  if (!id) {
    throw new Error('idUsuario es obligatorio');
  }

  const user = await userRepo.getById(id);

  if (!user) {
    throw new Error('Usuario no encontrado');
  }

  return user;
};

const editUser = async (id, data) => {

  if (!id) {
    throw new Error('idUsuario es obligatorio');
  }

  if (
    !data.nombre ||
    !data.apellidoPaterno ||
    !data.email ||
    !data.telefono ||
    !data.idRol ||
    !data.idTipoUsuario ||
    !data.idProgramaEducativo
  ) {
    throw new Error('Datos obligatorios faltantes');
  }

  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

  if (!emailRegex.test(data.email)) {
    throw new Error('Formato de correo inválido');
  }

  if (data.nombre.length > 50) {
    throw new Error('Nombre demasiado largo');
  }

  if (data.apellidoPaterno.length > 50) {
    throw new Error('Apellido paterno demasiado largo');
  }

  if (data.email.length > 100) {
    throw new Error('Correo demasiado largo');
  }

  if (data.telefono.length > 15) {
    throw new Error('Teléfono inválido');
  }

  const existingUser = await userRepo.findByEmail(data.email);

  if (existingUser && existingUser.idUsuario != id) {
    throw new Error('El correo ya está registrado');
  }

  const user = await userRepo.updateUser(id, data);

  if (!user) {
    throw new Error('Usuario no encontrado');
  }
  if (
    data.username !== undefined ||
    data.password !== undefined ||
    data.claveUsuario !== undefined
  ) {
    throw new Error(
      'No se permite modificar username, password o claveUsuario'
    );
  }
  return {
    message: 'Usuario actualizado correctamente'
  };
};

const changeStatus = async (id, data, userAuth) => {

  // idUsuario obligatorio
  if (!id) {
    throw new Error('idUsuario es obligatorio');
  }

  // idRol obligatorio (viene del token)
  if (!userAuth.idRol) {
    throw new Error('idRol es obligatorio');
  }

  // Solo administrador
  if (userAuth.idRol !== 1) {
    throw new Error('Solo un administrador puede cambiar estatus');
  }

  // Estatus obligatorio
  if (data.estatus === undefined) {
    throw new Error('Estatus obligatorio');
  }

  // Solo permitir 0 o 1
  if (data.estatus !== '0' && data.estatus !== '1') {
    throw new Error('Estatus inválido');
  }

  const user = await userRepo.updateStatus(id, data.estatus);

  if (!user) {
    throw new Error('Usuario no encontrado');
  }

  return {
    message: 'Estatus actualizado correctamente'
  };
};

const validateUser = async (idUsuario) => {

  if (!idUsuario) {
    throw new Error('idUsuario es obligatorio');
  }

  const user = await userRepo.getById(idUsuario);

  if (!user) {
    return {
      valido: false,
      mensaje: 'Usuario no encontrado'
    };
  }

  if (user.estatus !== '1' && user.estatus !== 1 && user.estatus !== true) {
    return {
      valido: false,
      mensaje: 'Usuario inactivo'
    };
  }

  return {
    valido: true,
    mensaje: 'Usuario activo',
    idUsuario: user.idUsuario
  };
};

module.exports = {
  register,
  getProfile,
  editUser,
  changeStatus,
  validateUser
};