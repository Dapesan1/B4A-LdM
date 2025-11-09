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
'AS_TabMenuAdvanced - https://www.b4x.com/android/forum/threads/b4x-xui-as-tabmenuadvanced.140907/
Sub Class_Globals
	Private Root As B4XView
	Private xui As XUI
	Private pop As ASPopupMenu
	Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced
	'Private Provider As FileProvider
	Dim sf As StringFunctions
	Private Drawer As B4XDrawer
	'Private DrawerManager1 As DrawerManager
	Private HamburgerIcon As B4XBitmap
	'Public oauth2 As GoogleOAuth2
	'Private ClientId As String = "1037674332090-lrqd251of0ahqg5b1r8s4qlaohltupfh.apps.googleusercontent.com"
'	Dim p2 As Albaran_Seleccionados
'	Dim p3 As Detalle
'	Dim p4 As Check_Preguntas
'	Dim p5 As Detalle_Preguntas
'	Dim p6 As Configuracion
	
	'Dim sf As StringFunctions
	Dim phone As Phone
	Dim rp As RuntimePermissions
	

	Private Ppal_Num_Usuario As B4XView
	Dim LdM_Lineas_Ocultas As List
	'Paneles
	Private Panel_LdM As B4XView
	Private Panel_Albaran As B4XView
	'Filtro superior panel LdM
	Private Ppal_Obra As B4XView
	Private Ppal_Orden As Spinner
	Private Ppal_Categoria As AS_SelectionList
	Private Ppal_Destino As Spinner
	
	'Panel LdM
	Private LLdM As CustomListView
	Private LL_Id As B4XView
	Private LL_Clasif As B4XView
	Private LL_Comentarios As B4XView
	Private LL_Descripcion As B4XView
	Private LL_Medidas As B4XView
	Private LL_Obra As B4XView
	Private LL_Orden As B4XView
	Private LL_Panel As B4XView
	Private LL_Plano As B4XView
	Private LL_Pos As B4XView
	Private LL_Entregado As B4XView
	Private LL_Pendiente As B4XView
	Private LL_Total As B4XView
	'LLdM
	Dim LLdM_Lin_Selec As Int=0
	
	'Panel Albaran
	Private L_Albaran As CustomListView
	Private Ppal_LdM_Filtrar As Button
	Private LAlbaran_Id As B4XView
	Private Ppal_LdM_Selecionar As B4XView
	Private LAlbaran_Cantidad As B4XView
	Private LAlbaran_Clasif As B4XView
	Private LAlbaran_Comentarios As B4XView
	Private LAlbaran_Descripcion As B4XView
	Private LAlbaran_Obra As B4XView
	Private LAlbaran_Orden As B4XView
	Private LAlbaran_Plano As B4XView
	Private LAlbaran_LL_Entregado As B4XView
	Private LAlbaran_LL_Pendiente As B4XView
	Dim LAlbaran_Lin_Selec As Int=0
	'Menu lateral
	Private BtnSalir As B4XView




	Private Albaran_Guardar As Button
	Private Albaran_Destino As B4XView
	



	'Private LLdM_Cant0 As B4XView
	'Intro manual
	Private Manual_Obra As B4XView
	Private Manual_Cod_Pieza As B4XView
	Private Manual_Descripcion As B4XView
	'Private Manual_Medidas As B4XView
	Private Manual_Notas As B4XView
	Private Manual_Cantidad As B4XView
	Private Manual_Guardar As B4XView
	Private Panel_Manual As B4XView
	
	'Listado albaranes
	Private Listado_Filtrar_Destino As B4XView
	Private Listado_Filtrar_Obra As B4XView
	Private Listado_Filtrar As B4XView
	Private Panel_Lista_Albaranes As B4XView
	Private LAlbaran_Cabecera As CustomListView
	Private LAlbaran_Lineas As CustomListView
	'Panel cabecera albaran
	Private LAlbaran_Cab_Destino As B4XView
	Private LAlbaran_Cab_Num_Albaran As B4XView
	Private LAlbaran_Cab_Fecha As B4XView
	Private LAlbaran_Cab_Obra As B4XView
	Dim LAlbaran_Cabecera_Lin_Selec As Int=0
	
	'Panel lineas albaran
	Private LAlbaran_Lin_Cantidad As B4XView
	Private LAlbaran_Lin_Categoria As B4XView
	Private LAlbaran_Lin_Cod_Pieza As B4XView
	Private LAlbaran_Lin_Descripcion As B4XView
	Private Abrir_Plano As B4XView
	Private LL_Tiene_Plano As B4XView
	
	'Panel articulos
	Private LArticulos As CustomListView
	Private LArticulos_Añadir As B4XView
	Private LArticulos_Descripcion As B4XView
	Private LArticulos_Filtrar As B4XView
	Private Panel_Articulos As B4XView
	Private LArticulos_Referencia As B4XView
	Private LAlbaran_Categoria As Spinner
	Private LArticulos_Orden As Spinner
	Private Ppal_Cod_Pieza As B4XView
	Private Ppal_Descripcion As B4XView
	Private LL_Cant_Recibida As B4XView
	Private LL_Cant_Pendiente As B4XView
	Private LL_Cant_Un As B4XView
	Private Ppal_Observ As B4XView
	Private ChkObserv As AS_CheckboxAdvanced


	Private Ppal_Categ_Label As B4XView
	Private Ppal_Categoria As AS_SelectionList
	Private Panel_Ppal_Categoria As B4XView
	Private LL_Seleccionado As CheckBox
End Sub
Public Sub Initialize
	B4XPages.GetManager.LogEvents = True

End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'Provider.Initialize
	Drawer.Initialize(Me, "Drawer", Root, 250dip)
	Drawer.CenterPanel.LoadLayout("Menu_Ppal")
	Drawer.LeftPanel.LoadLayout("Menu_Lateral")
	HamburgerIcon = xui.LoadBitmapResize(File.DirAssets, "hamburger.png", 32dip, 32dip, True)
	B4XPages.SetTitle(Me,"Crear albarán")
	AS_TabMenuAdvanced1.AddTab("LdM",xui.LoadBitmap(File.DirAssets,"lista.png"),xui.LoadBitmap(File.DirAssets,"lista.png"))	
	AS_TabMenuAdvanced1.AddTab("Articulos",xui.LoadBitmap(File.DirAssets,"almacen.png"),xui.LoadBitmap(File.DirAssets,"almacen.png"))
	AS_TabMenuAdvanced1.AddTab("Manual",xui.LoadBitmap(File.DirAssets,"mano.png"),xui.LoadBitmap(File.DirAssets,"mano.png"))
	AS_TabMenuAdvanced1.AddTab("Albaran",xui.LoadBitmap(File.DirAssets,"lista_selec.png"),xui.LoadBitmap(File.DirAssets,"lista_selec.png"))
	AS_TabMenuAdvanced1.AddTab("Listado",xui.LoadBitmap(File.DirAssets,"Lista-Albaran.png"),xui.LoadBitmap(File.DirAssets,"Lista-Albaran.png"))
	AS_TabMenuAdvanced1.GetTab(3).xBadgeProperties.BackgroundColor=Colors.Red
	AS_TabMenuAdvanced1.Refresh

	'Sleep(3000)
	'AS_TabMenuAdvanced1.GetTab(2).xTab.BadgeValue = 5
	'AS_TabMenuAdvanced1.GetTab(3).xTab.Enabled = False
	'AS_TabMenuAdvanced1.Refresh
