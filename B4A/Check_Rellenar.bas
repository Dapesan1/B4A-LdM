B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=10.7
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Dim Lista As List
	Dim m As Map
	'Dim Filtrar_Check As Int=1
	'Dim Actualizar_Resp As Int=2
	Private LC_Descripcion As B4XView
	Private LC_Respuesta_Text As B4XView
	'Private LC_Respuesta_OK_NOK As Spinner
	Private LC As CustomListView
	Private Guardar_Check As B4XView
	'Private LC_Tipo_Resp As B4XView
	Private LC_Cabecera_Subconjunto As B4XView
	Private LC_Descripcion2 As B4XView

	Private Check_Rellenar_Num_Fabric As B4XView
	Private Check_Rellenar_Obra As B4XView
	Private Check_Rellenar_Seccion As B4XView
	Private Check_Rellenar_Tipo As B4XView
	Private LC_Hay_Nota As B4XView
	Private LC_Hay_Foto As B4XView
	Private Ocultar_OK As B4XView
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
	
	Starter.SetButtonTintList(Ocultar_OK,Colors.Red, Colors.ARGB(255,59,108,166))

End Sub

Private Sub B4XPage_Appear
	Filtrar_Click

End Sub

''You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.
'Sub B4XPage_Menuclick (Tag As String)
'	If Tag="Salir" Then B4XPages.GetNativeParent(Me).Finish
'End Sub

Private Sub Filtrar_Click
	Ppal.Lista_Resp.Initialize
	Dim Consulta As String ="Select * FROM " & Starter.BD_Check_Respuestas & " WHERE "
	Consulta= Consulta & " Id_Check='" & Ppal.Id_Check_Preg_Selec & "'"
	'Consulta=Consulta & " WHERE Obra='" & Ppal.Obra_Selec & "' and Seccion='" & Ppal.Sec_Selec & "'"
	'Consulta=Consulta & " and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
	Consulta=Consulta & " and Num_Fabric='" & Ppal.Num_Fabric_Selec & "'"
	Consulta=Consulta & " ORDER BY Subconjunto,Orden"
	Log(Consulta)
	'EjecutarConsulta(Consulta, Filtrar_Check)
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
	Wait For (job) JobDone (job As HttpJob)
	Ppal.Id_Resp_Min=10000000
	Ppal.Id_Resp_Max=0
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Lista = jp.NextArray
		Log("Response from server: " & job.GetString)
		LC.Clear		'Borro la tabla
		Dim Seccion As String=""
		Dim Muestra_Linea As Boolean=True
		For i = 0 To Lista.Size - 1		
			m = Lista.Get(i)
			Dim p As B4XView
			If Ocultar_OK.Checked And (m.Get("Respuesta")="OK" Or m.Get("Respuesta")="Reparado") Then
				Muestra_Linea=False
			Else
				Muestra_Linea=True
			End If
			Log(m.Get("Id_Pregunta"))
			If Muestra_Linea=True Then				
				If Seccion<>m.Get("Subconjunto") Then
					'Pongo una cabecera con el subconjunto
					p=xui.CreatePanel("")
					p.SetLayoutAnimated(0, 0, 0, LC.AsView.Width, 30dip)
					p.LoadLayout("LC_Cabecera.bal")
					LC_Cabecera_Subconjunto.Text=m.Get("Subconjunto")
					Seccion=m .Get("Subconjunto")
					LC.Add(p,m .Get("Subconjunto"))
				End If
				p=xui.CreatePanel("")
				p.SetLayoutAnimated(0, 0, 0, LC.AsView.Width, 80dip)
				p.LoadLayout("LC_Panel.bal")
				Ppal.Lista_Resp.Add(m.Get("Id"))
				If m.Get("Respuesta")="" Or m.Get("Respuesta")="Sin inspeccionar" Then
					p.Color=Colors.White
				Else If m.Get("Respuesta")="OK"  Then					
					p.Color=Colors.ARGB(255,198,249,180)
				Else If m.Get("Respuesta")="Reparado" Then
					p.Color=Colors.ARGB(253,255,218,255)
				Else If m.Get("Respuesta")="NOK" Then
					p.Color=Colors.ARGB(255,255,148,155)
				Else If m.Get("Respuesta")="No lo puedo inspeccionar" Or m.Get("Respuesta")="No aplica" Then
					p.Color=Colors.ARGB(255,200,200,200)
				Else
					p.Color=Colors.ARGB(255,255,255,210)
				End If
				
				'LC_Respuesta_OK_NOK.AddAll(Array As String("Sin inspeccionar","OK","NOK","No aplica"))
				LC_Descripcion.Text= m .Get("Descripcion")
				If m.Get("Descripcion2")<>Null Then LC_Descripcion.Text= m.Get("Descripcion") & CRLF & m.Get("Descripcion2")
				If m.Get("Respuesta")<>Null Then
					LC_Respuesta_Text.Text=m.Get("Respuesta")
					If LC_Respuesta_Text.Text.Length>=8 Then
						LC_Respuesta_Text.TextSize=10
					Else
						LC_Respuesta_Text.TextSize=14
					End If
				End If
				If m.Get("Notas")<>Null Then
					If m.Get("Notas")<>"" Then LC_Hay_Nota.Visible=True
				End If
				If m.Get("Imagen1Resp")<>Null Then
					If m.Get("Imagen1Resp")<>"" Then LC_Hay_Foto.Visible=True
				End If
				If m.Get("Imagen2Resp")<>Null Then
					If m.Get("Imagen2Resp")<>"" Then LC_Hay_Foto.Visible=True
				End If
				LC.Add(p,m.Get("Id"))
				
				If Ppal.Id_Resp_Min>m.Get("Id") Then Ppal.Id_Resp_Min=m.Get("Id")
				If Ppal.Id_Resp_Max<m.Get("Id") Then Ppal.Id_Resp_Max=m.Get("Id")
				'Ppal.Lista_Id.Initialize
				'Ppal.Lista_Id.Add(m.Get("Id"))
			End If
		Next
		Check_Rellenar_Num_Fabric.Text=m.Get("Num_Fabric")
		Check_Rellenar_Obra.text=m.Get("Obra")
		Check_Rellenar_Seccion.text=m.Get("Seccion")
		'Check_Rellenar_Tipo.text=m.Get("Tipo_Preg")
		Log("Id_Min:" & Ppal.Id_Resp_Min)
		Log("Id_Max:" & Ppal.Id_Resp_Max)
		'Num_Lineas_INC.Text="Num. de líneas filtradas: " & Lista_INC.Size
		ProgressDialogHide
	End If
	job.Release
End Sub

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
			'EjecutarConsulta(Consulta, Actualizar_Resp)
			Dim job As HttpJob
			job.Initialize("", Me)
			job.PostString("https://dapesan.tk/Almacen.php", Consulta)
		End If
	Next
End Sub

Private Sub LC_ItemClick (Index As Int, Value As Object)
	If IsNumber(LC.GetValue(Index)) Then
		Ppal.Id_Resp_Selec=LC.GetValue(Index)
		B4XPages.ShowPage("Detalle")
	End If
	For i=0 To Ppal.Lista_Resp.Size-1
		Log(Ppal.Lista_Resp.Get(i))
	Next
End Sub

Private Sub Ocultar_OK_CheckedChange(Checked As Boolean)
	Filtrar_Click
End Sub