<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $aluno = [
        'nome' => $_POST['nome'],
        'ra' => $_POST['ra'],
        'sexo' => $_POST['sexo'],
        'idade' => $_POST['idade'],
        'endereco' => $_POST['endereco'],
        'telefone' => $_POST['telefone'],
        'email' => $_POST['email'],
    ];

    // Lê os dados existentes
    $alunos = file_exists('alunos.txt') ? unserialize(file_get_contents('alunos.txt')) : [];
    
    // Adiciona o novo aluno e salva novamente
    $alunos[] = $aluno;
    file_put_contents('alunos.txt', serialize($alunos));
    
    echo "Aluno cadastrado com sucesso!";
    echo "<br><a href='cadastro.html'>Voltar ao cadastro</a>";
}
?>
