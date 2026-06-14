const express = require('express');
const router = express.Router();

const userController = require('../controllers/userController');
const verifyToken = require('../middlewares/authMiddleware');

router.post('/', verifyToken, userController.register);
router.post('/edit/:id', verifyToken, userController.editUser);
router.get('/validate/:id', verifyToken, userController.validateUser);
router.get('/:id', verifyToken, userController.getProfile);
router.post('/status/:id', verifyToken, userController.changeStatus);


module.exports = router;