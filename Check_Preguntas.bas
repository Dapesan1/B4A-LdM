B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=10.7
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private pop As ASPopupMenu
	
	Private Check_Rellenar_Obra As B4XView
	Private Check_Rellenar_Seccion As B4XView
	Private Check_Rellenar_Tipo As B4XView
	Private LPR_Descripcion As B4XView
	Private LPR_Id_Orden As B4XView
	Dim LPR_Lin_Selec As Int=-1
	Dim Lista As List
	Dim m As Map
	
	Dim phone As Phone
	Private LPR As CustomListView
	Private Ppal_Nuevo As B4XView
	Private Ppal_Editar As B4XView
	Private Ppal_Borrar As B4XView
	Private Ppal_Copiar As B4XView
	Private LC_Cabecera_Subconjunto As B4XView
	Private LP_Hay_Foto As B4XView
	Private Sincronizar_pregunta As B4XView
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.Loadlayout("Check_Preguntas")
	
	MenuPop_Config
	
	B4XPages.SetTitle(Me,"Editar check list")
	
End Sub
Private Sub B4XPage_Appear
	Check_Rellenar_Obra.Text=Ppal.Obra_Selec
	Check_Rellenar_Seccion.text=Ppal.Sec_Selec
	'Check_Rellenar_Tipo.text=Ppal.Tipo_Preg_Selec
	
	'Ppal_Copiar.Visible=False
	'Ppal_Nuevo.Visible=False
	'Ppal_Editar.Visible=False
	'Ppal_Borrar.Visible=False
	'Sincronizar_pregunta.Visible=False
	Filtra_Preguntas
End Sub

'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.
Private Sub Filtra_Preguntas
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas & " WHERE Obra<>'' "
	Consulta=Consulta & " and Id_Check=" & Ppal.Id_Cuestionario_Selec
	Consulta = Consulta & " ORDER BY Subconjunto,Id"
	LPR_Lin_Selec=-1
	Log(Consulta)
	Ppal.Lista_Preg.Initialize
	
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
	Wait For (job) JobDone (job As HttpJob)
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Lista = jp.NextArray
		Log("Response from server: " & job.GetString)
		LPR.Clear
		Dim Seccion As String=""
		For i = 0 To Lista.Size - 1		
			m = Lista.Get(i)
			Dim p As B4XView
			Ppal.Lista_Preg.Add(m.Get("Id"))
			If Seccion<>m.Get("Subconjunto") Then
				'Pongo una cabecera con el subconjunto
				p=xui.CreatePanel("")
				p.SetLayoutAnimated(0, 0, 0, LPR.AsView.Width, 30dip)
				p.LoadLayout("LC_Cabecera.bal")
				LC_Cabecera_Subconjunto.Text=m.Get("Subconjunto")
				Seccion=m .Get("Subconjunto")
				LPR.Add(p,m .Get("Subconjunto"))
			End If
			p=xui.CreatePanel("")
			p.SetLayoutAnimated(0, 0, 0, LPR.AsView.Width, 75dip)
			p.LoadLayout("LPR_Panel.bal")
			p.Color=Colors.White
			If m.Get("Descripcion2")<>Null Then
				LPR_Descripcion.Text=m.Get("Descripcion") & CRLF & m.Get("Descripcion2")
			Else
				LPR_Descripcion.Text=m.Get("Descripcion")
			End If
			
			LPR_Id_Orden.Text=m.Get("Orden")
			If m.Get("Imagen1Preg")<>Null Then
				If m.Get("Imagen1Preg")<>"" Then LP_Hay_Foto.Visible=True
			End If
			If m.Get("Imagen2Preg")<>Null Then
				If m.Get("Imagen2Preg")<>"" Then LP_Hay_Foto.Visible=True
			End If
			LPR.Add(p,m.Get("Id"))
		Next
	End If
	job.Release
End Sub

Private Sub Ppal_Borrar_Click
	Dim Dialog As B4XDialog
	Dialog.Initialize(Root)
	Dialog.Title = "Eliminar pregunta"
	Dim rs As ResumableSub = Dialog.Show("Solo puedes eliminar una pregunta si no hay ninguna respuesta almacenada. No tiene vuelta atrás. ¿Estas seguro que deseas continuar?","Si","","Cancelar")
	Wait For (rs) Complete (Result As Int)
	If Result = xui.DialogResponse_Positive Then
		'Compruebo antes de borrar la línea si hay alguna respuesta con esa pregunta.Si lo hay aviso que no se puede borrar
		Dim Consulta As String="Select * FROM " & Starter.BD_Check_Respuestas & " WHERE Id_Pregunta=" & Ppal.Id_Selec
		Log(Consulta)
		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("https://dapesan.tk/Almacen.php", Consulta)
		
		Wait for (job) JobDone (job As HttpJob)
		If job.Success Then
			Dim jp As JSONParser
			jp.Initialize(job.GetString)
			Dim Lista As List = jp.NextArray
			Log("Response from server: " & job.GetString)
			If Lista.Size>0 Then 
				ToastMessageShow("No se puede borrar la pregunta porque existen respuestas creadas.Hay que borrarlas antes",True)
			Else
				Consulta ="DELETE FROM " & Starter.BD_Check_Preguntas & " WHERE Id=" & Ppal.Id_Selec
				Log(Consulta)
				Dim job1 As HttpJob
				job1.Initialize("", Me)
				job1.PostString("https://dapesan.tk/Almacen.php", Consulta)
				Wait For (job1) JobDone (job1 As HttpJob)
				If job1.Success Then
					ToastMessageShow("Pregunta eliminada",False)
					Filtra_Preguntas
				Else
					ToastMessageShow("Ha habido algún problema y no se ha podido realizar el borrado",False)
				End If
				job.Release
			End If
	
		End If
		job.release
	End If

