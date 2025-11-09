B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=10.7
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private Precarga_Imagenes As B4XView
	Private Mostrar_Obras_Terminadas As B4XView
	Private Tamaño_Letra As Spinner
	Private Calidad_Fotos As B4XView
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.Loadlayout("Configuracion")
	B4XPages.SetTitle(Me,"Menu de configuración")
	
	Calidad_Fotos.Color = xui.Color_Transparent
	Tamaño_Letra.AddAll(Array As String("Pequeña","Normal","Grande"))
	Starter.SetButtonTintList(Precarga_Imagenes,Colors.Red, Colors.ARGB(255,59,108,166))
	Starter.SetButtonTintList(Mostrar_Obras_Terminadas,Colors.Red, Colors.ARGB(255,59,108,166))
	
	Precarga_Imagenes.Checked=Ppal.Precarga_Imagenes
	Mostrar_Obras_Terminadas.Checked=Ppal.Mostrar_Obras_Terminadas
	Tamaño_Letra.SelectedIndex=Ppal.Tamaño_Letra
	Calidad_Fotos.Text=Ppal.Calidad_Fotos
End Sub

Private Sub B4XPage_CloseRequest As ResumableSub
	Guardar
	Return True	'Return True to close, False to cancel
End Sub


Private Sub Guardar
	Ppal.kvs.Put("Precarga_Imagenes",Precarga_Imagenes.Checked)
	Ppal.kvs.Put("Mostrar_Obras_Terminadas",Mostrar_Obras_Terminadas.Checked)
	Ppal.kvs.Put("Tamaño_Letra",Tamaño_Letra.SelectedIndex)
	Ppal.kvs.Put("Calidad_Fotos",Calidad_Fotos.Text)
	
	Ppal.Precarga_Imagenes=Precarga_Imagenes.Checked
	Ppal.Mostrar_Obras_Terminadas=Mostrar_Obras_Terminadas.Checked
	Ppal.Tamaño_Letra=Tamaño_Letra.SelectedIndex
	Ppal.Calidad_Fotos=Calidad_Fotos.Text
End Sub
'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.