'	p2.Initialize
'	B4XPages.Addpage("Albaran_Seleccionados",p2)
'	p3.Initialize
	MenuPop_Config
	Ppal_Num_Usuario.Text=Ppal.Num_Usuario
	'Permisos
	'Starter.SetButtonTintList(LL_Seleccionado,Colors.Red, Colors.ARGB(255,59,108,166))
	LdM_Lineas_Ocultas.Initialize
	Inicializar_Textos
'	Ppal_Obra.Color=Colors.Transparent
'	Albaran_Destino.Color=Colors.Transparent
'	Manual_Obra.Color=Colors.Transparent
	Ppal_Categoria.ItemProperties.xFont=xui.CreateDefaultFont(12)
	Ppal_Categoria.ItemProperties.Height=100
	Dim categorias() As String = Array As String("EQ","CORT.ESP","PERFILTUBO","MECANIZADO","CONT.PARTS","COMERCIAL","ST","TORN","AISLAMIENT","GOMAS","MADERA","MARCAS","PINTURA")
	For i = 0 To categorias.Length - 1
		Ppal_Categoria.AddItem(categorias(i),Null, i + 1)
	Next

	'Ppal_Categ.Items=Array As String("CATEGORIA","EQ","CORT.ESP","PERFILTUBO","MECANIZADO","CONT.PARTS","COMERCIAL","ST","TORN","AISLAMIENT","GOMAS","MADERA","MARCAS","PINTURA")
	'Ppal_Categ.Selection=Array As String("CATEGORIA")
	Ppal_Orden.AddAll(Array As String("LDM","COD. PIEZA","DESCRIPCION","DESTINO","ESPESOR","MATERIAL"))
	'Ppal_Destino.AddAll(Array As String("DESTINO","MAIFERSA","IMEZA","GICAC","MASAL","GALVASA","CARRERAS","OTRO"))
	'Ppal_Categoria.AddAll(Array As String("CATEGORIA","EQ","CORT.ESP","PERFILTUBO","MECANIZADO","CONT.PARTS","COMERCIAL","ST","TORN","AISLAMIENT","GOMAS","MADERA","MARCAS","PINTURA"))
	Ppal_Orden.SelectedIndex=0

	rp.CheckAndRequest(rp.PERMISSION_WRITE_EXTERNAL_STORAGE) ' Implicit read capability if granted
	Wait For Activity_PermissionResult (Permission As String, Result As Boolean)
	If Not(rp.Check(rp.PERMISSION_CAMERA)) Then
		rp.CheckAndRequest(rp.PERMISSION_CAMERA)
		Wait For Activity_PermissionResult (Permission As String, Resultado As Boolean)
	End If
	
	'Borra los PDF que se han visto anteriormente
	Dim Lista As List
	Lista.Initialize
	Lista = File.ListFiles(Starter.Provider.SharedFolder)
	For i=Lista.Size-1 To 0 Step -1
		Log(Lista.Get(i))
		File.Delete(Starter.Provider.SharedFolder,Lista.Get(i))
	Next
	Log(File.ListFiles(Starter.Provider.SharedFolder).Size)


End Sub
Private Sub Inicializar_Textos
	Ppal_Obra.Color=Colors.Transparent
	Albaran_Destino.Color=Colors.Transparent
	Manual_Obra.Color=Colors.Transparent
	Manual_Cod_Pieza.Color=Colors.Transparent
	Manual_Descripcion.Color=Colors.Transparent
	Manual_Notas.Color=Colors.Transparent
	Manual_Cantidad.Color=Colors.Transparent
	Listado_Filtrar_Destino.Color=Colors.Transparent
	Listado_Filtrar_Obra.Color=Colors.Transparent
End Sub

Private Sub AS_TabMenuAdvanced1_TabClick (Index As Int)
	If Index=0 Then		'Tabla LdM
		Panel_Albaran.Visible=False
		Panel_Manual.Visible=False
		Panel_LdM.Visible=True
		Panel_Articulos.Visible=False
		Panel_Lista_Albaranes.Visible=False
	else if Index=1 Then	'Tabla artículos
		Panel_Albaran.Visible=False
		Panel_Manual.Visible=False
		Panel_LdM.Visible=False
		Panel_Articulos.Visible=True
		Panel_Lista_Albaranes.Visible=False
	else if Index=2 Then	'Introducción manual
		Panel_Albaran.Visible=False
		Panel_Manual.Visible=True
		Panel_Articulos.Visible=False
		Panel_LdM.Visible=False
		Panel_Lista_Albaranes.Visible=False
	else if Index=3 Then	'Tabla de lo seleccionado
		Panel_Albaran.Visible=True
		Panel_Manual.Visible=False
		Panel_Articulos.Visible=False
		Panel_LdM.Visible=False	
		Panel_Lista_Albaranes.Visible=False
		Panel_Articulos.Visible=False
		AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue=0
		AS_TabMenuAdvanced1.Refresh
	else if Index=4 Then	'Listado albaranes
		Panel_Albaran.Visible=False
		Panel_Manual.Visible=False
		Panel_Articulos.Visible=False
		Panel_LdM.Visible=False
		Panel_Lista_Albaranes.Visible=True
	End If
	Log("TabClick: " & Index)
End Sub

'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.

Private Sub B4XPage_Foreground
	'ToastMessageShow("Recuperando usuario",False)
	'oauth2.CallFromResume(B4XPages.GetNativeParent(Me).GetStartingIntent)
	Ppal.Num_Usuario=Ppal.kvs.Get("Num_Usuario")
	Ppal_Num_Usuario.Text=Ppal.kvs.Get("Num_Usuario")
End Sub
'DRAWER
Private Sub B4XPage_CloseRequest As ResumableSub
	'home button
	If Ppal.ActionBarHomeClicked Then
		Drawer.LeftOpen = Not(Drawer.LeftOpen)
		Return False
	End If
	'back key
	If Drawer.LeftOpen Then
		Drawer.LeftOpen = False
		Return False
	End If

	Return True
End Sub
Private Sub B4XPage_Appear

	Sleep(0)
	B4XPages.GetManager.ActionBar.RunMethod("setDisplayHomeAsUpEnabled", Array(True))
	Dim bd As BitmapDrawable
	bd.Initialize(HamburgerIcon)
	B4XPages.GetManager.ActionBar.RunMethod("setHomeAsUpIndicator", Array(bd))

End Sub
Private Sub B4XPage_Disappear

	B4XPages.GetManager.ActionBar.RunMethod("setHomeAsUpIndicator", Array(0))

End Sub
Private Sub B4XPage_Resize (Width As Int, Height As Int)
	Drawer.Resize(Width, Height)
End Sub



'LDM

