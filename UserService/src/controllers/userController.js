const userService = require('../services/userService');

const register = async (req, res) => {
  try {
    const response = await userService.register(req.body, req.user);
    res.status(201).json(response);
  } catch (error) {
    res.status(400).json({ message: error.message });
  }
};

const editUser = async (req, res) => {
  try {
    const response = await userService.editUser(
      req.params.id,
      req.body
    );

    res.json(response);
  } catch (error) {
    res.status(400).json({ message: error.message });
  }
};

const getProfile = async (req, res) => {
  try {
    const response = await userService.getProfile(req.params.id);

    res.json(response);
  } catch (error) {
    res.status(400).json({ message: error.message });
  }
};

const changeStatus = async (req, res) => {
  try {
    const response = await userService.changeStatus(
      req.params.id,
      req.body,
      req.user
    );

    res.json(response);
  } catch (error) {
    res.status(400).json({ message: error.message });
  }
};

const validateUser = async (req, res) => {
  try {

    const response =
      await userService.validateUser(
        req.params.id
      );

    res.json(response);

  } catch (error) {
    res.status(400).json({
      message: error.message
    });
  }
};

module.exports = {
  register,
  editUser,
  getProfile,
  changeStatus,
  validateUser
};