# AureBench

Editor 3D low-poly mobile-first, inspirado no fluxo de trabalho de editores de modelos por blocos.

## V11.3 — Correções de câmera, grade e interface Android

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

- **Cena**: materiais por objeto com tonalidade, metallic, roughness, emissão, transparência Blend/Mask/Opaque, recorte alfa, dupla face e material sem iluminação. Presets de metal, vidro e neon. Aplique o material à seleção múltipla.
- **Iluminação**: intensidade e direção da luz principal, preenchimento colorido, luz ambiente e fundos sólido/gradiente. Presets Estúdio, Pôr do sol e Neon.
- **Render**: PNG limpo da câmera e pose atuais, sem interface/seleção/ossos/referência. Fundo transparente ou da cena, grade opcional, formatos 1:1, 16:9, 9:16 ou viewport e escala até 3× (limites de 4096 px por lado e 8 MP). Barra Cena minimizável em Janelas.
- **Importação V8**: GLB/glTF 2.0, OBJ com MTL e imagens locais, BBMODEL compatível com cubos. Importação estática, substituindo ou adicionando à cena. Selecione os arquivos auxiliares junto do modelo; limites de 80 MB, 10 mil triângulos por importação, 24 mil no projeto e 300 objetos.

- **Projetos**: biblioteca local IndexedDB com criação, abertura, duplicação, busca, exclusão e exportação AURE. Salvamento automático após alterações; projeto ativo recuperado ao reabrir. A biblioteca é por dispositivo/origem e não sincroniza na nuvem.
- **Extensões**: presets de materiais e iluminação (.aurepreset), compartilháveis e importáveis; não executam JavaScript de terceiros.
- **PWA**: manifesto e service worker para instalação em navegador compatível, em hospedagem HTTPS. A primeira abertura precisa de internet; depois o editor pode abrir offline enquanto o cache estiver disponível.

- **Workspace V11**: painel principal acoplável/flutuante, mova pela alça ⠿ e redimensione no canto inferior direito. Barras de ferramentas, vistas, zoom, pintura, rig, animação e cena têm alças independentes. Toque duplo na alça restaura a posição. Menu Janelas permite minimizar, ocultar, restaurar o layout e escolher qualidade de viewport 1×, 1,5× ou 2×. A posição fica salva localmente. Diálogos podem ser arrastados pelo título.
- **Malha V11**: converta primitivas em malhas trianguladas com atlas de textura. Selecione vértices, arestas ou faces no viewport e desloque numericamente em coordenadas locais; vértices coincidentes se movem juntos. Exclua faces triangulares. Bloqueio de transformações por objeto. Busca por nome no outliner.
- **Desempenho**: índice espacial de seleção, contorno simplificado em malhas grandes, resolução ajustável e atualização de prévias por frame efetivo.

- **Precisão V11.2**: seletor compacto de passo na barra inferior (1, 1/4, 1/16 e 1/64). Os níveis preciso e micro reduzem também a sensibilidade do arrasto. Botão ± abre os ajustes incrementais opcionais; a barra permanece fechada por padrão. A grade mostra subdivisões menores conforme o zoom aumenta.
- **Faces V11.2**: ative Faces e arraste diretamente qualquer superfície visível do cubo ou sua alça. O lado oposto permanece fixo. Arraste fora do cubo para orbitar, use dois dedos para navegar e gire a câmera para acessar faces ocultas. Em vista frontal, arraste para cima para expandir e para baixo para retrair. A ferramenta trabalha com cubos em repouso; para outras formas, utilize a edição de componentes.

- **V11.3**: ao excluir todos os objetos, a câmera volta à perspectiva padrão. A primeira forma criada é enquadrada automaticamente. A grade é desenhada atrás dos objetos opacos; a geometria é recortada corretamente no plano próximo da câmera. Lista de objetos acima dos ajustes avançados, seções de simetria e referências recolhidas, vistas adicionais traseira/esquerda/base. Android usa um contêiner nativo que reserva as margens das barras do sistema.

