B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=9.85
@EndOfDesignText@
#Region Shared Files
#CustomBuildAction: folders ready, %WINDIR%\System32\Robocopy.exe,"..\..\Shared Files" "..\Files"
'Ctrl + click to sync files: ide://run?file=%WINDIR%\System32\Robocopy.exe&args=..\..\Shared+Files&args=..\Files&FilesSync=True
#End Region

'Ctrl + click to export as zip: ide://run?File=%B4X%\Zipper.jar&Args=Project.zip

Sub Class_Globals
	Private Root As B4XView
	Private xui As XUI
	Dim p2 As Check_Rellenar
	Dim p3 As Detalle

	
	Dim phone As Phone
	Dim Filtrar_Resp As Int=1
	Dim Filtrar_Preg As Int=2
	Dim Lineas_Preg As Int
	Dim Duplicar_Check As Int=4
	Dim Filtrar_Obra As Int=5
	Dim Filtrar_Preg_Agrup As Int=6
	Dim Crear_Respuestas As Int=7
	
	'Dim parser As JSONParser
	Dim Lista As List
	'Private job As HttpJob
	Private Ppal_Filtrar As B4XView
	Private LR As CustomListView
	Dim LR_Lin_Selec As Int=-1
	Dim LP_Lin_Selec As Int=-1
	Private Ppal_Num_Lineas As B4XView
	Private Ppal_Seccion As Spinner
	Private Ppal_Obra As B4XFloatTextField
	Private LR_Fecha As B4XView
	Private LR_Obra As B4XView
	Private LR_Seccion As B4XView
	Private LR_Nombre_Completo As B4XView
	Private LR_Num_Fabric As B4XView
	'Private Ppal_Num_Preg As B4XView
	Private Ppal_Editar As B4XView
	Private Ppal_Nuevo As B4XView
	Private Ppal_Copiar As B4XView
	Private LP As CustomListView
	Private LP_Obra As B4XView
	'Private LP_Texto_Obra As B4XView
	Private LP_Seccion As B4XView
	Private LP_Proyecto As B4XView
	Private LP_Tipo_Preg As B4XView
	Private Obra_donde_Copiar As String=""
	Private Num_Fabric_Nuevo As String=""
	Private Num_Obras_Encontradas As Int=0

End Sub
Public Sub Initialize
	B4XPages.GetManager.LogEvents = True
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	Root.LoadLayout("Menu_Ppal")
	
	p2.Initialize
	B4XPages.Addpage("Check_Rellenar",p2)
	p3.Initialize
	B4XPages.Addpage("Detalle",p3)
	B4XPages.SetTitle(Me,"Selección del cuestionario")
	
	B4XPages.AddmenuItem(Me,"item1")
	B4XPages.AddmenuItem(Me,"Salir")
	
	Ppal_Obra.TextField.Color = xui.Color_Transparent
	Ppal_Obra.Update
	Ppal_Seccion.AddAll(Array As String("SECCION","TODAS","SOLD","PINT","TERM"))
	

End Sub
Sub B4XPage_Menuclick (Tag As String)
	If Tag="Salir" Then B4XPages.GetNativeParent(Me).Finish
End Sub
'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.


Sub EjecutarConsulta(Query As String, JobName As String)
	Dim job As HttpJob
	job.Initialize(JobName, Me)
	job.PostString("https://dapesan.tk/Almacen.php", Query)
