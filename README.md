Nombre: Leticia Reyes Santos   ID:10159455

//Ejercicio 1 teoria
1. factorial(5) 5*
	factorial(4) 4*
		factorial(3) 3*
			factorial(2) 2*
				factorial(1) return 1


2. El algoritmo factorial no genera un arbol ramificado como Fibonacci, porque este solo presenta una llamada recursiva, por lo que simplemente se va acercando al caso base en cada llamada

3. Tanto la complejidad espacial como la complejidad lineal son O(n) debido a que el algoritmo se ejecuta n veces, una vez por cada llamada, en otras palabras el stack crece junto con n.

4. se reduce el costo espacial ya que el call stack desaparece

5. Al usar tail recursion, la complejidad sigue siendo la misma, ya que este lo unico que esta haciendo es que en vez de acumular el resultado en el stack, lo esta acumulando en el heap

6. Elegiria la version recursiva al optar por legibilidad del codigo, asi como Tambien cuando conozco el valor de n y el mismo es bajo.

//Ejercicio 2 Teoria

7. fib(6)
	fib(5) -> fib(4) -> fib(3) -> fib(2) -> fib(1) -> retorno 1 fib(0) retorno 0
		fib(4) ->fib(3) -> fib(2) -> fib(1) retorno 1 -> fib(0) retorno 0
			fib(3) -> fib(2) -> fib(1) retorno 1 -> fib(0) retorno 0
				fib(2) -> fib(1) retorno 1, fib(0) retorno 0
					fib(1) retorno 1
						fib(0) retorno 0

se repite el subproblema 4, 3, 2, 1, 0

8. El costo del algoritmo no tiene que ver con la recursion, sino el tener que recalcular tantas veces el mismo problema, que se llama una y otra vez cuando ya fue calculado, esto aumenta innecesariamente el call stack

9. Las llamadas mas redundantes son fib(1), fib(0) y agregando fib(4) se puede observar que el crecimiento exponencial se debe a que al recalcular, no llamo fib(1) una sola vez, se llama varias veces, arrastrando consigo mas llamadas, en este caso fib(0)

10. La complejidad temporal de la implementacion naive del algoritmo es O(2^n), sin embargo al pasar a la version memorizada, esta se reduce considerablemente a O(n), porque al tener donde almacenar cada resultado, cada llamada se repite una sola vez, la complejidad espacial se mantiene igual ya que usa la misma cantidad de recursos en ambos escenarios

12. Si tengo un n = 100,000, la que mas conviene usar es la memorizacion, la implementacion ingenua esta totalmente descartada porque significaria una complejidad espacial exagerada, mientras que al usar memorizacion mantengo mi O(n)


//Ejercicio 3 Teoria

13. Hanoi para n=3

Hanoi(2, origen destino, auxiliar)
Hanoi(2, auxiliar, origen, destino)
n = 2
Hanoi(1, origen, destino, auxiliar)
Hanoi(1, auxiliar, origen, destino)
n = 1 -> imprime en consola
A la hora de mover el disco central , el problema se divide en 2 llamadas identicas que representan el antes de realizar el movimiento y el despues, esto tambien justifica su complejidad exponencial

14. siguiendo la formula en 2^n - 1, hanoi(3) necesitaria un minimo de 7 movimientos

15. A pesar de que ambos son de complejidad exponencial, en hanoi se llama la funcion 2 veces siempre, sin embargo, no hay subproblemas repetidos, por lo que no tengo informacion innecesaria y para cada disco se necesita esa secuencia de pasos

16. Al final una version iterativa deberia realizar un minimo de 7 pasos en este caso, por lo que no es mas eficiente, solo cambia el approach

18. Al solo tener que evaluar 2^n -1 el problema reduce su complejidad a O(1)

19. Hanoi recursivo es la forma mas efectiva de resolver este algoritmo, y como vimos, los subproblemas no se repiten de forma innecesaria como en el algoritmo fibonacci, por lo que argumentar que esta mal diseñado solo por su complejidad estaria dejando de lado estas ventajas

//Ejercicio 4 Teoria

fragmento A -> costo dominante O(n), por la misma razon del factorial, este se ejecuta n cantidad de veces y cada llamada reduce n -1

fragmento B -> costo dominante O(n), una sola llamada recursiva

fragmento C -> costo dominante O(n)


21. La version iterativa reduce el costo debido a que ya no hay un costo acumulado en el callStack, a pesar de mostrar el mismo approach, el costo de la version recursiva se degrada porque toma cada caracter y lo va agregando al stack

22. Lo unico que cambia en el iterativo es que ya no tengo stackFrames porque 