Private Sub Filtrar_LdM
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	ProgressDialogShow("Procesando LdM...")
	Dim Consulta As String="Select * FROM " & Starter.HCon_LdM & " WHERE Obra<>'' "
	If Ppal_Obra.Text<>"" Then Consulta= Consulta & " and Obra='" & Ppal_Obra.Text & "'"
	'If Ppal_Categoria.SelectedIndex>0 Then Consulta=Consulta & " and Clasif='" & Ppal_Categoria.SelectedItem & "'"
'	If Ppal_Categ.SelectedStrings.Size > 0 Then
'		Dim items As List = Ppal_Categ.SelectedStrings
'		Consulta = Consulta & " and Clasif IN ("
'		For i = 0 To items.Size - 1
'			If i > 0 Then Consulta = Consulta & ","
'			Consulta = Consulta & "'" & items.Get(i) & "'"
'		Next   
'		Consulta = Consulta & ")"
'	End If

	If Ppal_Categoria.GetSelections.Size > 0 Then
		Consulta = Consulta & " and Clasif IN ("    
		Dim primero As Boolean = True
		For Each Item As Object In Ppal_Categoria.GetSelections
			If primero Then
				primero = False
			Else
				Consulta = Consulta & ","
			End If
			Consulta = Consulta & "'" & Item.As(AS_SelectionList_Item).Text & "'"
		Next   
		Consulta = Consulta & ")"
	End If
	If Ppal_Destino.SelectedIndex>0 Then Consulta=Consulta & " and Pos='" & Ppal_Destino.SelectedItem & "'"
	If Ppal_Cod_Pieza.Text<>"" Then Consulta=Consulta & " and Plano LIKE '%" & Ppal_Cod_Pieza.Text & "%'"
	If Ppal_Descripcion.Text<>"" Then Consulta=Consulta & " and (Denominacion LIKE '%" & Ppal_Descripcion.Text & "%' OR Denominacion2 LIKE '%" & Ppal_Descripcion.Text & "%')"
	If Ppal_Observ.Text<>"" Then Consulta=Consulta & " and (Comentarios LIKE '%" & Ppal_Observ.Text & "%' OR Ubicacion LIKE '%" & Ppal_Observ.Text & "%')"
	'If LLdM_Cant0.Checked=False Then Consulta=Consulta & " and Pendiente>0"
	If Ppal_Orden.SelectedItem="LDM" Then Consulta=Consulta & " ORDER BY Orden"
	If Ppal_Orden.SelectedItem="COD. PIEZA" Then Consulta=Consulta & " ORDER BY Plano"
	If Ppal_Orden.SelectedItem="DESCRIPCION" Then Consulta=Consulta & " ORDER BY Denominacion"
	If Ppal_Orden.SelectedItem="DESTINO" Then Consulta=Consulta & " ORDER BY Pos"
	If Ppal_Orden.SelectedItem="ESPESOR" Then Consulta=Consulta & " ORDER BY Esp"
	If Ppal_Orden.SelectedItem="MATERIAL" Then 	Consulta=Consulta & " ORDER BY Material"
	Log(Consulta)
	
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("equimodal.cloud/Almacen.php", Consulta)
	Wait For (job) JobDone (job As HttpJob)
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Dim Lista As List = jp.NextArray
		Log("Response from server: " & job.GetString)
		LLdM.Clear
		For i = 0 To Lista.Size - 1
			Dim m As Map = Lista.Get(i)
			Dim p As B4XView
			p=xui.CreatePanel("")
			If ChkObserv.Checked Then
				p.SetLayoutAnimated(0, 0, 0, LLdM.AsView.Width, 60dip)
				Else
				p.SetLayoutAnimated(0, 0, 0, LLdM.AsView.Width, 40dip)
			End If
			
			p.LoadLayout("LLdM_Panel.bal")

			If m.Get("Clasif")="ST" Or m.Get("Clasif")="CONTENEDOR" Then
				p.Color = Colors.RGB(109, 217, 255)
			Else IF m.Get("Cant_Pendiente")=Null Then
				p.Color = Colors.RGB(240, 240, 240)   'Gris
			Else
				Dim cantPendiente As Int = m.Get("Cant_Pendiente")
				Dim cantRecibida As Int = m.Get("Cant_Recibida")
				If cantPendiente = 0 Then
					p.Color = Colors.RGB(225, 255, 192)	'Verde
				Else If cantRecibida = 0 Then
					p.Color = Colors.RGB(255, 192, 192)	'Rojo
				Else If cantPendiente > 0 And cantRecibida > 0 Then
					p.Color = Colors.RGB(255, 255, 192)		'Amarillo
				End If
			End If
			LL_Id.text= m.Get("Id")
			LL_Obra.text= m.Get("Obra")
			LL_Clasif.text= m.Get("Clasif")
			LL_Plano.text= m.Get("Plano")
			LL_Orden.text= m.Get("Orden")
			LL_Descripcion.text= m.Get("Denominacion") & "-" & m.Get("Denominacion2") & "(" & m.Get("Esp") & "x" & m.Get("Ancho") & "x" & m.Get("Long") & ")"
			'If  m.Get("Denominacion2")<>Null Then LL_Descripcion.text= LL_Descripcion.text & "-" & m.Get("Denominacion2")
			'LL_Medidas.text= m.Get("Esp") & "x" & m.Get("Ancho") & "x" & m.Get("Long")
			If m.Get("Pos")<>Null Then LL_Pos.text= m.Get("Pos")
			If m.Get("Total")<>Null Then LL_Total.text= m.Get("Total")
			If m.Get("Cant_Un")<>Null Then LL_Cant_Un.text= m.Get("Cant_Un")
			If m.Get("Cant_Recibida")<>Null Then LL_Cant_Recibida.text= m.Get("Cant_Recibida")
			If m.Get("Cant_Pendiente")<>Null Then LL_Cant_Pendiente.text= m.Get("Cant_Pendiente")
'			If m.Get("Pendiente")<>Null Then
'				LL_Pendiente.text= m.Get("Pendiente")
'			Else
'				LL_Pendiente.text=LL_Total.Text
'			End If
			LL_Entregado.text= m.Get("Entregado")
			If m.Get("Entregado")>0 Then LL_Pendiente.TextColor=Colors.Blue

			LL_Comentarios.text= m.Get("Comentarios") & "-" & m.Get("Ubicacion")
			'If m.Get("Ubicacion")<>"null" Then LL_Comentarios.text= LL_Comentarios & "-" & m.Get("Ubicacion")
			If m.Get("Enlace")=Null Or m.Get("Enlace")<>"" Then
				LL_Tiene_Plano.Text=1
				LL_Tiene_Plano.Visible=True
			Else
				LL_Tiene_Plano.Text=0
				LL_Tiene_Plano.Visible=False
			End If
			LLdM.Add(p,m.Get("Id"))
			
		Next
	End If
	job.Release
	ProgressDialogHide
	'Oculto las lineas de las que hay albaran
	LLdM.AnimationDuration=0	'Hay que poner tiempo de animación 0 para que no de error al reducir el tamaño a 0
	For i=0 To LLdM.Size-1
		Dim pnl_LdM As B4XView = LLdM.GetPanel(i)
		If LdM_Lineas_Ocultas.IndexOf(pnl_LdM.GetView(0).GetView(9).text)>=0 Then		LLdM.ResizeItem(i,0)	'Oculto la linea si está en el listado de lineas ocultas
	Next