End Sub
Sub JobDone(job As HttpJob)' As Boolean
	
	If job.Success Then
		
		Dim RES As String
		RES = job.GetString
		Log("Response from server: " & RES)
		Dim parser As JSONParser
		parser.Initialize(RES)
		'Dim Lista As List	
		Lista.Initialize
		Lista.Clear
		Lista = parser.NextArray
		Select job.JobName			
			Case Filtrar_Resp
				ProgressDialogShow("Descargando datos")
				'Dim Lista As List		'Genero una lista con la que rellenar la tabla
				'Lista.Initialize
				'Lista = parser.NextArray
				LR.Clear		'Borro la tabla
				Dim Fech As Long
				For i = 0 To Lista.Size - 1
					Dim m As Map = Lista.Get(i)
					Dim p As B4XView
					p=xui.CreatePanel("")
					p.SetLayoutAnimated(0, 0, 0, LR.AsView.Width, 50dip)
					p.LoadLayout("LR_Panel.bal")
					p.Color=Colors.White
					
					DateTime.DateFormat="yyyy-MM-dd"
					If m.Get("Fecha")<>"" Then Fech=DateTime.DateParse(m.Get("Fecha"))
					DateTime.DateFormat="dd/MM/yyyy"
					LR_Fecha.Text= DateTime.Date(Fech)
					LR_Obra.Text= m.Get("Obra")
					LR_Seccion.Text= m.Get("Seccion")
					LR_Nombre_Completo.Text= m.Get("Nombre completo")
					LR_Num_Fabric.Text= m.Get("Num_Fabric")
					LR.Add(p,m.Get("Num_Fabric"))

				Next

			Ppal_Num_Lineas.Text="Num. de líneas filtradas: " & Lista.Size
			ProgressDialogHide
		Case Filtrar_Preg
			'ProgressDialogShow("Descargando datos")
			'Dim Lista As List		
			'Lista.Initialize
			'Lista = parser.NextArray
			LP.Clear
			For i = 0 To Lista.Size - 1
				Dim m As Map = Lista.Get(i)
				Dim p As B4XView
				p=xui.CreatePanel("")
				p.SetLayoutAnimated(0, 0, 0, LR.AsView.Width, 30dip)
				p.LoadLayout("LP_Panel.bal")
				p.Color=Colors.White
					LP_Obra.text= m.Get("Obra")
					LP_Proyecto.Text=m.Get("Proyecto")
					'LP_Texto_Obra.text= m.Get("Cliente") & "-" & m.Get("Descripcion") & ":" & m.Get("Cantidad") & " un."
					LP_Tipo_Preg.Text=m.Get("Tipo_Preg")
					LP_Seccion.text= m.Get("Seccion")
					LP.Add(p,i)
			Next
		Case Duplicar_Check
'			'Dim Lista As List
'			'Lista.Initialize
'			'Lista = parser.NextArray
'			ProgressDialogShow("Almacenando incidencia")
'			DateTime.DateFormat="yyyy-MM-dd HH:mm:ss"
'			Dim Hoy As String =DateTime.Date(DateTime.Now)
'			For i = 0 To Lista.Size - 1
'					Dim m As Map = Lista.Get(i)		
'					Dim Consulta As String="INSERT INTO " & Starter.BD_Check_Preguntas & " (Orden,Obra,Seccion,Tipo_Preg,Descripcion,Descripcion2,Subconjunto,Tipo_Resp,Resp_Correcta,Tolerancia,Fecha_Creacion) VALUES "
'					Consulta=Consulta & "(" & m.Get("Orden") & ",'" & Obra_donde_Copiar & "','" & m.Get("Seccion") & "','" & m.Get("Tipo_Preg") & "','" & m.Get("Descripcion") & "','" & m.Get("Descripcion2") & "','" & m.Get("Subconjunto") 
'					Consulta=Consulta & "','" & m.Get("Tipo_Resp") & "','" & m.Get("Resp_Correcta") & "','" &  m.Get("Tolerancia") & "','" & Hoy & "')"
'					Log(Consulta)
'					Dim JobName As String="j" & i
'					EjecutarConsulta(Consulta, JobName)
'					'Dim job As HttpJob
'					'job.Initialize(JobName, Me)
'					'job.PostString("https://dapesan.tk/Almacen.php", Consulta)
'					'Wait For (job) JobDone(job As HttpJob)
'					'If job.Success Then
'					'	Log("Insertar correcto")
'					'Else
'					'	Log("Insertar fallido")
'					'End If
'					'job.Release					
'			Next	
'			ProgressDialogHide
'			ToastMessageShow("Nuevo cuestionario creado. Haz un nuevo filtro para poderlo seleccionar",True)
		Case Filtrar_Obra
