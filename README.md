# 🎬 MovieCatalog

Aplicativo Android desenvolvido em **Kotlin** com **Jetpack Compose**, **Room** e **Retrofit**, seguindo a arquitetura **MVVM**.  
Permite visualizar filmes populares da API TMDb, acessar detalhes e salvar filmes como favoritos para consulta offline.

---

## 📱 Funcionalidades

- Listagem de filmes populares (API TMDb)
- Tela de detalhes com informações do filme
- Sistema de favoritos com persistência local (Room)
- Navegação entre telas com Navigation Compose
- Arquitetura MVVM
- Interface moderna com Jetpack Compose

---

## 🏗️ Arquitetura

O projeto segue o padrão **MVVM**:

data/
├─ local/ → Banco de dados Room
├─ remote/ → Retrofit (API TMDb)
├─ repository/ → Lógica de acesso aos dados
domain/
└─ model/ → Modelos de dados
ui/
├─ screens/ → Telas Compose (Home, Details, Favorites)
└─ viewmodel/ → ViewModels que conectam UI e dados

yaml
Copiar código

---

## 💾 Banco de Dados Room

**Entidade principal:**
- `FavoriteMovie` → armazena filmes marcados como favoritos.

### Diagrama (exemplo)

┌────────────────────┐
│ FavoriteMovie │
├────────────────────┤
│ id : Int (PK) │
│ title : String │
│ posterPath : String │
│ voteAverage : Double│
│ releaseDate : String│
└────────────────────┘

yaml
Copiar código

---

## 🌐 API Utilizada

**TMDb (The Movie Database)**  
Base URL: `https://api.themoviedb.org/3/`

**Endpoints principais:**
| Método | Endpoint | Descrição |
|--------|-----------|------------|
| GET | `/movie/popular` | Retorna filmes populares |
| GET | `/movie/{id}` | Retorna detalhes de um filme específico |

**Parâmetros:**
- `api_key`: chave da API TMDb
- `language`: idioma da resposta (`pt-BR`)

---

## ⚙️ Configuração do Projeto

1. Crie um arquivo `local.properties` na raiz do projeto com sua chave TMDb:
   TMDB_API_KEY=sua_chave_aqui

yaml
Copiar código
2. Sincronize o Gradle (`File → Sync Project with Gradle Files`)
3. Execute o app em um emulador ou dispositivo físico

---

## 🧠 Equipe

| Nome | Função / Responsabilidade |
|------|----------------------------|
| Pedro Henrique | Desenvolvimento geral, integração API, persistência local |
| Gustavo Lascoscki | Interface, organização de código e suporte à arquitetura MVVM |

---

## 📄 Diagrama de Navegação

┌────────────┐ ┌─────────────┐ ┌───────────────┐
│ Home │──▶──▶│ Detalhes │──▶──▶│ Favoritos │
└────────────┘ └─────────────┘ └───────────────┘
▲ │
└─────────────────────────────────────────┘


---

## 🧩 Tecnologias Utilizadas

- Kotlin
- Jetpack Compose
- Room Database
- Retrofit + Gson
- ViewModel / LiveData
- Coil (imagens)
- Navigation Compose

---

## 🧪 Testes

- Testes manuais de CRUD no Room
- Verificação da API TMDb com logs no Logcat
- Simulação de navegação entre telas

---

## 📅 Informações da Entrega

- **Professor(a):** (Jason Antonio)
- **Disciplina:** Desenvolvimento de Aplicativos Móveis
- **Linguagem:** Kotlin
- **IDE:** Android Studio

---

> 💡 *Projeto desenvolvido como parte da disciplina de Desenvolvimento de Aplicativos Móveis, com foco em boas práticas, organização e uso de tecnologias modernas do ecossistema Android.*