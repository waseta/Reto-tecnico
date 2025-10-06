# language: es
Característica: Interacción con el componente JQuery Datepicker

  Escenario: Reserva de una cita seleccionando una fecha en el calendario
    Dado que el usuario abre la página del Datepicker
    Y cambia al iframe del calendario
    Cuando hace clic en el campo de selección de fecha
    Y selecciona el día 15 del mes actual
    Entonces debería ver la fecha seleccionada en el campo de texto

  Escenario: Selección de una fecha específica en un mes diferente
    Dado que el usuario abre la página del Datepicker
    Y cambia al iframe del calendario
    Cuando hace clic en el campo de selección de fecha
    Y navega al próximo mes
    Y selecciona el día 10 del próximo mes
    Entonces debería ver la fecha seleccionada en el campo de texto

  Escenario: Validación de campo bloqueado
    Dado que el usuario abre la página del Datepicker
    Y cambia al iframe del calendario
    Cuando intenta ingresar una fecha manualmente
    Entonces el campo no debería permitir edición manual