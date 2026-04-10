# README.md pour l'Activité Pratique N°1

```markdown
# Activité Pratique N°1 - Injection des Dépendances

## Description
Ce projet illustre le concept d'injection des dépendances en Java,
en passant d'une approche manuelle vers le Framework Spring.

## Structure du projet
```
src/
├── main/java/
│   ├── dao/
│   │   ├── IDao.java
│   │   └── DaoImpl.java
│   ├── metier/
│   │   ├── IMetier.java
│   │   └── MetierImpl.java
│   ├── presentation/
│   │   ├── PresentationStatique.java
│   │   ├── PresentationDynamique.java
│   │   ├── PresentationSpringXML.java
│   │   └── PresentationSpringAnnotations.java
│   └── config/
│       └── applicationContext.xml
```

## Concepts implémentés

### 1. Interface IDao
Contient la méthode `getData()` qui retourne une valeur numérique.

### 2. Interface IMetier
Contient la méthode `calcul()` qui effectue un traitement métier.

### 3. Couplage faible
`MetierImpl` dépend de l'interface `IDao` et non d'une implémentation
concrète, ce qui permet de changer l'implémentation sans modifier le code métier.

## Injection des dépendances

### a. Instanciation statique
```java
DaoImpl dao = new DaoImpl();
MetierImpl metier = new MetierImpl();
metier.setDao(dao);
System.out.println(metier.calcul());
```

### b. Instanciation dynamique
```java
Scanner scanner = new Scanner(System.in);
String daoClassName = scanner.nextLine();
Class cDao = Class.forName(daoClassName);
IDao dao = (IDao) cDao.newInstance();
```

### c. Framework Spring - Version XML
```xml
<bean id="dao" class="dao.DaoImpl"/>
<bean id="metier" class="metier.MetierImpl">
    <property name="dao" ref="dao"/>
</bean>
```

### d. Framework Spring - Version Annotations
```java
@Component
public class DaoImpl implements IDao { ... }

@Component
public class MetierImpl implements IMetier {
    @Autowired
    private IDao dao;
}
```

## Technologies utilisées
- Java 17
- Spring Framework
- Maven

## Auteur
Aya Moudatir 
```
