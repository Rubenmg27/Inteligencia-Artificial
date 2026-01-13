;841886 Martin Gonzalez, Ruben
; -------------------------------------------------------------
; MODULO MAIN
;-------------------------------------------------------------
(defmodule MAIN 
	(export deftemplate nodo casilla)
	(export deffunction heuristica)
)

; Definimos tipos de datos. Se pide b squeda A*
; por lo que necesitamos saber que nodos est n abiertos o cerrados y el coste

	
(deftemplate MAIN::nodo
	(multislot estado)
	(multislot camino)
	(slot coste (default 0))
	(slot heuristica)
     (slot clase (default abierto)))

(defglobal MAIN
   ?*estado-inicial* = (create$ O C O C O)
   ?*estado-final* = (create$ C C C O C))

(deffunction MAIN::heuristica ($?estado)
   (bind ?res 0)
   (loop-for-count (?i 1 5)
    (if (neq (nth$ ?i $?estado)
             (nth$ ?i ?*estado-final*))
         then (bind ?res (+ ?res 1))
     )
    )
   ?res)
   
;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
;;;     MODULO MAIN::INICIAL        ;;;
;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
(deffacts nodoIncial
   (nodo   (estado ?*estado-inicial*)
           (camino)
           (heuristica (heuristica ?*estado-inicial*))
           (clase abierto)))
 


   
;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
;;; MODULO MAIN::CONTROL            ;;;
;;; A*                              ;;;
;;;;;;;;;;;;;;;;;;;;; ;;;;;;;;;;;;;;;;;;


(defrule MAIN::pasa-el-mejor-a-cerrado-A*
	?nodo <- (nodo (heuristica ?h1)
			(coste ?c1)
			(clase abierto)
		 )
	(not (nodo (clase abierto)
			(heuristica ?h2)
			(coste ?c2&:(< (+ ?c2 ?h2) (+ ?c1 ?h1)))
	     )
	)
	=>
	(modify ?nodo (clase cerrado))
	(focus OPERADORES)
)

;-------------------------------------------------------------
; MODULO OPERADORES
;-------------------------------------------------------------
; en el modulo operadores englobamos las tres acciones 
 (defmodule OPERADORES
   (import MAIN deftemplate nodo)
   (import MAIN deffunction heuristica))

(defrule OPERADORES::intercambiar2C
   (nodo (estado $?a C C $?b)
          (camino $?movimientos)
          (clase cerrado)
          (coste ?coste))
=>
   (bind $?nuevo-estado (create$  $?a O O $?b ))
   (assert (nodo 
		      (estado $?nuevo-estado)
              (camino $?movimientos (implode$ $?nuevo-estado))
              (coste (+ ?coste 1))
              (heuristica (heuristica $?nuevo-estado)))))

(defrule OPERADORES::intercambiar2O
   (nodo (estado $?a O O $?b)
          (camino $?movimientos)
          (clase cerrado)
          (coste ?coste))
=>
   (bind $?nuevo-estado (create$  $?a C C $?b ))
   (assert (nodo 
		      (estado $?nuevo-estado)
              (camino $?movimientos (implode$ $?nuevo-estado))
              (coste (+ ?coste 1))
              (heuristica (heuristica $?nuevo-estado)))))

(defrule OPERADORES::intercambiarCO
   (nodo (estado $?a C O $?b)
          (camino $?movimientos)
          (clase cerrado)
          (coste ?coste))
=>
   (bind $?nuevo-estado (create$  $?a O C $?b ))
   (assert (nodo 
		      (estado $?nuevo-estado)
              (camino $?movimientos (implode$ $?nuevo-estado))
              (coste (+ ?coste 1))
              (heuristica (heuristica $?nuevo-estado)))))

(defrule OPERADORES::intercambiarOC
   (nodo (estado $?a O C $?b)
          (camino $?movimientos)
          (clase cerrado)
          (coste ?coste))
=>
   (bind $?nuevo-estado (create$  $?a C O $?b ))
   (assert (nodo 
		      (estado $?nuevo-estado)
              (camino $?movimientos (implode$ $?nuevo-estado))
              (coste (+ ?coste 1))
              (heuristica (heuristica $?nuevo-estado)))))
				  
;-------------------------------------------------------------
; MODULO RESTRICCIONES
;-------------------------------------------------------------
; Nos quedamos con el nodo de menor coste
; Soluci n v lida si el coste de cada operador es 1.

(defmodule RESTRICCIONES
   (import MAIN deftemplate nodo))
 
; eliminamos nodos repetidos (Falta eliminar los de igual coste -INTENTALO)
(defrule RESTRICCIONES::repeticiones-de-nodo
	(declare (auto-focus TRUE))
      ?nodo1 <- (nodo (estado $?estado) (camino $?camino1))
      (nodo (estado $?estado) 
        (camino $?camino2&:(> (length$ ?camino1) (length$ ?camino2))))
 =>
   (retract ?nodo1))
;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
;;;    MODULO MAIN::SOLUCION        ;;;
;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;

(defmodule SOLUCION
   (import MAIN deftemplate nodo))

(defrule SOLUCION::reconoce-solucion
   (declare (auto-focus TRUE))
   ?nodo <- (nodo (estado C C C O C)
               (camino $?movimientos))
 => 
   (retract ?nodo)
   (assert (solucion $?movimientos)))

(defrule SOLUCION::escribe-solucion
   (solucion $?movimientos)
  =>
   (printout t "La solucion tiene:"(length$ $?movimientos) " pasos" crlf)
   (printout t "O C O C O" crlf)
   (loop-for-count (?i 1 (length$ $?movimientos))
	(printout t (nth$ ?i $?movimientos) crlf))


   (halt))