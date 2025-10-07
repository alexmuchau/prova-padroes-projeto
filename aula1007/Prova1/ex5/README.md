# Exercício 5
## Prototype

O padrão Prototype permite criar cópias de modelos existentes de forma rápida e eficiente. Em vez de recriar toda a estrutura do documento, o método `clone()` cria uma nova instância baseada no modelo original, que pode então ser personalizada conforme necessário.

## Descritivo
Uma empresa de design oferece modelos de documentos (currículos, propostas comerciais, relatórios).

Cada modelo pode ser personalizado para um cliente específico (mudança de cores, fontes e logotipo).

O sistema deve permitir que, a partir de um modelo existente, seja possível gerar rapidamente uma nova cópia personalizável, sem precisar recriar toda a estrutura do documento do zero.

Implemente uma solução que atenda a esse requisito.