End Sub
Private Sub Ppal_Obra_TextChanged (Old As String, New As String)
	If New.Length>Old.Length Then
		If New.Length=2 Then
			Ppal_Obra.Text=Ppal_Obra.Text & "/"
			'Dim TextoObra As EditText=Ppal_Obra.TextField
			'TextoObra.SelectionStart=3
			Ppal_Obra.SelectionStart=3
		End If
	End If
	If New.Length>=7 Then		'Revisa todos los destinos de la obra y los rellena en el desplegable de destinos
		phone.HideKeyboard(B4XPages.GetNativeParent(Me))	
		Dim Consulta As String="Select * FROM " & Starter.BD_LdM & " WHERE Obra<>'' "
		If Ppal_Obra.Text<>"" Then Consulta= Consulta & " and Obra='" & Ppal_Obra.Text & "'"
		Consulta=Consulta & " ORDER BY Pos"
		Log(Consulta)
		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("equimodal.cloud/Almacen.php", Consulta)
		Wait For (job) JobDone (job As HttpJob)
		If job.Success Then
			Dim jp As JSONParser
			jp.Initialize(job.GetString)
			Dim Lista As List = jp.NextArray
			Log("Response from server: " & job.GetString)
			'LLdM.Clear
			Ppal_Destino.Clear
			Dim Ult_Destino As String=""
			Ppal_Destino.Add("DESTINO")
			'Ppal_Destino.AddAll(Array As String("DESTINO","MAIFERSA","IMEZA","GICAC","MASAL","GALVASA","CARRERAS","OTRO"))
			For i = 0 To Lista.Size - 1
				'Por cada cambio en el destino lo añado en el desplegable de destino
				Dim m As Map = Lista.Get(i)
				If Ult_Destino<>m.Get("Pos") Then
					If m.Get("Pos")<>"x" And m.Get("Pos")<>"non" Then Ppal_Destino.Add(m.Get("Pos"))
					Ult_Destino=m.Get("Pos")
				End If
			Next
			Ppal_Destino.SelectedIndex=0
		End If
	End If
End Sub
Private Sub Ppal_LdM_Filtrar_Click
	Filtrar_LdM
End Sub
Private Sub LLdM_ItemClick (Index As Int, Value As Object)
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	'Pone el color correcto en la linea que actualmente está seleccionada según su estado

	If LLdM_Lin_Selec >= 0 Then
		Dim p As B4XView = LLdM.GetPanel(LLdM_Lin_Selec)
		Dim Clasif As String = p.GetView(0).GetView(3).Text
		Dim CantPendiente As String = p.GetView(0).GetView(13).Text
		Dim CantRecibida As String = p.GetView(0).GetView(14).Text
		Log(CantRecibida & "-" & CantPendiente)
		If Clasif = "ST" Or Clasif = "CONTENEDOR" Then
			p.Color = Colors.RGB(109, 217, 255)
		Else If CantPendiente = "" Or CantPendiente = "null" Then
			p.Color = Colors.RGB(240, 240, 240)   'Gris
		Else
			Dim cantPend As Int = CantPendiente
			Dim cantRec As Int = CantRecibida
			
'			If CantRecibida <> "" And CantRecibida <> "null" Then
'				cantRec = CantRecibida
'			End If
        
			If cantPend = 0 Then
				p.Color = Colors.RGB(225, 255, 192)    'Verde
			Else If cantRec = 0 Then
				p.Color = Colors.RGB(255, 192, 192)    'Rojo (corregí el color)
			Else If cantPend > 0 And cantRec > 0 Then
				p.Color = Colors.RGB(255, 255, 192)    'Amarillo
			End If
		End If
	End If

	'Y pone de color la nueva selección
	LLdM_Lin_Selec = Index
	Dim pnl As B4XView = LLdM.GetPanel(Index)
	pnl.Color = Colors.ARGB(125, 161, 243, 255)
	Log(LLdM_Lin_Selec)
'	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
'	'Pone en blanco la linea que actualmente está seleccionada. SI esta en verde no cambia de color
'	
'	If LLdM_Lin_Selec >= 0 Then
'		Dim p As B4XView = LLdM.GetPanel(LLdM_Lin_Selec)
'		If p.GetView(0).GetView(3).Text="ST" Then 
'			p.Color = Colors.RGB(109, 217, 255)
'		Else
'			p.Color = Colors.White
'		End If
''		If p.Color <> Colors.RGB(109, 217, 255) Then
''			p.Color = Colors.White
''		End If
'		
'	End If
'	'Y pone de color la nueva selección
'	'If p.Color<>Colors.ARGB(166, 255,169,255) Then
'	LLdM_Lin_Selec=Index
'	Dim pnl As B4XView = LLdM.GetPanel(Index)
'	pnl.Color=Colors.ARGB(125, 161,243,255)
'	Log(LLdM_Lin_Selec)
'	'End If
End Sub
Private Sub Ppal_LdM_Selecionar_Click
	If LLdM_Lin_Selec>=0 Then	
		Dim pnl As B4XView = LLdM.GetPanel(LLdM_Lin_Selec)
		'If pnl.Color<>Colors.ARGB(255,166, 255,169)	 Then
		Private dialog As B4XDialog
		dialog.Initialize(B4XPages.GetNativeParent(Me))
		dialog.Title = "Cantidad"
		Dim input As B4XInputTemplate
		input.Initialize
		input.lblTitle.Text = "Indica la cantidad que vas a cargar"
		input.Text=pnl.GetView(0).GetView(5).text
		input.ConfigureForNumbers(False, False)
		input.TextField1.SetSelection(0,0)
		Wait For (dialog.ShowTemplate(input, "OK", "", "CANCEL")) Complete (Result As Int)
		If Result = xui.DialogResponse_Positive Then
			'Copia el registro seleccionado de LdM a Albaran
