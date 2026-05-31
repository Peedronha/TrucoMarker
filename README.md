# Truco Marker 🃏

Um marcador de pontos para Truco moderno, intuitivo e funcional, desenvolvido como projeto para a disciplina de Android Básico.

## 🚀 Funcionalidades

- **Controle de Pontuação**: Incrementos rápidos (+1, +3, +6, +9, +12) e decremento (-1).
- **Limite de Partida**: Trava automática em 12 pontos com alerta de vitória.
- **Persistência de Dados**: Nomes das equipes e histórico de vitórias são salvos permanentemente (SharedPreferences).
- **Tratamento de Ciclo de Vida**: O placar da rodada atual não é perdido ao rotacionar a tela (onSaveInstanceState).
- **Personalização**: Troca de nomes dos jogadores/equipes em tempo real.
- **Histórico**: Tela dedicada para visualizar o total de vitórias de cada lado.

## 🎨 Design

O aplicativo utiliza uma interface **Split Color Premium Dark** baseada no **Material Design 3**:
- Cores de alto contraste para facilitar a leitura em diferentes ambientes.
- Tipografia otimizada para visualização rápida da pontuação.
- Componentes modernos como Material Cards e TextInputLayouts com validação.

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Kotlin
- **Interface**: XML (View-based) com Material Design 3
- **Arquitetura**: Android Básico (Activities, ViewBinding)
- **Persistência**: SharedPreferences e Bundles (Instance State)
- **Componentes**: ConstraintLayout, GridLayout, MaterialButtons, ActivityResultLauncher.

## 📦 Estrutura do Projeto

```
com.example.trucomarker/
├── historico/      # Lógica e Layout da tela de vitórias
├── nomes/          # Lógica e Layout da tela de personalização
└── MainActivity    # Tela principal com lógica de pontuação e persistência
```

## 📝 Desenvolvimento por Sprints

O projeto foi construído seguindo um roteiro de aprendizado incremental:
1. **Sprint 1**: Estrutura XML básica e configuração de ambiente.
2. **Sprint 2**: Lógica central de pontuação e eventos de clique.
3. **Sprint 3**: Refatoração para ViewBinding, Ciclo de Vida e SharedPreferences.
4. **Sprint 4**: Polimento visual, Tematização Dark e UX.

---
Desenvolvido para fins acadêmicos.
