// Função para simular login e armazenar o nome do usuário no localStorage 
function login() { 
const username = document.getElementById('username').value; 
const password = document.getElementById('password').value; 
// Verifica se os campos estão preenchidos 
if (username === "" || password === "") { 
alert("Por favor, preencha todos os campos!"); 
return; 
} 
// Aqui você pode adicionar a lógica de autenticação com o backend 
// Exemplo de validação fictícia de login: 
if (username === "usuario" && password === "senha123") { 
// Simulando o login armazenando o nome do usuário no localStorage 
localStorage.setItem('username', username); 
// Redirecionando para a página principal (index.html) 
window.location.href = 'index.html'; 
} else { 
alert("Usuário ou senha incorretos!"); 
} 

} 
// Função para verificar se o usuário já está logado 
function checkLogin() { 
const username = localStorage.getItem('username'); 
if (username) { 
document.getElementById('login-info').innerHTML = `Olá, ${username}`; 
} 
} 
// Função para fazer o logout 
function logout() { 
localStorage.removeItem('username'); 
window.location.href = 'login.html'; // Redireciona de volta para a tela de login 
} 
// Chama a função checkLogin quando a página index.html for carregada 
if (window.location.pathname === '/index.html') { 
checkLogin(); 
}