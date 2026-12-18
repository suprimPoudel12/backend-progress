# Progress Tracker

## Roadmap

```mermaid
gantt
    title Java Learning & OOP Progress Tracker
    dateFormat YYYY-MM-DD
    axisFormat %b %d
    todayMarker stroke-width:2px,stroke:#f59e0b,opacity:0.8

    section Fundamentals & Syntax
    Methods, static vs instance, pass-by-value   :done, f1, 2026-11-29, 3d
    Strings, StringBuilder, & Loops              :done, f2, 2026-12-02, 4d
    Arrays & Basic Problem Solving               :done, f3, 2026-12-06, 4d
    Chapters 1 & 2 Catch-up                      :done, f4, 2026-12-10, 4d
    Git Setup & .gitignore (*.class)             :done, f5, 2026-12-17, 1d

    section Encapsulation & Packages
    Classes, Objects, new & Constructors         :done, o1, 2026-12-14, 2d
    Access Modifiers (pub/prot/def/priv)         :done, o2, 2026-12-16, 2d
    Getters, Setters & Encapsulation             :done, o3, 2026-12-17, 2d
    Packages & Imports (java.lang, custom)       :done, o4, 2026-12-18, 1d

    section Inheritance (Current Focus)
    Single & Hierarchical Inheritance (extends)  :active, i1, 2026-12-18, 2d
    super Keyword (constructor, field, method)   :active, i2, 2026-12-19, 2d
    Inheritance Practice Exercises               :i3, after i2, 2d

    section Remaining OOP Pillars
    Polymorphism (Overloading & Overriding)      :p1, after i3, 3d
    Runtime Polymorphism & instanceof            :p2, after p1, 2d
    Abstraction (Abstract Classes)               :p3, after p2, 2d
    Interfaces & Multiple Inheritance            :p4, after p3, 2d
    Employee OOP Mini-Challenge                  :p5, after p4, 2d

    section Next Java Topics (Adjust to Syllabus)
    Exception Handling (try/catch/finally)       :a1, after p5, 3d
    File I/O & Streams                           :a2, after a1, 3d
    Collections Framework (List, Set, Map)       :a3, after a2, 5d
    Multithreading Basics                        :a4, after a3, 3d
    Final Revision & Mini Project                :a5, after a4, 5d

```

## Skill / Topic Tree

```mermaid
flowchart LR
    A[Start]:::done --> B[Core Concepts]:::done
    B --> C[Current Focus]:::active
    C --> D[Next Goal]

    classDef done fill:#2ea44f,stroke:#1b1f23,color:#fff
    classDef active fill:#dbab09,stroke:#1b1f23,color:#002
```
