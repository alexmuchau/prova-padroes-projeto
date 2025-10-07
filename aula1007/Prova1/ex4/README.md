# Exercício 4
## Decorator

O padrão Decorator permite adicionar funcionalidades ao relatório básico de forma flexível e opcional. Cada decorator (Estatísticas, Gráficos, Exportação) pode ser aplicado independentemente, criando diferentes combinações sem modificar o código original do relatório.

## Descritivo
Um sistema de pedidos online precisa gerar relatórios de vendas em diferentes formatos.

Inicialmente, o relatório contém apenas informações básicas (lista de pedidos).

Posteriormente, o gestor pode decidir adicionar funcionalidades adicionais, como estatísticas de faturamento, gráficos ou exportação em PDF.

Esses recursos devem ser opcionais e adicionados de forma flexível, sem alterar o código existente do relatório básico.

Implemente uma solução que permita essa extensão progressiva de funcionalidades.