'			If input.Text>pnl.GetView(0).GetView(5).text Then
'				ToastMessageShow("La cantidad no puede ser mayor que la cantidad pendiente
'			End If
			Dim p As B4XView
			p=xui.CreatePanel("")
			p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.Width, 60dip)
			p.LoadLayout("LAlbaran_Panel.bal")
			p.Color=Colors.White
			
			LAlbaran_Id.Text=pnl.GetView(0).GetView(9).text
			LAlbaran_Descripcion.Text=pnl.GetView(0).GetView(1).text
			LAlbaran_Obra.Text=pnl.GetView(0).GetView(2).text
			LAlbaran_Clasif.Text=pnl.GetView(0).GetView(3).text
			LAlbaran_Plano.Text=pnl.GetView(0).GetView(4).text
			LAlbaran_Cantidad.Text=input.Text
			LAlbaran_Comentarios.Text=pnl.GetView(0).GetView(6).text
			LAlbaran_Orden.Text=pnl.GetView(0).GetView(7).text
			LAlbaran_LL_Entregado.Text=pnl.GetView(0).GetView(11).text
			LAlbaran_LL_Pendiente.Text=pnl.GetView(0).GetView(10).text
			L_Albaran.Add(p,LLdM_Lin_Selec)

			LdM_Lineas_Ocultas.Add(pnl.GetView(0).GetView(9).text)

			AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue = AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue+1
			AS_TabMenuAdvanced1.Refresh
			
			'No se puede ocultar el panel, solo se puede dar altura 0
			LLdM.AnimationDuration=0	'Hay que poner tiempo de animación 0 para que no de error al reducir el tamaño a 0
			LLdM.ResizeItem(LLdM_Lin_Selec,0)
			'LLdM.AnimationDuration=300
			'LLdM.RemoveAt(LLdM_Lin_Selec)
		End If
		'Else
		'	ToastMessageShow("Esta linea ya la tienes seleccionada",False)
		'	End If
		'Si se selecciona el código HH64 (bisagra) se añade en el albarán la varilla y la arandela
		If pnl.GetView(0).GetView(4).text="HH64" Then
			ToastMessageShow("Has seleccionado bisagras. Recuerda incluir el mismo número de varillas y de arandelas. Automáticamente se incluye en el albarán",True)
			'Mete el bulón
			p=xui.CreatePanel("")
			p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.Width, 60dip)
			p.LoadLayout("LAlbaran_Panel.bal")
			p.Color=Colors.White
			LAlbaran_Id.Text="0"
			LAlbaran_Descripcion.Text="Bulón bisagra 60 L=95"
			LAlbaran_Obra.Text=pnl.GetView(0).GetView(2).text
			LAlbaran_Clasif.Text="CONT.PARTS"
			LAlbaran_Plano.Text="TINOXØ12L6000"
			LAlbaran_Cantidad.Text=input.Text
			LAlbaran_Comentarios.Text=""
			LAlbaran_Orden.Text=""
			LAlbaran_LL_Entregado.Text=0
			LAlbaran_LL_Pendiente.Text=0
			L_Albaran.Add(p,LLdM_Lin_Selec)
			'Y la arandela
			p=xui.CreatePanel("")
			p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.Width, 60dip)
			p.LoadLayout("LAlbaran_Panel.bal")
			p.Color=Colors.White
			LAlbaran_Id.Text="0"
			LAlbaran_Descripcion.Text="Arandela de bisagra china"
			LAlbaran_Obra.Text=pnl.GetView(0).GetView(2).text
			LAlbaran_Clasif.Text="CONT.PARTS"
			LAlbaran_Plano.Text="ARANDELA_BISAGRA"
			LAlbaran_Cantidad.Text=input.Text
			LAlbaran_Comentarios.Text=""
			LAlbaran_Orden.Text=""
			LAlbaran_LL_Entregado.Text=0
			LAlbaran_LL_Pendiente.Text=0
			L_Albaran.Add(p,LLdM_Lin_Selec)
			AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue = AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue+2
			AS_TabMenuAdvanced1.Refresh
		End If
		
				
		
	End If
End Sub


'MENU LATERAL
Private Sub BtnSalir_Click
	B4XPages.GetNativeParent(Me).Finish
End Sub











'ALBARAN
Private Sub L_Albaran_ItemClick (Index As Int, Value As Object)
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	'Pone en blanco la linea que actualmente está seleccionada
	If LAlbaran_Lin_Selec >= 0 Then
		Dim p As B4XView = L_Albaran.GetPanel(LAlbaran_Lin_Selec)
		p.Color = Colors.White
		
	End If
	'Y pone de color la nueva selección
	LAlbaran_Lin_Selec=Index
	Dim pnl As B4XView = L_Albaran.GetPanel(Index)
	pnl.Color=Colors.ARGB(125, 161,243,255)
	Log(LAlbaran_Lin_Selec)
	'El comentario lo copia abajo para que sea editable
End Sub





Private Sub Albaran_Guardar_Click
	If Albaran_Destino.Text<>"" Then
			DateTime.DateFormat="yyyy-MM-dd hh:mm:ss"
			Dim Hoy As String =DateTime.Date(DateTime.Now)
			'Busco el siguiente num de albarán
		Dim Consulta As String="SELECT MAX(Num_Mov) As MAXMov FROM " & Starter.BD_Movs_Cabecera
		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("equimodal.cloud/Almacen.php", Consulta)
		Wait For (job) JobDone (job As HttpJob)
		If job.Success Then
			Dim parser As JSONParser
			parser.Initialize(job.GetString)
			Log("Response from server: " & job.GetString)
			Dim Lista_Albaran As List
			Lista_Albaran.Initialize
			Lista_Albaran = parser.NextArray
			Dim m As Map = Lista_Albaran.Get(0)
			Dim Num_Albaran As Int=m.Get("MAXMov")+1
		End If
		'Meto la cabecera
		Dim pnl As B4XView = L_Albaran.GetPanel(0)
		Dim Consulta As String="INSERT INTO " & Starter.BD_Movs_Cabecera & " (Num_Mov,Obra, Tipo,Destino,Fecha,Entregado_por,Entregado_Nombre,Nota_Cabecera) VALUES "
		Consulta=Consulta & "(" & Num_Albaran & ",'" & pnl.GetView(0).GetView(1).Text & "','Salida','" &  Albaran_Destino.Text & "','" & Hoy & "','" & Ppal_Num_Usuario.Text & "','','')"
		Log(Consulta)
		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("equimodal.cloud/Almacen.php", Consulta)
		Wait For (job) JobDone(job As HttpJob)
		If job.Success Then
			Log("Insertar cabecera correcto")
		Else
			Log("Insertar cabecera fallido")
		End If
		job.Release
		'Consulta=Consulta  & pnl.GetView(0).GetView(2).Text & "','" & pnl.GetView(0).GetView(3).Text & "','" & pnl.GetView(0).GetView(0).Text & "'," & pnl.GetView(0).GetView(4).Text & ",'" & pnl.GetView(0).GetView(5).Text & "','','')"
		'Meto cada linea en la tabla de albaranes
		For i=0 To L_Albaran.Size-1
			pnl= L_Albaran.GetPanel(i)
			 Consulta ="INSERT INTO " & Starter.BD_Movs_Lineas & " (Num_Mov, Linea_LdM,Linea_Mov,Categoria,Referencia,Descripcion,Cantidad,Nota_Linea,Imagen1,Imagen2) VALUES "
			Consulta=Consulta & "(" & Num_Albaran & ",'"  & pnl.GetView(0).GetView(7).Text & "'," & i & ",'"  
			Consulta=Consulta  & pnl.GetView(0).GetView(2).Text & "','" & pnl.GetView(0).GetView(3).Text & "','" & pnl.GetView(0).GetView(0).Text & "'," & pnl.GetView(0).GetView(4).Text & ",'" & pnl.GetView(0).GetView(5).Text & "','','')"
			Log(Consulta)
			Dim job As HttpJob
			job.Initialize("", Me)
			job.PostString("equimodal.cloud/Almacen.php", Consulta)
			Wait For (job) JobDone(job As HttpJob)
			If job.Success Then
				Log("Insertar linea correcto")
			Else
				Log("Insertar linea fallido")
			End If
			job.Release
			
			'Descuento la cantidad si el dato proviene de una LdM
			If pnl.GetView(0).GetView(7).Text>0 Then		'El Id es 0 en las lineas manuales
				Log("Actualizando cantidad de la LdM")
				Dim Entrega As Int=0
				If pnl.GetView(0).GetView(4).Text<>Null Then Entrega=pnl.GetView(0).GetView(4).Text
				Log(Entrega)
				Dim Entregado_Final As Int=0
				If pnl.GetView(0).GetView(9).Text<>Null Then Entregado_Final= pnl.GetView(0).GetView(9).Text
				Log(Entregado_Final)
				Entregado_Final= Entregado_Final+Entrega		'Entregados anteriores+entregado ahora

				Dim Pendiente_Final As Int=0
				If pnl.GetView(0).GetView(8).Text <>Null Then Pendiente_Final=pnl.GetView(0).GetView(8).Text
				Pendiente_Final=Pendiente_Final-Entrega		'Pendiente anterior - entregado ahora
				Log(Pendiente_Final)
				Consulta="UPDATE " & Starter.BD_LdM & " SET Entregado=" & Entregado_Final & ",Pendiente=" & Pendiente_Final & " WHERE Id=" & pnl.GetView(0).GetView(7).Text
				Log(Consulta)

				Dim job As HttpJob
				job.Initialize("", Me)
				job.PostString("equimodal.cloud/Almacen.php", Consulta)
				Wait For (job) JobDone(job As HttpJob)
				If job.Success Then
					Log("Editar cantidad correcto")
				Else
					Log("Editar cantidad fallido")
				End If
				job.Release
			End If
		Next
		Albaran_Borrar
		ToastMessageShow("Albaran introducido con éxito. Ya puedes ir a un ordenador a imprimirlo",True)
	Else
			ToastMessageShow("Debes indicar un destino antes de seguir",False)
	End If