End Sub

Private Sub Ppal_Editar_Click
	If LPR_Lin_Selec >= 0 Then
		For i=0 To Ppal.Lista_Preg.Size-1
			Log(Ppal.Lista_Preg.Get(i))
			
		Next
		B4XPages.ShowPage("Detalle_Preguntas")	
		B4XPages.MainPage.p5.Detalle_Anterior.Visible=True
		B4XPages.MainPage.p5.Detalle_Siguiente.Visible=True
	Else
		ToastMessageShow("Debes tener una línea seleccionada",False)
	End If
End Sub

Private Sub Ppal_Nuevo_Click
	ProgressDialogShow("Guardando datos")
	Dim x As String=Ppal.Id_Selec
	m = Lista.Get(Ppal.Lista_Preg.IndexOf(x))
	Dim Consulta As String="INSERT INTO " & Starter.BD_Check_Preguntas & " (Id_Check,Orden,Obra,Seccion,Fecha_Creacion) VALUES "
	Consulta=Consulta & "(" & m .Get("Id_Check") & "," & m .Get("Orden") & ",'" & m .Get("Obra") & "','" & m .Get("Seccion") & "','"  & Ppal.Hoy & "')"

	Log(Consulta)
	'EjecutarConsulta(Consulta, Actualizar_Resp)
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
	Wait for (job) JobDone (job As HttpJob)
	If job.Success Then
		Log("Respuesta actualizada")
	End If
	ProgressDialogHide
	job.Release
	
	Filtra_Preguntas
End Sub

Private Sub Ppal_Copiar_Click
	ProgressDialogShow("Guardando datos")
	Dim x As String=Ppal.Id_Selec
	m = Lista.Get(Ppal.Lista_Preg.IndexOf(x))
	Dim Consulta As String="INSERT INTO " & Starter.BD_Check_Preguntas & " (Id_Check,Orden,Obra,Seccion,Descripcion,Descripcion2,Subconjunto,Tipo_Resp,Resp_Correcta,Tolerancia,Fecha_Creacion) VALUES "
	Consulta=Consulta & "(" & m .Get("Id_Check") & "," & m .Get("Orden") & ",'" & m .Get("Obra") & "','" & m .Get("Seccion") & "','',''," 
	Consulta=Consulta  & "'" & m .Get("Subconjunto") & "','" & m .Get("Tipo_Resp") & "','" & m .Get("Resp_Correcta") & "','" & m .Get("Tolerancia") & "','" & Ppal.Hoy & "')"

	Log(Consulta)
	'EjecutarConsulta(Consulta, Actualizar_Resp)
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
	Wait for (job) JobDone (job As HttpJob)
	If job.Success Then
		Log("Respuesta actualizada")
	End If
	ProgressDialogHide
	job.Release
	
	Filtra_Preguntas
End Sub

Private Sub LPR_ItemClick (Index As Int, Value As Object)
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	'Pone en blanco la linea que actualmente está seleccionada
	If LPR_Lin_Selec >= 0 Then
		Dim pa As Panel = LPR.GetPanel(LPR_Lin_Selec)
		pa.Color = Colors.White
	End If
	'Y pone de color la nueva selección
	LPR_Lin_Selec=Index
	Dim pnl As B4XView = LPR.GetPanel(Index)
	pnl.Color=Colors.ARGB(125, 161,243,255)
	
	Ppal.Id_Selec=LPR.GetValue(Index)
	Log("Id Selec:" & Ppal.Id_Selec)

	'Ppal_Copiar.Visible=True
	'Ppal_Nuevo.Visible=True
	'Ppal_Editar.Visible=True
	'Ppal_Borrar.Visible=True
	'Sincronizar_pregunta.Visible=True
End Sub

