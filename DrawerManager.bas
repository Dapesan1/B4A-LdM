B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=11.5
@EndOfDesignText@
Sub Class_Globals
	Public Drawer As B4XDrawer
	Private mRoot As B4XView
	Private DrawerBasePanel As B4XView
	Private HamburgerIcon As B4XBitmap
	Private xui As XUI
End Sub

Public Sub Initialize (Callback As Object, EventName As String, Root As B4XView, Width As Int)
	Drawer.Initialize(Callback, EventName, Root, Width)
	mRoot = Root
	DrawerBasePanel = mRoot.GetView(0)
	HamburgerIcon = xui.LoadBitmapResize(File.DirAssets, "hamburger.png", 32dip, 32dip, True)
End Sub

Public Sub B4XPageAppear
	If DrawerBasePanel.Parent.IsInitialized = False Then
		mRoot.AddView(DrawerBasePanel, 0, 0, mRoot.Width, mRoot.Height)
	End If
	#if B4A
	Sleep(0)
	B4XPages.GetManager.ActionBar.RunMethod("setDisplayHomeAsUpEnabled", Array(True))
	Dim bd As BitmapDrawable
	bd.Initialize(HamburgerIcon)
	B4XPages.GetManager.ActionBar.RunMethod("setHomeAsUpIndicator", Array(bd))
	#End If
End Sub

Public Sub B4XPageDisappear
	DrawerBasePanel.RemoveViewFromParent
	#if B4A
	B4XPages.GetManager.ActionBar.RunMethod("setHomeAsUpIndicator", Array(0))
	#end if
End Sub

Public Sub B4XPageCloseRequest As Boolean
	#if B4A
	'home button
	If Main.ActionBarHomeClicked Then
		Drawer.LeftOpen = Not(Drawer.LeftOpen)
		Return False
	End If
	'back key
	If Drawer.LeftOpen Then
		Drawer.LeftOpen = False
		Return False
	End If
	#end if
	Return True
End Sub