End Sub



Private Sub Ppal_Destino_ItemClick (Position As Int, Value As Object)
	If Ppal_Destino.SelectedIndex>0 Then
		Albaran_Destino.Text=Ppal_Destino.SelectedItem		
	End If
End Sub

Private Sub L_Albaran_ItemLongClick (Index As Int, Value As Object)
	L_Albaran_ItemClick(Index,L_Albaran)
	pop.OpenMenu2(Root,250dip)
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
	pop.AddMenuItem("Cambiar la cantidad","Cantidad")
	pop.AddMenuItem("Cambiar observaciones","Observaciones")
	pop.AddMenuItem("Eliminar linea","Eliminar_Lin")
	pop.AddMenuItem("Eliminar albaran","Eliminar_Alb")
End Sub
Private Sub pop_ItemClicked(Index As Int,Tag As Object)
	Log(Index)
	Log(Tag)
	If Tag="Cantidad" Then Albaran_Editar
	If Tag="Observaciones" Then Albaran_Comentarios
	If Tag="Eliminar_Lin" Then Albaran_Borrar_Linea
	If Tag="Eliminar_Alb" Then Albaran_Borrar
End Sub
Private Sub Albaran_Editar
	If LAlbaran_Lin_Selec>=0 Then
		Private dialog As B4XDialog
		dialog.Initialize(B4XPages.GetNativeParent(Me))
		dialog.Title = "Cantidad"
		Dim input As B4XInputTemplate
		input.Initialize
		input.lblTitle.Text = "Indica la nueva cantidad"
		'input.ConfigureForNumbers(False, True)
		Wait For (dialog.ShowTemplate(input, "OK", "", "CANCEL")) Complete (Result As Int)
		If Result = xui.DialogResponse_Positive Then
			ToastMessageShow(input.Text,False)
			If IsNumber(input.Text)=True Then
			
				Dim pnl As B4XView = L_Albaran.GetPanel(LAlbaran_Lin_Selec)
				pnl.GetView(0).GetView(4).Text = input.Text
			Else
				ToastMessageShow("El valor que has metido no es númerico. No modifico nada",False)
			End If
		End If
	End If
End Sub
Private Sub Albaran_Comentarios
	Dim pnl As B4XView = L_Albaran.GetPanel(LAlbaran_Lin_Selec)
	'If pnl.Color<>Colors.ARGB(255,166, 255,169)	 Then
	Private dialog As B4XDialog
	dialog.Initialize(B4XPages.GetNativeParent(Me))
	dialog.Title = "Cantidad"
	Dim input As B4XInputTemplate
	input.Initialize
	input.lblTitle.Text = "Indica la nueva nota"
	input.Text=pnl.GetView(0).GetView(5).text
	Wait For (dialog.ShowTemplate(input, "OK", "", "CANCEL")) Complete (Result As Int)
	If Result = xui.DialogResponse_Positive Then
		pnl.GetView(0).GetView(5).text=input.text
	End If
End Sub
Private Sub Albaran_Borrar_Linea
	'Hace visible la linea de la tabla de la LdM

	
	'Busco el Id de la LdM
	Dim pnl_Albaran As B4XView = L_Albaran.GetPanel(LAlbaran_Lin_Selec)
	For i=0 To LLdM.Size-1
		Dim pnl_LdM As B4XView = LLdM.GetPanel(i)
		If pnl_LdM.GetView(0).GetView(9).text=pnl_Albaran.GetView(0).GetView(7).text Then		'Compara el campo Id
			LLdM_Lin_Selec=i
		End If
	Next
	If LLdM_Lin_Selec>=0 Then
		LLdM.AnimationDuration=0	'Hay que poner tiempo de animación 0 para que no de error al reducir el tamaño a 0
		LLdM.ResizeItem(LLdM_Lin_Selec,80dip)
	End If
	'Elimino la linea del albarán
	L_Albaran.RemoveAt(LAlbaran_Lin_Selec)
ToastMessageShow("Linea eliminada",False)
End Sub
Private Sub Albaran_Borrar
	L_Albaran.Clear
	Albaran_Destino.Text=""
	LLdM.Clear
	LdM_Lineas_Ocultas.Clear
	
End Sub
'Parte manual
Private Sub Manual_Obra_TextChanged (Old As String, New As String)
	If New.Length>Old.Length Then
		If New.Length=2 Then
			Manual_Obra.Text=Ppal_Obra.Text & "/"
			Manual_Obra.SelectionStart=3
		End If
	End If
End Sub
Private Sub Manual_Guardar_Click
	If Manual_Descripcion.text<>"" And IsNumber(Manual_Cantidad.text) Then
		Dim p As B4XView
		p=xui.CreatePanel("")
		p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.Width, 60dip)
		p.LoadLayout("LAlbaran_Panel.bal")
		p.Color=Colors.White

		LAlbaran_Id.Text=0
		LAlbaran_Descripcion.Text=Manual_Descripcion.text
		LAlbaran_Obra.Text=Ppal_Obra.text
		LAlbaran_Plano.Text=Manual_Cod_Pieza.text
		LAlbaran_Cantidad.Text=Manual_Cantidad.Text
		LAlbaran_Comentarios.Text=Manual_Notas.text
		L_Albaran.Add(p,"")

		AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue = AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue+1
		AS_TabMenuAdvanced1.Refresh
		Else
		ToastMessageShow("Descripción debe estar rellenado y cantidad debe ser un número",False)
	End If


