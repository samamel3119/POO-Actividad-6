# Actividad 6 — CRUD con Interfaz Gráfica y Archivos de Texto (POO)

Aplicación de escritorio en **Java (Swing)** con persistencia en archivo de texto plano (`friendsContact.txt` mediante `RandomAccessFile`), desarrollada para el curso de **Programación Orientada a Objetos** de la **Universidad Nacional de Colombia — Sede Medellín**.

## Información Académica

* **Asignatura:** Programación Orientada a Objetos (2026-2S)
* **Docente:** Walter Hugo Arboleda Mazo
* **Estudiante:** Samuel David Yepes Zambrano
* **Correo institucional:** syepesz@unal.edu.co
* **Documento:** 1100016676
* **Fecha de entrega:** 10 de diciembre de 2026

## Estructura del Proyecto

El proyecto está organizado en el paquete `crud` separando la lógica de acceso a archivos de la interfaz gráfica:

* `Principal.java`: punto de entrada (`main`) que inicializa `GestorContactos` y abre `VentanaCRUD`.
* `GestorContactos.java`: encapsula las operaciones **Create**, **Read**, **Update** y **Delete** sobre `friendsContact.txt` usando `RandomAccessFile`.
* `VentanaCRUD.java`: interfaz gráfica en Java Swing con campos de texto (`Nombre` y `Número`), área de resultados y botones **Create**, **Read**, **Update** y **Delete**.

## Operaciones CRUD Implementadas

1. **Create:** valida campos no vacíos, verifica que no exista un contacto duplicado por nombre o número y guarda el registro en formato `nombre!numero` en `friendsContact.txt`.
2. **Read:** lee los registros desde `friendsContact.txt` y permite listar todos los contactos o filtrar por nombre.
3. **Update:** busca un contacto por nombre y actualiza su número telefónico de forma persistente en el archivo.
4. **Delete:** busca un contacto por nombre y elimina su registro del archivo.
