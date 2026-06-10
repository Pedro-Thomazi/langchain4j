# Aprendendo Langchain4j

## Projeto de locação de veículos
### Sobre o Projeto
O usuário terá uma IA para responder suas dúvidas sobre como locar um determinado tipo de veículo em nossa loja e quanto ele gastará, 
tendo que informar o tipo de veículo e a quantidade de dias, ex: Caso eu queira locar um premium por 15 dias, quanto seria cobrado?

### Como usar
   - git clone {repositório}
   - Criar na aplicação a pasta src/main/resources/application.properties
   - Adicionar no application.properties
       spring.application.name=langcahi4j
       gemini.api-key=${sua chave API do gemini}
       gemini.model=gemini-2.5-flash
   - Abrir o Postman e ir na URL { POST } http://localhost:8080/api/assistant
   - A IA responderá perguntas relacionadas a locação de veículos, ex: Quais opções tem de carro para 5 pessoas?
