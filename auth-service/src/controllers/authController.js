const authService = require('../services/authService');

const login = async (req, res) => {
  try {
    const { username, password } = req.body;

    const response = await authService.login(username, password);

    res.json(response);
  } catch (error) {
    res.status(401).json({ message: error.message });
  }
};

module.exports = { login };