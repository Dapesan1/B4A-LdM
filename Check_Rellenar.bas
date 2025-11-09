B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=10.7
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	
	Dim Filtrar_Check As Int=1
	Dim Actualizar_Resp As Int=2
	Private LC_Descripcion As B4XView
	Private LC_Respuesta_Text As B4XView
	'Private LC_Respuesta_OK_NOK As Spinner
	Private LC As CustomListView
	Private Guardar_Check As B4XView
	'Private LC_Tipo_Resp As B4XView
	Private LC_Cabecera_Subconjunto As B4XView
	Private LC_Descripcion2 As B4XView
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.Loadlayout("Check_Rellenar")
'	B4XPages.AddmenuItem(Me,"item1")
'	B4XPages.AddmenuItem(Me,"Salir")
	'Dim mi As B4AMenuItem=B4XPages.AddMenuItem(Me,"xx")
	'mi.AddToBar=True
	'mi.Bitmap=xui.LoadBitmapResize(File.DirAssets,"image.png"),64dip,64dip.True)
	B4XPages.SetTitle(Me,"Rellenar check list")



End Sub

Private Sub B4XPage_Appear
	Dim Consulta As String ="Select * FROM " & Starter.BD_Check_Respuestas
	Consulta=Consulta & " WHERE Obra='" & Ppal.Obra_Selec & "' and Seccion='" & Ppal.Sec_Selec & "'"
	Consulta=Consulta & " and Num_Fabric='" & Ppal.Num_Fabric_Selec & "'"
	Consulta=Consulta & " ORDER BY Subconjunto,Id"
	Log(Consulta)
	EjecutarConsulta(Consulta, Filtrar_Check)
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
			
			Case Filtrar_Check
				ProgressDialogShow("Descargando datos")
				Dim Lista As List		'Genero una lista con la que rellenar la tabla
				Lista.Initialize
				Lista = parser.NextArray
				LC.Clear		'Borro la tabla
				Dim Seccion As String=""
				For i = 0 To Lista.Size - 1
					Dim m As Map = Lista.Get(i)
					Dim p As B4XView
					If Seccion<>m.Get("Subconjunto") Then
						'Pongo una cabecera con el subconjunto
						p=xui.CreatePanel("")
						p.SetLayoutAnimated(0, 0, 0, LC.AsView.Width, 30dip)
						p.LoadLayout("LC_Cabecera.bal")
						LC_Cabecera_Subconjunto.Text=m.Get("Subconjunto")
						Seccion=m.Get("Subconjunto")
						LC.Add(p,m.Get("Subconjunto"))
					End If
					p=xui.CreatePanel("")
					p.SetLayoutAnimated(0, 0, 0, LC.AsView.Width, 80dip)
					p.LoadLayout("LC_Panel.bal")
					p.Color=Colors.White
					'LC_Respuesta_OK_NOK.AddAll(Array As String("Sin inspeccionar","OK","NOK","No aplica"))
					LC_Descripcion.Text= m.Get("Descripcion")
					If m.Get("Descripcion2")<>Null Then LC_Descripcion2.Text= m.Get("Descripcion2")
					LC_Respuesta_Text.Text=m.Get("Respuesta")
					'LC_Tipo_Resp.Text= m.Get("Tipo_Resp")
					'If m.Get("Tipo_Resp")="Numero" Then LC_Respuesta_Text.Visible=True
					'If m.Get("Tipo_Resp")="OK-NOK" Then LC_Respuesta_OK_NOK.Visible=True
					'LC_Respuesta_Text.Text= m.Get("Respuesta")
					'LC_Respuesta_OK_NOK.Text= m.Get("Descripcion")
					LC.Add(p,m.Get("Id"))

				Next
				'Num_Lineas_INC.Text="Num. de líneas filtradas: " & Lista_INC.Size
				ProgressDialogHide

		End Select
	Else
		Log(job.ErrorMessage)
		ToastMessageShow("Error: " & job.ErrorMessage, True)
	End If
	job.Release
	'Return True
End Sub

''You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.
'Sub B4XPage_Menuclick (Tag As String)
'	If Tag="Salir" Then B4XPages.GetNativeParent(Me).Finish
'End Sub



Private Sub Guardar_Check_Click
	For i=0 To LC.Size-1
		Dim Resp As String=""
		Dim p As B4XView=LC.GetPanel(i)
		Log(i & "-" & LC.GetValue(i))
		If IsNumber(LC.GetValue(i)) Then		'Si es numérico no es una cabecera
	
			Log(p.GetView(0).GetView(3).text )
			If p.GetView(0).GetView(3).text="Numero" Then Resp= p.GetView(0).GetView(1).text
			If p.GetView(0).GetView(3).text="OK-NOK" Then 
				Log("Spinner:" & p.GetView(0).GetView(2).text)
				Resp=p.GetView(0).GetView(2).text
			End If
			Dim Consulta As String
			Consulta="UPDATE " & Starter.BD_Check_Respuestas & " SET Respuesta='" & Resp
			Consulta=Consulta & "' WHERE Id=" & LC.GetValue(i)

			Log(Consulta)
			EjecutarConsulta(Consulta, Actualizar_Resp)
		End If
	Next
End Sub

Private Sub LC_ItemClick (Index As Int, Value As Object)
	If IsNumber(LC.GetValue(Index)) Then
		Ppal.Id_Selec=LC.GetValue(Index)
		B4XPages.ShowPage("Detalle")
	End If

End Sub