Private Sub Sincronizar_pregunta_Click
	Dim Dialog As B4XDialog
	Dialog.Initialize(Root)
	Dialog.Title = "Extender pregunta"
	Dim rs As ResumableSub = Dialog.Show("Estás seguro que deseas copiar esta pregunta a los check list que ya están generados? No tiene vuelta a atrás","Si","","Cancelar")
	Wait For (rs) Complete (Result As Int)
	If Result = xui.DialogResponse_Positive Then
		ProgressDialogShow("Sincronizando datos")
		Dim x As String=Ppal.Id_Selec
		m = Lista.Get(Ppal.Lista_Preg.IndexOf(x))	'Datos de la pregunta original
		Dim Preg_Sincronizar As String = m.Get("Id")
		'Filtro todas las respuestas que tienen ese cuestionario
		Dim Consulta As String="Select * FROM " & Starter.BD_Check_Respuestas_Agrup  & " WHERE "
		Consulta= Consulta & " Obra='" & Ppal.Obra_Selec & "'"
		Consulta=Consulta & " and Seccion='" & Ppal.Sec_Selec & "'"
		'Consulta=Consulta & " and Tipo_Preg='" & Ppal.Tipo_Preg_Selec & "'"
		Consulta=Consulta & " ORDER BY Fecha DESC"
		Log(Consulta)
		'EjecutarConsulta(Consulta, Filtrar_Resp)

		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("https://dapesan.tk/Almacen.php", Consulta)
		Wait For (job) JobDone (job As HttpJob)
		If job.Success Then
			Dim jp As JSONParser
			jp.Initialize(job.GetString)
			Dim Lista_Resp As List = jp.NextArray
			Log("Response from server: " & job.GetString)
			Log("Numero de respuestas:" & Lista_Resp.Size)
			ProgressDialogShow("Descargando datos")
			For i = 0 To Lista_Resp.Size - 1
				Dim n As Map = Lista_Resp.Get(i)
				'Compruebo si en cada respuesta existe el número de pregunta que quiero insertar
				Consulta="Select * FROM " & Starter.BD_Check_Respuestas_Tabla & " WHERE "
				Consulta=Consulta & " Id_Pregunta='" & Preg_Sincronizar & "' and "
				Consulta=Consulta & " Id_Cuestionario='" & n.Get("Id_Cuestionario") & "'"
				Log(Consulta)
				Dim job As HttpJob
				job.Initialize("", Me)
				job.PostString("https://dapesan.tk/Almacen.php", Consulta)
				Wait For (job) JobDone (job As HttpJob)
				If job.Success Then
					Dim jp As JSONParser
					jp.Initialize(job.GetString)
					Dim Lista_Resp_Indiv As List = jp.NextArray
					Log("Response from server: " & job.GetString)
					If Lista_Resp_Indiv.Size=0 Then		'Si en ese cuestionario no está la pregunta la crea
						Dim Consulta As String="INSERT INTO " & Starter.BD_Check_Respuestas_Tabla & " (Fecha,Realizado_por,Id_Pregunta,Id_Cuestionario,Num_Fabric,Notas,Respuesta) VALUES "
						Consulta=Consulta & "('" & Ppal.Hoy & "','" & Ppal.Num_Usuario & "','" & Preg_Sincronizar & "'," & n.Get("Id_Cuestionario") & ",'" & n.Get("Num_Fabric") & "','','')"
						Log(Consulta)
						Dim job As HttpJob
						job.Initialize("", Me)
						job.PostString("https://dapesan.tk/Almacen.php", Consulta)
						Wait for (job) JobDone (job As HttpJob)
						If job.Success Then
							Log("Pregunta añadida")
						End If
						ProgressDialogHide
						job.Release
					Else
						Log("EL cuestionario " & n.Get("Id_Cuestionario") & " tiene la pregunta")
					End If

				End If
			Next
			ProgressDialogHide
		End If
		job.Release
	End If
End Sub
Private Sub LPR_ItemLongClick (Index As Int, Value As Object)
	LPR_ItemClick(Index,LPR)
	pop.OpenMenu2(Root,250dip)

End Sub
Private Sub pop_ItemClicked(Index As Int,Tag As Object)
	Log(Index)
	Log(Tag)
	If Tag="Añadir" Then Ppal_Nuevo_Click
	If Tag="Editar" Then Ppal_Editar_Click
	If Tag="Duplicar" Then Ppal_Copiar_Click
	If Tag="Borrar" Then Ppal_Borrar_Click
	If Tag="Sincronizar" Then Sincronizar_pregunta_Click
End Sub

Private Sub MenuPop_Config
	pop.Initialize(Root,Me,"pop")
	pop.ActivityHasActionBar = True
	pop.OrientationVertical = pop.OrientationVertical_BOTTOM
	pop.ItemLabelProperties.BackgroundColor = xui.Color_ARGB(152,0,0,0)'black
	pop.ItemBackgroundColor=xui.Color_White
	pop.ItemLabelProperties.TextColor=xui.Color_Black
	pop.DividerEnabled = True
	pop.DividerHeight = 1dip
	pop.DividerColor = xui.Color_Black
	pop.TitleLabelProperties.BackgroundColor = xui.Color_ARGB(255,3,155,229)
	pop.TitleLabelProperties.TextColor = xui.Color_White
	pop.AddTitle("Opciones",30dip)
	pop.MenuCornerRadius = 10dip
	pop.AddMenuItem("Nueva pregunta","Añadir")
	pop.AddMenuItem("Editar pregunta","Editar")
	pop.AddMenuItem("Duplicar pregunta","Duplicar")
	pop.AddMenuItem("Borrar pregunta","Borrar")
	pop.AddMenuItem("Copiar pregunta a cuestionarios","Sincronizar")
End Sub