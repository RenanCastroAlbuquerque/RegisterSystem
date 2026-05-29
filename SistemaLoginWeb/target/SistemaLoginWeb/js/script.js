const mostrarSenha = document.getElementById("mostrarSenha");

const senha = document.querySelector(".senha");
const confirmarSenha = document.querySelector(".confirmar-senha");

mostrarSenha.addEventListener("change", () => {

    if(mostrarSenha.checked){
        senha.type = "text";
        confirmarSenha.type = "text";
    } else{
        senha.type = "password";
        confirmarSenha.type = "password";
    }

});