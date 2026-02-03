# Mod RF to MJ Converter - Minecraft 1.12.2

Este mod converte energia RF (Redstone Flux) do Big Reactors em MJ (Minecraft Joules) do BuildCraft.

## Características

- **Taxa de Conversão**: 10 RF = 1 MJ
- **Capacidade**: 100.000 RF de armazenamento interno
- **Entrada Máxima**: 10.000 RF/tick
- **Conversão Automática**: O bloco detecta automaticamente máquinas BuildCraft adjacentes e envia energia MJ

## Como Usar

1. Coloque o bloco "Conversor de Energia RF para MJ" entre sua fonte de energia RF (como um Big Reactor) e suas máquinas BuildCraft
2. Conecte cabos de energia RF na entrada do conversor
3. Conecte pipes ou máquinas BuildCraft na saída
4. Clique com o botão direito no conversor para ver o status de energia

## Compilação

Para compilar o mod:

```bash
gradlew build
```

O arquivo JAR compilado estará em `build/libs/`

## Instalação

1. Instale Minecraft Forge 1.12.2
2. Baixe e instale Big Reactors ou Extreme Reactors
3. Baixe e instale BuildCraft 7.99.24+
4. Coloque o arquivo JAR deste mod na pasta `mods`
5. Inicie o Minecraft

## Requisitos

- Minecraft 1.12.2
- Forge 14.23.5.2855 ou superior
- BuildCraft 7.99.24 ou superior
- Um mod que forneça RF (Big Reactors, Extreme Reactors, etc.)

## Receita de Craft

O bloco conversor pode ser craftado com:
```
[Redstone] [Iron Ingot] [Redstone]
[Iron Ingot] [Diamond] [Iron Ingot]
[Redstone] [Iron Ingot] [Redstone]
```

## Notas Técnicas

- O conversor aceita energia RF de qualquer lado
- A conversão acontece automaticamente a cada tick
- O conversor pode enviar até 100 MJ/tick (1000 RF/tick) para máquinas adjacentes
- Compatível com todas as APIs de energia do BuildCraft e Redstone Flux

## Licença

Este código é fornecido como está, para fins educacionais.
