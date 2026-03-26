# language: pt
Funcionalidade: API de usuários

  Cenário: Criar usuário com sucesso
    Dado que possuo um payload válido de usuário
    Quando enviar a requisição para criar usuário
    Então o status code deve ser 201
    E o campo "name" deve ser "Danilo"
