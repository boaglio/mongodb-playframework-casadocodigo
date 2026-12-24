
MongoDB + Play Framework + Bootstrap

mongodb-playframework-casadocodigo
======================================

* Database.....: *test*
* Collection...: *seriados*

* Exemplo de documento

```
db.seriados.findOne()
 
{
    "_id" : ObjectId("53fd3aa68fc5e9cd4b8b4567"),
    "nome" : "Breaking Bad",
    "personagens" : [ 
        "Walter White", 
        "Skyler White", 
        "Jesse Pinkman", 
        "Hank Schrader", 
        "Marie Schrader ", 
        "Saul Goodman"
    ]
}
```


Para executar:

sbt run  (Java 17 e sbt: https://www.scala-sbt.org/) 


> ![Compre agora](https://github.com/boaglio/boaglio/blob/master/mongodb.png)
>
> :green_book: este repositório faz parte do livro *MongoDB*
>
> :face_with_head_bandage: [ajude o meu trabalho e compre uma cópia](https://www.casadocodigo.com.br/products/livro-mongodb)!
>
> custa menos que um :hamburger: lanche :fries:!