End Sub

Private Sub Listado_Filtrar_Click
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	
	Dim Consulta As String="Select * FROM " & Starter.BD_Movs_Cabecera & " WHERE Obra<>'' "
	If Listado_Filtrar_Obra.Text<>"" Then Consulta= Consulta & " and Obra='" & Listado_Filtrar_Obra.Text & "'"
	If Listado_Filtrar_Destino.Text<>"" Then Consulta= Consulta & " and Destino like '%" & Listado_Filtrar_Destino.Text & "%'"
	Consulta=Consulta & " ORDER BY Fecha DESC"

	Log(Consulta)
	
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("equimodal.cloud/Almacen.php", Consulta)
	Wait For (job) JobDone (job As HttpJob)
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Dim Lista As List = jp.NextArray
		Log("Response from server: " & job.GetString)
		LAlbaran_Cabecera.Clear
		For i = 0 To Lista.Size - 1
			Dim m As Map = Lista.Get(i)
			Dim p As B4XView
			p=xui.CreatePanel("")
			p.SetLayoutAnimated(0, 0, 0, LAlbaran_Cabecera.AsView.Width, 26dip)
			p.LoadLayout("LAlbaran_Cabecera_Panel.bal")
			p.Color=Colors.White
			
			Dim Fech As Long
			DateTime.DateFormat="yyyy-MM-dd HH:mm:ss"
			If m.Get("Fecha")<>"" Then Fech=DateTime.DateParse(m.Get("Fecha"))
			DateTime.DateFormat="dd/MM/yyyy HH:mm:ss"
			LAlbaran_Cab_Fecha.Text= DateTime.Date(Fech)
			LAlbaran_Cab_Obra.text= m.Get("Obra")
			LAlbaran_Cab_Destino.text= m.Get("Destino")
			LAlbaran_Cab_Num_Albaran.text= m.Get("Num_Mov")
			LAlbaran_Cabecera.Add(p,m.Get("Num_Mov"))
			
		Next
	End If
	job.Release
End Sub

Private Sub LAlbaran_Cabecera_ItemClick (Index As Int, Value As Object)
	phone.HideKeyboard(B4XPages.GetNativeParent(Me))
	'Pone en blanco la linea que actualmente está seleccionada. SI esta en verde no cambia de color
	If LAlbaran_Cabecera_Lin_Selec >= 0 Then
		Dim p As B4XView = LAlbaran_Cabecera.GetPanel(LAlbaran_Cabecera_Lin_Selec)
		p.Color = Colors.White	
	End If
	'Y pone de color la nueva selección
	'If p.Color<>Colors.ARGB(166, 255,169,255) Then
	LAlbaran_Cabecera_Lin_Selec=Index
	Dim pnl As B4XView = LAlbaran_Cabecera.GetPanel(Index)
	pnl.Color=Colors.ARGB(125, 161,243,255)
	Log(LAlbaran_Cabecera_Lin_Selec)
	
	Dim Consulta As String="Select * FROM " & Starter.BD_Movs_Lineas & " WHERE Num_Mov= " & pnl.GetView(0).GetView(3).text
	'Consulta=Consulta & " ORDER BY Fecha DESC"

	Log(Consulta)
	
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("equimodal.cloud/Almacen.php", Consulta)
	Wait For (job) JobDone (job As HttpJob)
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Dim Lista As List = jp.NextArray
		Log("Response from server: " & job.GetString)
		LAlbaran_Lineas.Clear
		For i = 0 To Lista.Size - 1
			Dim m As Map = Lista.Get(i)
			Dim p As B4XView
			p=xui.CreatePanel("")
			p.SetLayoutAnimated(0, 0, 0, LAlbaran_Lineas.AsView.Width, 26dip)
			p.LoadLayout("LAlbaran_Lineas_Panel.bal")
			p.Color=Colors.White
			
			LAlbaran_Lin_Cod_Pieza.Text= m.Get("Referencia")
			LAlbaran_Lin_Descripcion.text= m.Get("Descripcion")
			LAlbaran_Cab_Destino.text= m.Get("Destino")
			LAlbaran_Lin_Cantidad.text= m.Get("Cantidad")
			LAlbaran_Lineas.Add(p,m.Get("Cod_Pieza"))
			
			
			
		Next
	End If
	job.Release
End Sub

