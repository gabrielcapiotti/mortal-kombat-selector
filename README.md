# Mortal Kombat Character Selector

Sistema completo de seleção de personagens inspirado em Mortal Kombat, com backend Java Spring Boot e frontend moderno.

## 🎮 Funcionalidades

- **Backend REST API** em Java Spring Boot
- **8 Personagens clássicos** do Mortal Kombat pré-carregados
- **Interface visual premium** com tema dark, vermelho e dourado
- **Animações e efeitos** de hover e seleção
- **Stats visuais** com barras animadas
- **Design responsivo** para desktop e mobile

## 🚀 Como Executar

### Pré-requisitos

- **Java 17+** instalado
- **Maven** instalado (ou usar o wrapper incluído)
- Navegador web moderno

### Backend

1. Navegue até a pasta backend:
```bash
cd backend
```

2. Execute o servidor Spring Boot:

**Com Maven instalado:**
```bash
mvn spring-boot:run
```

**Ou com Maven Wrapper (Windows):**
```bash
.\mvnw.cmd spring-boot:run
```

**Ou com Maven Wrapper (Linux/Mac):**
```bash
./mvnw spring-boot:run
```

3. O servidor estará rodando em `http://localhost:8080`

### Frontend

1. Abra o arquivo `frontend/index.html` diretamente no navegador

   **OU**

2. Use um servidor local (recomendado):
```bash
cd frontend
python -m http.server 3000
```

3. Acesse `http://localhost:3000`

## 📡 API Endpoints

- `GET /api/characters` - Lista todos os personagens
- `GET /api/characters/{id}` - Busca personagem por ID
- `GET /api/characters/name/{name}` - Busca por nome
- `GET /api/characters/faction/{faction}` - Busca por facção
- `POST /api/characters` - Cria novo personagem
- `PUT /api/characters/{id}` - Atualiza personagem
- `DELETE /api/characters/{id}` - Remove personagem

## 🎭 Personagens Incluídos

1. **Scorpion** - "Get Over Here!"
2. **Sub-Zero** - "The Grandmaster"
3. **Liu Kang** - "The Chosen One"
4. **Raiden** - "God of Thunder"
5. **Kitana** - "Princess of Edenia"
6. **Sonya Blade** - "Special Forces Commander"
7. **Johnny Cage** - "Hollywood Action Star"
8. **Kung Lao** - "Descendant of the Great Kung Lao"

## 🛠️ Tecnologias

**Backend:**
- Java 17
- Spring Boot 3.2.2
- Spring Data JPA
- H2 Database (em memória)
- Lombok

**Frontend:**
- HTML5
- CSS3 (com animações e gradientes)
- JavaScript vanilla
- Google Fonts (Cinzel, Rajdhani)

## 🎨 Design

O design foi inspirado na estética clássica do Mortal Kombat:
- Paleta de cores: preto, vermelho sangue, dourado
- Fontes góticas e marciais
- Efeitos de brilho e sombras
- Animações suaves de hover
- Barras de stats com gradientes

## 🔍 Console H2

Para acessar o console do banco de dados H2 (debug):
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:mortalkombat`
- Username: `sa`
- Password: (deixar em branco)

## 📝 Estrutura do Projeto

```
Mortal Kombat/
├── backend/
│   ├── src/main/java/com/mortalkombat/
│   │   ├── MortalKombatApplication.java
│   │   ├── model/Character.java
│   │   ├── repository/CharacterRepository.java
│   │   ├── service/CharacterService.java
│   │   ├── controller/CharacterController.java
│   │   └── config/DataInitializer.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
└── frontend/
    ├── index.html
    ├── styles.css
    └── app.js
```

## 🎯 Próximos Passos (Expansões Futuras)

- Sistema de combate entre personagens
- Modo multiplayer
- Mais personagens
- Efeitos sonoros
- Animações de fatality
- Sistema de ranking
