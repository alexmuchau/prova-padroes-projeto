# Exercício 2
## Factory

O padrão Factory centraliza a criação de diferentes tipos de pagamento em uma única classe. A `PlataformaPagamentos` decide qual tipo de pagamento criar baseado no parâmetro recebido, mantendo o código cliente simples e sem precisar conhecer os detalhes de cada implementação.

## Descritivo
Uma plataforma de pagamentos deve permitir a integração com diferentes meios, como cartão de crédito, boleto bancário e PIX.

A escolha do meio de pagamento deve ser configurável e o sistema precisa instanciar dinamicamente o processador correspondente sem que o código principal da aplicação precise conhecer detalhes da criação de cada objeto.

Implemente uma solução que atenda a esse requisito.