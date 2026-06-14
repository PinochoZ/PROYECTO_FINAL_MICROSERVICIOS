const express = require('express');
const router = express.Router();

const authController = require('../controllers/authController');
const verifyToken = require('../middlewares/authMiddleware');

router.post('/login', authController.login);

router.get('/perfil', verifyToken, (req, res) => {
  res.json({
    idUsuario: req.user.id,
    username: req.user.username
  });
});

router.get('/validate', verifyToken, (req, res) => {
  res.json({
    valid: true,
    user: req.user
  });
});

module.exports = router;