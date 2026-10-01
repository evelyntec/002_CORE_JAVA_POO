# 🏦 Java POO · Cuentas bancarias

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)

Simulación de un sistema bancario en consola para practicar los pilares de la **Programación Orientada a Objetos**: clases, objetos, encapsulamiento, composición y atributos estáticos.

> Ejercicio del **Bootcamp Full Stack Java (2026)**.

## ✨ Funcionalidades

- Creación de personas titulares y cuentas bancarias con número de cuenta aleatorio.
- Depósitos con validación de montos positivos.
- Retiros con control de **fondos insuficientes**.
- Informe global de todas las cuentas mediante una lista estática compartida por la clase.

## 🧠 Conceptos aplicados

- **Encapsulamiento:** atributos privados con *getters* y *setters*.
- **Composición:** cada `CuentaBancaria` tiene una `Persona` como titular.
- **Miembros estáticos:** `listaDeCuentasBancarias` registra todas las cuentas creadas.
- **Colecciones:** uso de `ArrayList` y `Random` de la librería estándar.

## 📁 Estructura

```
src/
├── Aplicacion.java          ← escenario de prueba con tres clientes
└── clases/
    ├── CuentaBancaria.java
    └── Persona.java
```

## ▶️ Cómo ejecutarlo

Requisitos: JDK 17 o superior.

```bash
git clone https://github.com/evelyntec/java-poo-cuenta-bancaria.git
cd java-poo-cuenta-bancaria/src
javac Aplicacion.java clases/*.java
java Aplicacion
```

---

## 👩‍💻 Autora

**Evelyn Álvarez Vásquez** · Técnica en Informática en formación (IPLACEX) · Profesora y Magíster en Didáctica de la Matemática

[![LinkedIn](https://img.shields.io/badge/LinkedIn-profesoraevelyn-0A66C2?logo=linkedin&logoColor=white)](https://www.linkedin.com/in/profesoraevelyn/)
[![GitHub](https://img.shields.io/badge/GitHub-evelyntec-181717?logo=github&logoColor=white)](https://github.com/evelyntec)
[![Web](https://img.shields.io/badge/Web-profesoraevelyn.com-00B8D9?logo=googlechrome&logoColor=white)](https://profesoraevelyn.com)
