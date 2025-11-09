B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=11.5
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced
	Private DrawerManager1 As DrawerManager
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	DrawerManager1.Initialize(Me, "Drawer", Root, 250dip)
	DrawerManager1.Drawer.CenterPanel.LoadLayout("Albaran")
	DrawerManager1.Drawer.LeftPanel.LoadLayout("Menu_Lateral")
	B4XPages.SetTitle(Me,"Crear albarán")
	AS_TabMenuAdvanced1.AddTab("LdM",xui.LoadBitmap(File.DirAssets,"lista.png"),xui.LoadBitmap(File.DirAssets,"lista.png"))
	AS_TabMenuAdvanced1.AddTab("Articulos",xui.LoadBitmap(File.DirAssets,"almacen.png"),xui.LoadBitmap(File.DirAssets,"almacen.png"))
	AS_TabMenuAdvanced1.AddTab("Seleccionado",xui.LoadBitmap(File.DirAssets,"mano.png"),xui.LoadBitmap(File.DirAssets,"mano.png"))
	AS_TabMenuAdvanced1.AddTab("Seleccionado",xui.LoadBitmap(File.DirAssets,"lista_selec.png"),xui.LoadBitmap(File.DirAssets,"lista_selec.png"))
	AS_TabMenuAdvanced1.Refresh
End Sub
Private Sub AS_TabMenuAdvanced1_TabClick (Index As Int)
	If Index=0 Then		'Tabla LdM
		B4XPages.ShowPage("MainPage")
	else if Index=1 Then	'Tabla artículos
			
			
	else if Index=2 Then	'Introducción manual
				
	else if Index=3 Then	'Tabla de lo seleccionado
		B4XPages.ShowPage("Albaran_Seleccionados")
				
				
	End If
	Log("TabClick: " & Index)
End Sub
Private Sub B4XPage_CloseRequest As ResumableSub
	Return DrawerManager1.B4XPageCloseRequest
End Sub
Private Sub B4XPage_Appear
	DrawerManager1.B4XPageAppear
End Sub
Private Sub B4XPage_Disappear
	DrawerManager1.B4XPageDisappear
End Sub

Private Sub B4XPage_Resize (Width As Int, Height As Int)
	DrawerManager1.Drawer.Resize(Width, Height)
End Sub
'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.