# Classe Abstrata vs Interface

## Classe Abstrata

Uma **Classe Abstrata** serve como base para outras classes, normalmente define comportamento comuns ou métodos abstratos.

- Geralmente nas classes Abstratas, existem métodos sem corpo que serão implementados nas subclasses.

###  Quando Utilizar Uma Classe Abstrata?

- Quando se precisa compartilhar códigos entre várias classes relacionadas, ou atributos, lógicas, atributos com estados, construtores e etc...
- Grande utilização em classes que têm forte relação entre si!

---

## Interface

Uma **interface** define um contrato, que é basicamente:  
*"Qualquer classe que implementa tem que seguir essas REGRAS"*

### Quando Utilizar Uma Interface?

- Quando se necessita de classes totalmente diferentes compartilhando um comportamento em comum.


### Se precisar de Estado/Construtores/Logica/Codigos utilize de uma AbstractClass. Mas caso voce queira um comportamento generico e mais flexivel utilize uma Interface.

