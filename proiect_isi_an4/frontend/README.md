# Frontend Angular - Proiect ISI

## Instalare și Setup

### 1. Instalează Angular CLI (dacă nu este deja instalat)
```bash
npm install -g @angular/cli
```

### 2. Instalează dependențele proiectului
```bash
cd frontend
npm install
```

### 3. Instalează Tailwind CSS
```bash
npm install -D tailwindcss postcss autoprefixer
npx tailwindcss init
```

## Comenzi de Development

### Pornește serverul de development
```bash
npm start
# sau
ng serve --proxy-config proxy.conf.json
```
Serverul va rula pe `http://localhost:4200` cu proxy pentru API-ul Spring Boot.

### Build pentru producție
```bash
npm run build
# sau
ng build --configuration production
```
Aceasta va compila Angular și va copia fișierele în `../src/main/resources/static`.

## Structura Proiectului

```
frontend/
├── src/
│   ├── app/
│   │   ├── components/
│   │   │   ├── login/          # Componenta de autentificare
│   │   │   └── home/           # Componenta principală
│   │   ├── services/
│   │   │   └── auth.service.ts # Service pentru API
│   │   ├── app.module.ts
│   │   └── app-routing.module.ts
│   ├── index.html
│   ├── main.ts
│   └── styles.css
├── angular.json
├── package.json
└── proxy.conf.json
```

## Note Importante

- **Proxy Config**: `proxy.conf.json` configurează proxy-ul pentru a face request-uri către API-ul Spring Boot (`http://localhost:8080/api`)
- **Output Path**: Build-ul Angular va genera fișierele în `../src/main/resources/static` pentru ca Spring Boot să le servească
- **Development**: Folosește `ng serve` pentru development cu hot reload
- **Production**: Folosește `ng build` pentru a genera fișierele statice

## Troubleshooting

### Eroare: "ng: command not found"
- Instalează Angular CLI: `npm install -g @angular/cli`

### Eroare: "Cannot find module"
- Rulează: `npm install` în folderul `frontend`

### Port 4200 deja folosit
- Folosește alt port: `ng serve --port 4201`

