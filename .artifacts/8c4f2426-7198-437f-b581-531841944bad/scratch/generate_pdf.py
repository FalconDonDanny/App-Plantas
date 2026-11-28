from reportlab.lib.pagesizes import letter
from reportlab.lib import colors
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
import os

pdf_path = os.path.expanduser("~/Documents/Guia_Estudio_PlantaCare.pdf")
doc = SimpleDocTemplate(pdf_path, pagesize=letter, rightMargin=36, leftMargin=36, topMargin=36, bottomMargin=36)
story = []
styles = getSampleStyleSheet()

title_style = ParagraphStyle(
    'TitleStyle',
    parent=styles['Heading1'],
    fontSize=20,
    textColor=colors.HexColor('#2E7D32'),
    spaceAfter=10
)

h2_style = ParagraphStyle(
    'H2Style',
    parent=styles['Heading2'],
    fontSize=13,
    textColor=colors.HexColor('#1B5E20'),
    spaceBefore=10,
    spaceAfter=4
)

body_style = ParagraphStyle(
    'BodyStyle',
    parent=styles['Normal'],
    fontSize=9.5,
    textColor=colors.HexColor('#1F2937'),
    spaceAfter=5,
    leading=13
)

story.append(Paragraph("Guía de Estudio y Explicación Técnica: App PlantaCare", title_style))
story.append(Paragraph("Documentación completa paso a paso del desarrollo de la aplicación Android de Cuidado de Plantas para las Actividades 1, 2 y 3.", body_style))
story.append(Spacer(1, 6))

story.append(Paragraph("1. Arquitectura y Estructura del Proyecto", h2_style))
story.append(Paragraph("El proyecto está desarrollado en Kotlin y vistas XML nativas siguiendo los estándares de Android SDK 34 (Android 14) y Material Design 3. Utiliza ViewBinding para conectar las vistas de manera segura.", body_style))

story.append(Paragraph("2. Actividad N°1: Las Seis Pantallas", h2_style))
story.append(Paragraph("• <b>Login (LoginActivity)</b>: Contiene logo, nombre de la app (PlantaCare), correo (edtCorreo), contraseña (edtPassword con inputType='textPassword') y botón de ingreso (btnIngresar).", body_style))
story.append(Paragraph("• <b>Registro (RegistroActivity)</b>: Campos de usuario, correo, contraseña dos veces, RadioGroup con pregunta de nivel de experiencia, casilla de términos (chkTerminos) y botón de registro (btnRegistrar).", body_style))
story.append(Paragraph("• <b>Lista (ListaActivity)</b>: Toolbar con título y botones de acción, y un ScrollView con al menos 3 filas de ejemplo dentro de CardViews estilizadas.", body_style))
story.append(Paragraph("• <b>Agregar (AgregarActivity)</b>: Formulario con campos de nombre, frecuencia de riego y ubicación, y botón de guardar.", body_style))
story.append(Paragraph("• <b>Detalle (DetalleActivity)</b>: Vista completa de un registro de planta con acciones de marcar riego, editar y eliminar.", body_style))
story.append(Paragraph("• <b>IA (IaActivity)</b>: Asistente virtual con campo de consulta (edtConsultaIa), botón de consulta (btnPreguntarIa) y área de respuesta (txtRespuesta) con consejo botánico.", body_style))

story.append(Paragraph("3. Actividad N°2: Recursos, Seguridad e Identidad", h2_style))
story.append(Paragraph("• <b>strings.xml</b>: Todos los textos, hints y contentDescriptions centralizados para internacionalización y accesibilidad.", body_style))
story.append(Paragraph("• <b>colors.xml y values-night/colors.xml</b>: Colores nombrados por función exactamente como se pidió (primario, fondo_tarjeta, fondo_app, secundario, texto_primario, texto_secundario, boton_color, boton_texto) con soporte completo para modo oscuro.", body_style))
story.append(Paragraph("• <b>themes.xml</b>: Estilo propio Widget.AppPlantas.Card usado en múltiples pantallas para las tarjetas.", body_style))
story.append(Paragraph("• <b>Seguridad</b>: Uso estricto de inputType='textPassword' en contraseñas y datos de ejemplo totalmente ficticios.", body_style))

story.append(Paragraph("4. Actividad N°3: El Repositorio en GitHub", h2_style))
story.append(Paragraph("• Repositorio público creado en GitHub con el nombre 'App-Plantas' en la cuenta del usuario.", body_style))
story.append(Paragraph("• Archivo .gitignore configurado para excluir las carpetas build/ y .gradle/.", body_style))
story.append(Paragraph("• Commits estructurados por avance y soporte para agregar colaboradores.", body_style))

story.append(Paragraph("5. Preguntas Frecuentes para la Defensa", h2_style))
story.append(Paragraph("<b>Q: ¿Cómo se comunican las pantallas?</b><br/>R: Mediante Intents explícitos (ej. Intent(this, ListaActivity::class.java)).<br/><br/><b>Q: ¿Cómo se maneja el modo oscuro?</b><br/>R: A través de values-night/colors.xml y themes.xml con el tema DayNight de MaterialComponents.<br/><br/><b>Q: ¿Por qué se usa ScrollView en Lista?</b><br/>R: Para cumplir con el requerimiento de mostrar filas de ejemplo desplazables con diseño nativo XML.", body_style))

doc.build(story)
print("PDF generated successfully at:", pdf_path)
