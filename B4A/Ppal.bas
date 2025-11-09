B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Activity
Version=10.7
@EndOfDesignText@
#Region  Activity Attributes 
	#FullScreen: True
	#IncludeTitle: True
#End Region

Sub Process_Globals
	'These global variables will be declared once when the application starts.
	'These variables can be accessed from all modules.
	Private xui As XUI
	Dim kvs As KeyValueStore
	Public ActionBarHomeClicked As Boolean


	Dim Num_Usuario As String
	Dim Nombre_Usuario As String
	DateTime.DateFormat="yyyy-MM-dd"
	Dim Hoy As String =DateTime.Date(DateTime.Now)
	
	Dim AsTab_A_Marcar As Int=0
End Sub

Sub Globals
	'These global variables will be redeclared each time the activity is created.
	'These variables can only be accessed from this module.
	'Private Drawer As B4XDrawer
	'Private HamburgerIcon As B4XBitmap
	
End Sub

Sub Activity_Create(FirstTime As Boolean)
	'Do not forget to load the layout file created with the visual designer. For example:
	'Activity.LoadLayout("Layout1")
'	Drawer.Initialize(Me, "Drawer", Activity, 250dip)
'	Drawer.CenterPanel.LoadLayout("Menu_Ppal")
'	Drawer.LeftPanel.LoadLayout("Menu_Lateral")
'	HamburgerIcon = xui.LoadBitmapResize(File.DirAssets, "hamburger.png", 32dip, 32dip, True)
	
'	Sleep(0)
'	B4XPages.GetManager.ActionBar.RunMethod("setDisplayHomeAsUpEnabled", Array(True))
'	Dim bd As BitmapDrawable
'	bd.Initialize(HamburgerIcon)
'	B4XPages.GetManager.ActionBar.RunMethod("setHomeAsUpIndicator", Array(bd))
	
	Dim pm As B4XPagesManager
	pm.Initialize(Activity)
	kvs.Initialize(xui.DefaultFolder, "kvs.dat")
	

End Sub



#Region Delegates

Sub Activity_ActionBarHomeClick
	ActionBarHomeClicked = True
	B4XPages.Delegate.Activity_ActionBarHomeClick
	ActionBarHomeClicked = False
End Sub

Sub Activity_KeyPress (KeyCode As Int) As Boolean

'	If KeyCode = KeyCodes.KEYCODE_BACK And Drawer.LeftOpen Then
'		Drawer.LeftOpen = False
'		Return True
'	End If
	Return B4XPages.Delegate.Activity_KeyPress(KeyCode)
	'Return False

End Sub

Sub Activity_Resume
	'oauth2.CallFromResume(Activity.GetStartingIntent)
	B4XPages.Delegate.Activity_Resume
End Sub

Sub Activity_Pause (UserClosed As Boolean)
	B4XPages.Delegate.Activity_Pause
End Sub

Sub Activity_PermissionResult (Permission As String, Result As Boolean)
	B4XPages.Delegate.Activity_PermissionResult(Permission, Result)
End Sub

Sub Activity_CloseRequest()
	
End Sub
Sub Create_Menu (Menu As Object)
	B4XPages.Delegate.Create_Menu(Menu)
End Sub

#if Java
public boolean _onCreateOptionsMenu(android.view.Menu menu) {
	 processBA.raiseEvent(null, "create_menu", menu);
	 return true;
	
}
#End If
#End Region
