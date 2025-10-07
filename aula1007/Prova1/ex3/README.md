# Exercício 3
## Observer

O padrão Observer permite que os leitores se inscrevam em tópicos de interesse e sejam automaticamente notificados quando há novas notícias. Cada tópico mantém uma lista de observadores e os notifica quando algo novo acontece, eliminando a necessidade de controle manual das notificações.

## Descritivo
Um site de notícias deseja implementar um recurso onde os leitores podem se inscrever em determinados tópicos (política, esportes, tecnologia).

Sempre que uma nova notícia for publicada em um tópico, todos os leitores interessados devem receber uma notificação automática.

Implemente uma solução que suporte múltiplos tópicos e múltiplos leitores, sem exigir que o site mantenha manualmente o controle de quem deve ser notificado.