### Formatos e limitações
- AURE / JSON: projeto editável, com grupos, pivôs, referências, texturas, clipes e materiais. AURE usa JSON internamente.
- GLB / glTF (autocontido): materiais PBR escalares e KHR_materials_unlit, malhas, texturas RGBA, hierarquia de nós articulados e múltiplos clipes nomeados de animação de ossos e peças, com FPS próprio. Curvas não lineares são aproximadas por amostragem; Step puro usa interpolação STEP. Modos de repetição e velocidade da prévia são configurações do editor, não propriedades do GLB. OBJ/MTL também inclui o mapa de opacidade, cuja interpretação depende do importador.
- OBJ + MTL + PNG (ZIP): geometria estática e parâmetros MTL aproximados.
- Minecraft Bedrock: ZIP de geometria estática de cubos e PNG, sem rig nem formas não cúbicas.
- A importação glTF preserva fatores escalares do material, mas não importa normal map, mapas de metallic/roughness, oclusão, mapas emissivos, skinning ou animações. Malhas importadas e convertidas permitem edição básica de vértices, arestas e faces triangulares. Não há extrusão, corte, subdivisão ou edição topológica avançada. UVs repetidos fora de 0–1 são limitados às bordas.
- O shader WebGL usa iluminação plana aproximada, sem reflexos físicos, refração, sombras projetadas, HDRI ou bloom. Canvas 2D utiliza texturas de prévia reduzidas a até 512 px por lado. Iluminação e fundo são configurações de visualização, não luzes exportadas no GLB. BBMODEL/Bedrock não preservam os materiais PBR.
- BBMODEL: cubos comuns com texturas e grupos; formas não cúbicas e objetos espelhados devem ser exportados como GLB/OBJ.
- Grupos são organizacionais. O rig usa vinculação rígida de cada peça a um osso, sem pesos por vértice, skinning deformável ou IK. As animações dos ossos impedem alterações estruturais de repouso até a remoção das respectivas chaves. O OBJ exporta geometria estática em repouso; BBMODEL não exporta projetos com ossos nesta versão.  Espelhamento cria cópias independentes. Escala não uniforme em grupos rotacionados não representa cisalhamento.
- Referências são imagens 2D de fundo, não planos posicionados no espaço 3D.
- Formas curvas são low-poly e usam seis slots de textura. UV é por região de cada slot, não por vértice. A exportação incorpora as regiões e camadas em um atlas de até 4096 px, podendo reduzir a resolução das faces em projetos grandes. A simetria de pintura atua na textura da face, não na malha inteira.
- Poses editadas são prévias até salvar um keyframe. A biblioteca e os clipes são armazenados no JSON do projeto. A simetria é relativa à pose de repouso e funciona melhor com rigs simétricos e nomes pareados. O Onion Skin é uma sobreposição de contornos quando a reprodução está pausada. O armazenamento local é limitado pelo navegador, especialmente para texturas 2048 px. Transparência parcial pode ter limitações de ordenação em superfícies sobrepostas. Exporte JSON regularmente para preservar projetos com muitas texturas.

### Executar
Abra `index.html` para usar o editor. Para instalação PWA, configure GitHub Pages na branch `main`, pasta raiz, acesse a página HTTPS e use Projetos > Instalar app (ou o menu do navegador).

### Android APK
O diretório `android/` contém um app WebView offline com os arquivos do editor empacotados. O seletor de arquivos Android permite abrir recursos e salvar exportações pelo seletor de documentos. O app não necessita de permissão de internet.

Na aba Actions, abra o workflow **Android APK**, execute Run workflow se necessário e, após sucesso, baixe o artifact `AureBench-V11.3-APK` e extraia `app-debug.apk`. É um APK de teste, assinado com chave debug, não uma versão publicada na Play Store. Build local: JDK 17, Gradle 8.9, SDK Android 35, `gradle -p android :app:assembleDebug`.

Não apague dados do app/navegador sem exportar projetos. A instalação PWA, o armazenamento e a compilação Android dependem do ambiente e devem ser testados no dispositivo.

O workflow Android APK verifica a sintaxe JavaScript e executa um teste de regressão em Chrome com viewport mobile antes de publicar o APK. Download (somente quando a release estiver disponível): https://github.com/V-prof1/AureBench/releases/download/v11.3/AureBench-V11.3.apk
