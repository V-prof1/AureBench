# AureBench

Editor 3D low-poly mobile-first, inspirado no fluxo de trabalho de editores de modelos por blocos.

## V7 — Animação avançada

Abra `index.html` em um navegador moderno. O editor é autocontido e não precisa de bibliotecas externas. O WebGL é usado quando disponível, com fallback Canvas 2D.

### Controles
- Um dedo no espaço livre: orbitar. Dois dedos: deslocar e aproximar/afastar.
- Toque no objeto para selecionar; toque duplo para enquadrar.
- Use as setas, anéis e quadrados para mover, rotacionar e escalar.
- **Forma**: cubo, plano, cunha, pirâmide, cilindro e esfera.
- **Modelo > Objetos**: seleção múltipla, grupos recolhíveis, espelhamento X/Y/Z e referências de imagem.
- **Modelo > Propriedades**: transformações e pivô local. O pivô é expresso como proporção do tamanho; 0 é o centro e -0,5 em Y é a base.
- **Janelas**: oculte ou restaure cada painel/barra, ative Tela limpa e ajuste a sensibilidade da órbita. Arraste a alça superior do painel no celular para redimensionar sua altura.
- **Pintura**: abas Pincel, UV e Texturas. Crie ou importe PNGs até 2048 px, pinte na prévia ou diretamente no modelo 3D, use lápis, borracha, balde, conta-gotas, tamanho, opacidade e simetria UV. Duas camadas por face (imagem-base e detalhes). A biblioteca aceita PNGs retangulares e permite reutilizá-los. Editor UV com região arrastável, redimensionamento, rotação, espelhamento e mapa em cruz para cubos. Dois dedos controlam a câmera no modo de pintura 3D. A barra de pintura pode ser ocultada em Janelas.
- **Rig**: crie ossos raiz e filhos (até 128), organize a hierarquia, defina posição/rotação local e comprimento, vincule peças ao osso, alterne entre repouso e pose. Toque nos ossos para selecionar; use a barra Rig para arrastar e mover/girar no eixo escolhido. Há um esqueleto humanoide e um personagem de exemplo com peças já vinculadas. Navegue pelos frames e salve poses no próprio painel. O menu Janelas permite ocultar a barra Rig.
- **Animar**: até 32 clipes independentes, 1–120 FPS, duração de até 720 frames por clipe, reprodução em loop/uma vez/vai e volta e velocidade de prévia ajustável. Timeline interativa, chaves completas ou por seleção, copiar/colar/mover/duplicar/excluir, espelhamento X relativo ao repouso (pares de nomes .E/.D ou _L/_R), Onion Skin em contornos, seis modos de interpolação incluindo Bezier editável, biblioteca de até 64 poses e mistura de poses. A barra de animação pode ser minimizada em Janelas.

### Formatos e limitações
- JSON: projeto editável, com grupos, pivôs, referências e texturas.
- GLB: malhas, texturas RGBA, hierarquia de nós articulados e múltiplos clipes nomeados de animação de ossos e peças, com FPS próprio. Curvas não lineares são aproximadas por amostragem; Step puro usa interpolação STEP. Modos de repetição e velocidade da prévia são configurações do editor, não propriedades do GLB. OBJ/MTL também inclui o mapa de opacidade, cuja interpretação depende do importador.
- OBJ + MTL + PNG (ZIP): geometria estática.
- BBMODEL: cubos comuns com texturas e grupos; formas não cúbicas e objetos espelhados devem ser exportados como GLB/OBJ.
- Grupos são organizacionais. O rig usa vinculação rígida de cada peça a um osso, sem pesos por vértice, skinning deformável ou IK. As animações dos ossos impedem alterações estruturais de repouso até a remoção das respectivas chaves. O OBJ exporta geometria estática em repouso; BBMODEL não exporta projetos com ossos nesta versão.  Espelhamento cria cópias independentes. Escala não uniforme em grupos rotacionados não representa cisalhamento.
- Referências são imagens 2D de fundo, não planos posicionados no espaço 3D.
- Formas curvas são low-poly e usam seis slots de textura. UV é por região de cada slot, não por vértice. A exportação incorpora as regiões e camadas em um atlas de até 4096 px, podendo reduzir a resolução das faces em projetos grandes. A simetria de pintura atua na textura da face, não na malha inteira.
- Poses editadas são prévias até salvar um keyframe. A biblioteca e os clipes são armazenados no JSON do projeto. A simetria é relativa à pose de repouso e funciona melhor com rigs simétricos e nomes pareados. O Onion Skin é uma sobreposição de contornos quando a reprodução está pausada. O armazenamento local é limitado pelo navegador, especialmente para texturas 2048 px. Transparência parcial pode ter limitações de ordenação em superfícies sobrepostas. Exporte JSON regularmente para preservar projetos com muitas texturas.

### Executar
Baixe e abra `index.html`. Para hospedar, configure GitHub Pages na branch `main`, pasta raiz.
