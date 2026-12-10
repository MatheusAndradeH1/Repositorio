function validarLogin(event) {
    const nomeUsuario = document.getElementById('username').value;
    const senha = document.getElementById('password').value;

    if (nomeUsuario.trim() === '') {
        alert('Por favor, insira seu nome de usuário.');
        event.preventDefault();
        return false;
    }

    if (senha.trim() === '') {
        alert('Por favor, insira sua senha.');
        event.preventDefault(); 
        return false;
    }

    alert('Login efetuado com sucesso! Bem-vindo ao Campo Minado e bora jogar!');
    return true;
}

document.addEventListener('DOMContentLoaded', function() {
    const loginLink = document.querySelector('.login-button');
    loginLink.addEventListener('click', function(event) {
        if (!validarLogin(event)) {
            event.preventDefault();
        }
    });
});
