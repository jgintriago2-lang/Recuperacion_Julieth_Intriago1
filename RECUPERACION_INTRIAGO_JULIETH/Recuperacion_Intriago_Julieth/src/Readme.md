Parte 1. Investigación
#Materia: Fundamentos de Programación B 
        NRC 37712
        Nombre : Julieth Intriago. 
    1. ¿Qué es un paquete ( package ) en Java y por qué los programadores agrupan sus clases en paquetes? Menciona tres razones.
        - Un paquete Un paquete es una agrupación de tipos relacionados que proporciona protección de acceso y gestión del espacio de nombres.
        Fuente: https://docs.oracle.com/javase/tutorial/java/package/packages.html

        1. Se la utiliza para tener mucho mas organizacion en la creacion de proyectos, explicitamente cuando son proyectos muy extensos 

        2. Se la utiliza para vitar conflictos de nombres, dos clases pueden llamarse igual si pertenecen a paquetes diferentes
        
        3. Permite que miembros con modificador protected o sin modificador sean utilizados por las clases del mismo paquete.

    2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da un ejemplo de cada uno tomado del código base.

        Los tipos que son parte de la plataforma Java son miembros de varios paquetes que agrupan clases por función: las clases fundamentales están en java.lang, las clases para leer y escribir están en java.io, y así sucesivamente.
            Fuente: https://docs.oracle.com/javase/tutorial/java/package/packages.html
            Ejemplo de codigo: Biblioteca

    3. ¿Por qué Math y String no necesitan import , pero Arrays , Random y LocalDate sí lo
necesitan?
         Para usar un miembro de un paquete público o un paquete que no sea java.lang, debes hacer un import de la clase o el paquete correspondiente.
            Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html

        4. ¿Qué significa que un método sea public static ? ¿Por qué podemos escribir
Matematicas.sumar(2, 3) sin crear nada antes?

        Los métodos y variables declarados con la palabra clave static pertenecen a la clase misma en lugar de pertenecer a una instancia u objeto en particular.
Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/temporal/ChronoUnit.html
