#Author: joaoelizei.quality@gmail.com

Feature: Fluxo de Login
  Como usuário do site de compras sauce demo
  Quero informar os dados de acesso
  Para acessar a área de compras logada

  Scenario: Login válido
    Given que esteja na tela de login
    When preencher os dados de login
    And clicar em login
    Then usuario deve acessar home page
    