'				Dim Lista As List
'				Lista.Initialize
'				Lista = parser.NextArray
'				Num_Obras_Encontradas=Lista.Size
'				Log("Obras encontradas:" & Num_Obras_Encontradas)
'				'Comprueba si la obra seleccionada existe en la tabla de obras
'				If Num_Obras_Encontradas>0 Then
'					'Comprueba que la combinacion Obra-Seccion-Tipo_Preg no exista ya porque sinó no debería dejar crearlo
'					Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas_Agrup & " WHERE Obra='" & Obra_donde_Copiar
'					Consulta= Consulta & "' and Seccion='" & Ppal.Sec_Selec
'					Consulta=Consulta & "' and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
'					EjecutarConsulta(Consulta, Filtrar_Preg_Agrup)
'					'Wait for JobDone
'				Else
'					ToastMessageShow("La obra que has indicado no existe por lo que no se puede duplicar en ella. Selecciona otra",True)
'				End If
			Case Filtrar_Preg_Agrup
'				'Log("Realizado Filtrar_Preg_Agrup")
'				'Dim Lista As List
'				'Lista.Initialize
'				'Lista = parser.NextArray
'				If Lista.Size=0 Then		'Si no hay ningún cuestionario con la combinación obra-seccion-tipo pregunta duplica el seleccionado, sinó avisa que ya existe
'					'Filtro las preguntas del cuestionario seleccionado
'					Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas & " WHERE Obra='" & Ppal.Obra_Selec
'					Consulta= Consulta & "' and Seccion='" & Ppal.Sec_Selec
'					Consulta=Consulta & "' and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
'					Consulta=Consulta & " ORDER BY Subconjunto,Orden"
'					Log(Consulta)
'					EjecutarConsulta(Consulta, Duplicar_Check)
'				Else
'					ToastMessageShow("El cuestionario que has seleccionado ya existe para esa obra. No puedes crear otro",True)
'				End If
			Case Crear_Respuestas
				'Dim Lista As List
				'Lista.Initialize
				'Lista = parser.NextArray
				ProgressDialogShow("Creando nuevo cuestionario")
				DateTime.DateFormat="yyyy-MM-dd HH:mm:ss"
				Dim Hoy As String =DateTime.Date(DateTime.Now)
				For i = 0 To Lista.Size - 1
					Dim m As Map = Lista.Get(i)
					Dim Consulta As String="INSERT INTO " & Starter.BD_Check_Respuestas & " (Fecha,Realizado_por,Id_Pregunta,Num_Fabric) VALUES "
					Consulta=Consulta & "('" & Hoy & "','" & Ppal.Num_Usuario & "','" & m.Get("Id") & "','" & Num_Fabric_Nuevo & "')"
					Log(Consulta)
					Dim JobName As String="j" & i
					EjecutarConsulta(Consulta, JobName)
				Next 
				ProgressDialogHide
				'ToastMessageShow("Cuestionario creado con éxito",True)
				
		End Select
		
	Else
		Log(job.ErrorMessage)
		ToastMessageShow("Error: " & job.ErrorMessage, True)
	End If
	job.Release
	'Return True
End Sub




Private Sub Ppal_Obra_TextChanged (Old As String, New As String)
	If New.Length>Old.Length Then
		If New.Length=2 Then
			Ppal_Obra.Text=Ppal_Obra.Text & "/"
			Dim TextoObra As EditText=Ppal_Obra.TextField
			TextoObra.SelectionStart=3
			'Obra.SelectionStart=3
		End If		
	End If
End Sub

Private Sub Ppal_Filtrar_Click
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas_Agrup & " WHERE Obra<>'' "
	If Ppal_Obra.Text<>"" Then Consulta= Consulta & " and Obra='" & Ppal_Obra.Text & "'"
	If Ppal_Seccion.SelectedIndex>1 Then Consulta=Consulta & " and Seccion='" & Ppal_Seccion.SelectedItem & "'"
	'Consulta=Consulta & " WHERE Obra='" & Ppal_Obra.Text & "' and Seccion='" & Ppal_Seccion.SelectedItem & "'"
	LR.Clear
	Ppal_Copiar.Visible=False
	Ppal_Nuevo.Visible=False
	Ppal_Editar.Visible=False
	LR_Lin_Selec =-1
	LP_Lin_Selec=-1
	Log(Consulta)
	EjecutarConsulta(Consulta, Filtrar_Preg)


