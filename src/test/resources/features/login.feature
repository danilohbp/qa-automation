# language: pt
@ui
Funcionalidade: Login

  Cenário: Login com sucesso
    Dado que o usuário acessa a tela de login
    Quando informar usuário "standard_user" e senha "secret_sauce"
    Então deve visualizar a página de produtos

  Cenário: Login inválido
    Dado que o usuário acessa a tela de login
    Quando informar usuário "locked_out_user" e senha "secret_sauce"
    Então deve visualizar a mensagem de erro contendo "Sorry"