Private Sub Abrir_Plano_Click
	If LLdM_Lin_Selec>=0 Then
		Dim pnl As B4XView = LLdM.GetPanel(LLdM_Lin_Selec)
		If pnl.GetView(0).GetView(12).text=1 Then	'Este campo es 1 si tiene un plano asociado y cero si está en blanco el campo enlace
			Dim Fichero_A_Buscar As String		'Los planos tienen la estructura Referencia_Descripcion completa
			Fichero_A_Buscar=pnl.GetView(0).GetView(4).text  & ".PDF"	'& "_" & pnl.GetView(0).GetView(1).text
			'Dim Fichero_A_Usar As String=pnl.GetView(0).GetView(4).text  & ".PDF"
			Log(Fichero_A_Buscar)
			If File.Exists(Starter.Provider.SharedFolder, Fichero_A_Buscar)=False Then	'Si ya se ha descargado el fichero no se vuelve a descargar
				ProgressDialogShow("Descargando plano")
				'ftp.DownloadFile(Starter.ftp_Ruta_Respuestas & m.Get("Imagen1Resp"), False, File.DirDefaultExternal, m.Get("Imagen1Resp"))
				Starter.ftp.Initialize("ftp", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
				Starter.ftp.PassiveMode=True
				Log(Starter.ftp_Ruta_Planos & Ppal_Obra.Text.Replace("/", "-") & "/" & Fichero_A_Buscar & " ----" & Starter.Provider.SharedFolder & Fichero_A_Buscar)
				Starter.ftp.DownloadFile(Starter.ftp_Ruta_Planos & Ppal_Obra.Text.Replace("/", "-") & "/" & Fichero_A_Buscar, False, Starter.Provider.SharedFolder, Fichero_A_Buscar)
				Wait for ftp_DownloadCompleted(ServerPath As String, Success As Boolean)
				If Success=True Then
					Dim in As Intent
					in.Initialize(in.ACTION_VIEW, "")
					Starter.Provider.SetFileUriAsIntentData(in, Fichero_A_Buscar)
					'Type must be set after calling SetFileUriAsIntentData
					in.SetType("application/pdf")
					StartActivity(in)
				Else
					ToastMessageShow("No encuentro el plano en el servidor: " & Starter.ftp_Ruta_Planos & Ppal_Obra.Text.Replace("/", "-") & "/" & Fichero_A_Buscar,False)
					Log("No encuentro el plano en el servidor: " & Starter.ftp_Ruta_Planos & Ppal_Obra.Text.Replace("/", "-") & "/" & Fichero_A_Buscar)
				End If
			Else
				Log("El plano ya está descargado")
				Dim in As Intent
				in.Initialize(in.ACTION_VIEW, "")
				Starter.Provider.SetFileUriAsIntentData(in, Fichero_A_Buscar)
				'Type must be set after calling SetFileUriAsIntentData
				in.SetType("application/pdf")
				StartActivity(in)
			End If

		End If
		
	End If
End Sub

Sub FTP_UploadCompleted (ServerPath As String, Success As Boolean)
	Log(ServerPath & ", Success=" & Success)
	If Success = False Then
		ToastMessageShow("No se ha transferido la imagen. Ha habido un problema:" & LastException.Message,True)
	Else
		ToastMessageShow("Fichero transferido con éxito:" & ServerPath,True)
	End If
	ProgressDialogHide
End Sub
Sub ftp_DownloadProgress (ServerPath As String, TotalDownloaded As Long, Total As Long)
	Dim s As String
	s = "Downloaded " & Round(TotalDownloaded / 1000) & "KB"
	If Total > 0 Then s = s & " out of " & Round(Total / 1000) & "KB"
	Log(s)
End Sub
Sub ftp_DownloadCompleted (ServerPath As String, Success As Boolean) 'As Boolean
	Log(ServerPath & ", Success=" & Success)
	If Success = False Then Log(LastException.Message)
	'Return True
End Sub
Sub FTP_DeleteCompleted (ServerPath As String, Success As Boolean)
	Log("Borrado terminado")
End Sub





Private Sub LLdM_ItemLongClick (Index As Int, Value As Object)
	
End Sub

Private Sub Ppal_Categ_Label_Click
	Panel_Ppal_Categoria.BringToFront
	Panel_Ppal_Categoria.Visible=True
End Sub

Private Sub Panel_Ppal_Categoria_Click
	Panel_Ppal_Categoria.Visible=False
End Sub

Private Sub Ppal_Enviar_Click
	Dim resultado As String = ""
	Dim ListaRutas As List
	ListaRutas.Initialize
	For i = 0 To LLdM.Size - 1
		Dim pnl As B4XView = LLdM.GetPanel(i)
		Dim LL_Selec As Boolean = pnl.GetView(0).GetView(16).Checked
		Dim Plano As String =  pnl.GetView(0).GetView(4).Text
		Dim Descripcion As String =  pnl.GetView(0).GetView(1).Text
		Dim Tiene_Plano As Boolean =pnl.GetView(0).GetView(12).Visible
		If LL_Selec Then
			resultado = resultado & Plano & " - " & Descripcion & CRLF
			Dim Fichero As String = pnl.GetView(0).GetView(4).Text & ".PDF"
			'Dim RutaLocal As String = File.Combine(Starter.Provider.SharedFolder, Fichero)
			' Si no está descargado, lo bajamos
			If File.Exists(Starter.Provider.SharedFolder, Fichero) = False And Tiene_Plano=True Then
				Starter.ftp.Initialize("ftp", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
				Starter.ftp.PassiveMode = True
				Dim RutaRemota As String = Starter.ftp_Ruta_Planos & Ppal_Obra.Text.Replace("/", "-") & "/" & Fichero
				ProgressDialogShow("Descargando " & Fichero)
				Starter.ftp.DownloadFile(RutaRemota, False, Starter.Provider.SharedFolder, Fichero)
				Wait For ftp_DownloadCompleted(ServerPath As String, Success As Boolean)
				ProgressDialogHide
				If Success = False Then
					ToastMessageShow("Error descargando " & Fichero, False)
					Continue
				End If
				ListaRutas.Add(Fichero)
			End If
'			'ListaRutas.Add(RutaLocal)
			
		End If
'	
	Next
	Log(resultado)
'
'	Dim in As Intent
'	in.Initialize(in.ACTION_SEND, "")
'	in.SetType("text/plain")
'	in.PutExtra("android.intent.extra.TEXT", resultado)
'	in.SetPackage("com.whatsapp")
'	StartActivity(in)
'	
'	
'	If ListaRutas.Size = 1 Then
'		' Un solo archivo
''		in.Initialize(in.ACTION_SEND, "")
''		in.SetType("application/pdf")
''		in.SetPackage("com.whatsapp")
''		Log(ListaRutas.Get(0))
''		Starter.Provider.SetFileUriAsIntentData(in, ListaRutas.Get(0))
''		in.PutExtra("android.intent.extra.TEXT", "Plano seleccionado")
''		in.Flags = Bit.Or(in.Flags, 1) ' FLAG_GRANT_READ_URI_PERMISSION
''		StartActivity(in)
'        
'		Dim RutaLocal As String = ListaRutas.Get(0) ' Ruta del PDF
'    
'		Dim in1 As Intent
'		in1.Initialize(in.ACTION_SEND, "")
'		in1.SetType("application/pdf")
'		in1.SetPackage("com.whatsapp")   
'		Dim uri As JavaObject = Starter.Provider.GetFileUri(RutaLocal)
'		in1.PutExtra("android.intent.extra.STREAM", uri)
'		in1.PutExtra("android.intent.extra.TEXT", "Plano seleccionado")
'		in1.Flags = Bit.Or(in1.Flags, 1) ' FLAG_GRANT_READ_URI_PERMISSION
'		StartActivity(in1)
''		in.Initialize(in.ACTION_VIEW, "")
''		Starter.Provider.SetFileUriAsIntentData(in, ListaRutas.Get(0))
''		'Type must be set after calling SetFileUriAsIntentData
''		in.SetType("application/pdf")
''		StartActivity(in)
'	Else
''		' Varios archivos
''		in.Initialize(in.ACTION_SEND_MULTIPLE, "")
''		in.SetType("application/pdf")
''		in.SetPackage("com.whatsapp")
''
''		Dim uris As JavaObject
''		uris.InitializeNewInstance("java.util.ArrayList", Null)
''		For Each Ruta As String In ListaRutas
''			Dim jo As JavaObject = Starter.Provider.GetFileUri(Ruta)
''			uris.RunMethod("add", Array(jo))
''		Next
''        
''		in.PutExtra("android.intent.extra.STREAM", uris)
''		in.PutExtra("android.intent.extra.TEXT", "Planos seleccionados")
''		in.Flags = Bit.Or(in.Flags, 1) ' FLAG_GRANT_READ_URI_PERMISSION
''		StartActivity(in)
		
		Dim msg As MailCreator
		msg.Initialize
		msg.HtmlBody = True
		Dim Asunto As String = LL_Obra.Text & " - Necesito material"

		msg.Subject = Asunto
		'msg.Body = resultado
		msg.ToList.Add("d.perez@equimodal.com")

'			For Each Ruta As String In ListaRutas
'				Dim jo As JavaObject = Starter.Provider.GetFileUri(Ruta)
'				Log(Ruta)
'				msg.Attachments.Add(jo)
'			Next
			


'		Dim Id As InputDialog
'		Dim Resp As String=Id.Show("Indica el email al que quieres enviar el mensaje","Correo manual","OK","Cancelar","",Null)
'		Dim email_adicional As String=Id.Input.Replace(" ","")
'		If Resp=-1 Then msg.ToList.Add(email_adicional)


		Log(msg)
		Starter.Send(msg)


End Sub