End Sub
Private Sub Ppal_Copiar_Click
	Private dialog As B4XDialog
	dialog.Initialize(B4XPages.GetNativeParent(Me))
	dialog.Title = "Copiar check list"
	Dim input As B4XInputTemplate
	input.Initialize
	input.lblTitle.Text = "Indica la obra en la que copiar el check filtrado"
	'input.ConfigureForNumbers(False, True)
	Wait For (dialog.ShowTemplate(input, "OK", "", "CANCEL")) Complete (Result As Int)
	If Result = xui.DialogResponse_Positive Then
		'Compruebo si la obra existe
		Obra_donde_Copiar = input.Text
		
		Dim Consulta As String="Select * FROM " & Starter.BD_Obras & " WHERE Cod_Obra='" & input.Text & "'"
		Log(Consulta)
		'EjecutarConsulta(Consulta,Filtrar_Obra)
		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("https://dapesan.tk/Almacen.php", Consulta)
		
		Wait for (job) JobDone (job As HttpJob)
		If job.Success Then
			'Dim Lista As List
			'Lista.Initialize
			'Lista = parser.NextArray
			Num_Obras_Encontradas=Lista.Size
			Log("Obras encontradas:" & Num_Obras_Encontradas)
			'Comprueba si la obra seleccionada existe en la tabla de obras
			If Num_Obras_Encontradas>0 Then
				'Comprueba que la combinacion Obra-Seccion-Tipo_Preg no exista ya porque sinó no debería dejar crearlo
				Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas_Agrup & " WHERE Obra='" & Obra_donde_Copiar
				Consulta= Consulta & "' and Seccion='" & Ppal.Sec_Selec
				Consulta=Consulta & "' and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
				'EjecutarConsulta(Consulta, Filtrar_Preg_Agrup)
				Dim job As HttpJob
				job.Initialize("", Me)
				job.PostString("https://dapesan.tk/Almacen.php", Consulta)
				Log(Consulta)
				
				Wait for (job) JobDone (job As HttpJob)
				If job.Success Then
					Log("OK")
					If Lista.Size=0 Then		'Si no hay ningún cuestionario con la combinación obra-seccion-tipo pregunta duplica el seleccionado, sinó avisa que ya existe
						'Filtro las preguntas del cuestionario seleccionado
						Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas & " WHERE Obra='" & Ppal.Obra_Selec
						Consulta= Consulta & "' and Seccion='" & Ppal.Sec_Selec
						Consulta=Consulta & "' and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
						Consulta=Consulta & " ORDER BY Subconjunto,Orden"
						Log(Consulta)
						EjecutarConsulta(Consulta, Duplicar_Check)		'Duplicar check
						
						Wait for (job) JobDone (job As HttpJob)
						If job.Success Then				
							ProgressDialogShow("Almacenando incidencia")
							DateTime.DateFormat="yyyy-MM-dd HH:mm:ss"
							Dim Hoy As String =DateTime.Date(DateTime.Now)
							For i = 0 To Lista.Size - 1
								Dim m As Map = Lista.Get(i)
								Dim Consulta As String="INSERT INTO " & Starter.BD_Check_Preguntas & " (Orden,Obra,Seccion,Tipo_Preg,Descripcion,Descripcion2,Subconjunto,Tipo_Resp,Resp_Correcta,Tolerancia,Fecha_Creacion) VALUES "
								Consulta=Consulta & "(" & m.Get("Orden") & ",'" & Obra_donde_Copiar & "','" & m.Get("Seccion") & "','" & m.Get("Tipo_Preg") & "','" & m.Get("Descripcion") & "','" & m.Get("Descripcion2") & "','" & m.Get("Subconjunto")
								Consulta=Consulta & "','" & m.Get("Tipo_Resp") & "','" & m.Get("Resp_Correcta") & "','" &  m.Get("Tolerancia") & "','" & Hoy & "')"
								Log(Consulta)
								Dim JobName As String="j" & i
								EjecutarConsulta(Consulta, JobName)
							Next
							ProgressDialogHide
							ToastMessageShow("Nuevo cuestionario creado. Haz un nuevo filtro para poderlo seleccionar",True)
						End If
						
					Else
						ToastMessageShow("El cuestionario que has seleccionado ya existe para esa obra. No puedes crear otro",True)
					End If
				End If
			Else
				ToastMessageShow("La obra que has indicado no existe por lo que no se puede duplicar en ella. Selecciona otra",True)
			End If
		End If
	End If
