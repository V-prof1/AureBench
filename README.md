# AureBench

Editor 3D low-poly mobile-first, inspirado no fluxo de trabalho de editores de modelos por blocos.

## V4

Abra `index.html` em um navegador moderno. O editor é autocontido e não precisa de bibliotecas externas. O WebGL é usado quando disponível, com fallback Canvas 2D.

### Controles
- Um dedo no espaço livre: orbitar. Dois dedos: deslocar e aproximar/afastar.
- Toque no objeto para selecionar; toque duplo para enquadrar.
- Use as setas, anéis e quadrados para mover, rotacionar e escalar.
- **Forma**: cubo, plano, cunha, pirâmide, cilindro e esfera.
- **Modelo > Objetos**: seleção múltipla, grupos recolhíveis, espelhamento X/Y/Z e referências de imagem.
- **Modelo > Propriedades**: transformações e pivô local. O pivô é expresso como proporção do tamanho; 0 é o centro e -0,5 em Y é a base.
- **Janelas**: oculte ou restaure cada painel/barra, ative Tela limpa e ajuste a sensibilidade da órbita. Arraste a alça superior do painel no celular para redimensionar sua altura.
- **Pintura**: pixel art por face, importação de PNG de até 256 × 256 e atlas.
- **Animar**: keyframes de posição, rotação e escala a 24 FPS.

### Formatos e limitações
- JSON: projeto editável, com grupos, pivôs, referências e texturas.
- GLB: malhas, texturas e animações de transformação.
- OBJ + MTL + PNG (ZIP): geometria estática.
- BBMODEL: cubos comuns com texturas e grupos; formas não cúbicas e objetos espelhados devem ser exportados como GLB/OBJ.
- Grupos são organizacionais, não esqueletos. Espelhamento cria cópias independentes. Escala não uniforme em grupos rotacionados não representa cisalhamento.
- Referências são imagens 2D de fundo, não planos posicionados no espaço 3D.
- Formas curvas são low-poly e usam os seis slots de textura; edição individual de vértices/UV avançado ainda não está disponível.
- O armazenamento local é limitado pelo navegador. Exporte JSON regularmente para preservar projetos com muitas texturas.

### Executar
Baixe e abra `index.html`. Para hospedar, configure GitHub Pages na branch `main`, pasta raiz.
