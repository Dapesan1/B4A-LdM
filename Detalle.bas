B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=10.7
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	
	Dim Filtrar_Id As Int=1
	Dim Actualizar_Resp As Int=2
	Private Detalle_Subconjunto As B4XView
	Private Detalle_Descripcion As B4XView
	Private Detalle_Descripcion2 As B4XView
	Private Detalle_Respuesta_Numero As B4XView
	Private Detalle_Respuesta_OK_NOK As Spinner
	Private Detalle_Anterior As B4XView
	Private Detalle_Siguiente As B4XView
	Private Detalle_Id As B4XView
	Private Detalle_Orden As B4XView
	Private Detalle_Tipo_Resp As B4XView
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.Loadlayout("Detalle")
	Detalle_Respuesta_OK_NOK.AddAll(Array As String("Sin inspeccionar","OK","NOK","No aplica"))
End Sub

Private Sub B4XPage_Appear 
	Limpia_Detalles
	Filtrar_Linea
End Sub

Sub B4XPage_Disappear
	Guardar
End Sub
'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.
Private Sub Filtrar_Linea
	Dim Consulta As String="Select * FROM " & Starter.BD_Check_Respuestas
	Consulta=Consulta & " WHERE Id=" & Ppal.Id_Selec
	Log(Consulta)
	EjecutarConsulta(Consulta, Filtrar_Id)
End Sub
Private Sub Guardar
	Dim Consulta As String
	Dim Resp As String=""
	If Detalle_Tipo_Resp.Text="Numero" Then Resp=Detalle_Respuesta_Numero.Text
	If Detalle_Tipo_Resp.Text="OK-NOK" Then Resp=Detalle_Respuesta_OK_NOK.SelectedItem
	Consulta="UPDATE " & Starter.BD_Check_Respuestas & " SET Respuesta='" & Resp
	Consulta=Consulta & "' WHERE Id=" & Detalle_Id.Text
	Log(Consulta)
	EjecutarConsulta(Consulta, Actualizar_Resp)
End Sub
Private Sub Limpia_Detalles
	Detalle_Respuesta_Numero.Visible=False
	Detalle_Respuesta_OK_NOK.Visible=False
End Sub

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
		Select job.JobName
			
			Case Filtrar_Id
				ProgressDialogShow("Descargando datos")
				Dim Lista As List		'Genero una lista con la que rellenar la tabla
				Lista.Initialize
				Lista = parser.NextArray

				Dim m As Map = Lista.Get(0)
				Detalle_Id.Text= m.Get("Id")
				Detalle_Orden.Text= m.Get("Orden")
				Detalle_Subconjunto.Text= m.Get("Subconjunto")
				Detalle_Descripcion.Text= m.Get("Descripcion")
				Detalle_Descripcion2.Text= m.Get("Descripcion2")
				Detalle_Tipo_Resp.Text=m.Get("Tipo_Resp")	
				If m.Get("Tipo_Resp")="Numero" Then 
					Detalle_Respuesta_Numero.Visible=True
					If m.Get("Respuesta")<>Null Then Detalle_Respuesta_Numero.Text=m.Get("Respuesta")
				End If
				If m.Get("Tipo_Resp")="OK-NOK" Then 					
					Detalle_Respuesta_OK_NOK.Visible=True
					If m.Get("Respuesta")<>Null Then Detalle_Respuesta_OK_NOK.SelectedIndex=Detalle_Respuesta_OK_NOK.IndexOf(m.Get("Respuesta"))
				End If
				ProgressDialogHide

		End Select
	Else
		Log(job.ErrorMessage)
		ToastMessageShow("Error: " & job.ErrorMessage, True)
	End If
	job.Release
	'Return True
End Sub

Private Sub Detalle_Anterior_Click
	Guardar
	Limpia_Detalles
	Ppal.Id_Selec=Ppal.Id_Selec-1
	Filtrar_Linea
End Sub

Private Sub Detalle_Siguiente_Click
	Guardar
	Limpia_Detalles
	Ppal.Id_Selec=Ppal.Id_Selec+1
	Filtrar_Linea
End Sub