End Sub
Private Sub Ppal_Ver_Click
	
End Sub
Private Sub Ppal_Editar_Click
	
	B4XPages.ShowPage("Check_Rellenar")
	
End Sub
Private Sub Ppal_Nuevo_Click
	'Para crear un nuevo cuestionario traspasa el cuestionario de preguntas a respuestas y pone todas las respuestas en blanco
	Private dialog As B4XDialog
	dialog.Initialize(B4XPages.GetNativeParent(Me))
	dialog.Title = "Rellenar cuestionario"
	Dim input As B4XInputTemplate
	input.Initialize
	input.lblTitle.Text = "Indica el número de fabricación del contenedor"
	'input.ConfigureForNumbers(False, True)
	Wait For (dialog.ShowTemplate(input, "OK", "", "CANCEL")) Complete (Result As Int)
	If Result = xui.DialogResponse_Positive Then
		'Compruebo si la obra existe
		Num_Fabric_Nuevo = input.Text
		'Compruebo si existe una respuesta con ese número de fabricación en LR
		
		'Filtro el cuestionario
		Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas & " WHERE Obra='" & Ppal.Obra_Selec
		Consulta= Consulta & "' and Seccion='" & Ppal.Sec_Selec
		Consulta=Consulta & "' and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
		Consulta=Consulta & " ORDER BY Subconjunto,Orden"
		Log(Consulta)
		EjecutarConsulta(Consulta, Crear_Respuestas)
	End If

End Sub

Private Sub LP_ItemClick (Index As Int, Value As Object)
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	'Pone en blanco la linea que actualmente está seleccionada
	If LP_Lin_Selec >= 0 Then
		Dim p As Panel = LP.GetPanel(LP_Lin_Selec)
		p.Color = Colors.White
	End If
	'Y pone de color la nueva selección
	LP_Lin_Selec=Index
	Dim pnl As B4XView = LP.GetPanel(Index)
	pnl.Color=Colors.ARGB(125, 161,243,255)
	
	Ppal.Obra_Selec=pnl.GetView(0).GetView(0).text
	Ppal.Sec_Selec=pnl.GetView(0).GetView(1).text
	Ppal.Tipo_Preg_Selec=pnl.GetView(0).GetView(2).text
	Ppal_Copiar.Visible=True
	Ppal_Nuevo.Visible=True
	
	Dim Consulta As String="Select * FROM " & Starter.BD_Check_Respuestas_Agrup  & " WHERE Realizado_por<>'' "
	Consulta= Consulta & " and Obra='" & Ppal.Obra_Selec & "'"
	Consulta=Consulta & " and Seccion='" & Ppal.Sec_Selec & "'"
	Consulta=Consulta & " ORDER BY Fecha DESC"
	'Consulta=Consulta & " WHERE Obra='" & Ppal_Obra.Text & "' and Seccion='" & Ppal_Seccion.SelectedItem & "'"
	Log(Consulta)
	EjecutarConsulta(Consulta, Filtrar_Resp)
	
	'Ppal_Editar.Visible=True
	'Log(LP_Lin_Selec)
End Sub
Private Sub LR_ItemClick (Index As Int, Value As Object)
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	'Pone en blanco la linea que actualmente está seleccionada
	If LR_Lin_Selec >= 0 Then
		Dim p As Panel = LR.GetPanel(LR_Lin_Selec)
		p.Color = Colors.White		
	End If
	'Y pone de color la nueva selección
	'Log(Linea_Artic_Selec & "-" & Index)	
	'LI_expand.ToggleItem(Index)	
	LR_Lin_Selec=Index
	Dim pnl As B4XView = LR.GetPanel(Index)
	pnl.Color=Colors.ARGB(125, 161,243,255)
	'ToastMessageShow(LI.GetValue(Index),False)
	Ppal_Editar.Visible=True
	Ppal.Num_Fabric_Selec=pnl.GetView(0).GetView(4).text


	Log(LR_Lin_Selec)
End Sub



