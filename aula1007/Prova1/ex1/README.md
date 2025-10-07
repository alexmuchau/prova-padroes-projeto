# Exercício 1
## Strategy

O padrão Strategy permite que cada tipo de transporte tenha sua própria forma de calcular o custo. Cada modalidade (terrestre, aéreo, marítimo) implementa o método `get_cost()` de forma diferente, mantendo o código organizado e facilitando a adição de novos tipos de transporte.

## Descritivo
Uma empresa de logística precisa desenvolver um sistema de cálculo de tarifas para diferentes tipos de transporte: terrestre, aéreo e marítimo.

Cada modalidade tem regras próprias para determinar o valor da entrega (por exemplo, transporte terrestre leva em conta distância em quilômetros, enquanto aéreo utiliza peso da carga).

Implemente uma solução que permita tratar todos os tipos de transporte de forma genérica, mas que ao mesmo tempo respeite as regras específicas de cada modalidade.