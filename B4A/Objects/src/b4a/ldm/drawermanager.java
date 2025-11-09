package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class drawermanager extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.drawermanager");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.drawermanager.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.ldm.b4xdrawer _drawer = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _mroot = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _drawerbasepanel = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _hamburgericon = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public void  _b4xpageappear() throws Exception{
ResumableSub_B4XPageAppear rsub = new ResumableSub_B4XPageAppear(this);
rsub.resume(ba, null);
}
public static class ResumableSub_B4XPageAppear extends BA.ResumableSub {
public ResumableSub_B4XPageAppear(b4a.ldm.drawermanager parent) {
this.parent = parent;
}
b4a.ldm.drawermanager parent;
anywheresoftware.b4a.objects.drawable.BitmapDrawable _bd = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 17;BA.debugLine="If DrawerBasePanel.Parent.IsInitialized = False T";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._drawerbasepanel.getParent().IsInitialized()==parent.__c.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 18;BA.debugLine="mRoot.AddView(DrawerBasePanel, 0, 0, mRoot.Width";
parent._mroot.AddView((android.view.View)(parent._drawerbasepanel.getObject()),(int) (0),(int) (0),parent._mroot.getWidth(),parent._mroot.getHeight());
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 21;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 5;
return;
case 5:
//C
this.state = -1;
;
 //BA.debugLineNum = 22;BA.debugLine="B4XPages.GetManager.ActionBar.RunMethod(\"setDispl";
parent._b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._actionbar /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("setDisplayHomeAsUpEnabled",new Object[]{(Object)(parent.__c.True)});
 //BA.debugLineNum = 23;BA.debugLine="Dim bd As BitmapDrawable";
_bd = new anywheresoftware.b4a.objects.drawable.BitmapDrawable();
 //BA.debugLineNum = 24;BA.debugLine="bd.Initialize(HamburgerIcon)";
_bd.Initialize((android.graphics.Bitmap)(parent._hamburgericon.getObject()));
 //BA.debugLineNum = 25;BA.debugLine="B4XPages.GetManager.ActionBar.RunMethod(\"setHomeA";
parent._b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._actionbar /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("setHomeAsUpIndicator",new Object[]{(Object)(_bd.getObject())});
 //BA.debugLineNum = 27;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public boolean  _b4xpagecloserequest() throws Exception{
 //BA.debugLineNum = 36;BA.debugLine="Public Sub B4XPageCloseRequest As Boolean";
 //BA.debugLineNum = 39;BA.debugLine="If Main.ActionBarHomeClicked Then";
if (_main._actionbarhomeclicked /*boolean*/ ) { 
 //BA.debugLineNum = 40;BA.debugLine="Drawer.LeftOpen = Not(Drawer.LeftOpen)";
_drawer._setleftopen /*boolean*/ (__c.Not(_drawer._getleftopen /*boolean*/ ()));
 //BA.debugLineNum = 41;BA.debugLine="Return False";
if (true) return __c.False;
 };
 //BA.debugLineNum = 44;BA.debugLine="If Drawer.LeftOpen Then";
if (_drawer._getleftopen /*boolean*/ ()) { 
 //BA.debugLineNum = 45;BA.debugLine="Drawer.LeftOpen = False";
_drawer._setleftopen /*boolean*/ (__c.False);
 //BA.debugLineNum = 46;BA.debugLine="Return False";
if (true) return __c.False;
 };
 //BA.debugLineNum = 49;BA.debugLine="Return True";
if (true) return __c.True;
 //BA.debugLineNum = 50;BA.debugLine="End Sub";
return false;
}
public String  _b4xpagedisappear() throws Exception{
 //BA.debugLineNum = 29;BA.debugLine="Public Sub B4XPageDisappear";
 //BA.debugLineNum = 30;BA.debugLine="DrawerBasePanel.RemoveViewFromParent";
_drawerbasepanel.RemoveViewFromParent();
 //BA.debugLineNum = 32;BA.debugLine="B4XPages.GetManager.ActionBar.RunMethod(\"setHomeA";
_b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._actionbar /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("setHomeAsUpIndicator",new Object[]{(Object)(0)});
 //BA.debugLineNum = 34;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Public Drawer As B4XDrawer";
_drawer = new b4a.ldm.b4xdrawer();
 //BA.debugLineNum = 3;BA.debugLine="Private mRoot As B4XView";
_mroot = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 4;BA.debugLine="Private DrawerBasePanel As B4XView";
_drawerbasepanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 5;BA.debugLine="Private HamburgerIcon As B4XBitmap";
_hamburgericon = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
 //BA.debugLineNum = 6;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 7;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callback,String _eventname,anywheresoftware.b4a.objects.B4XViewWrapper _root,int _width) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 9;BA.debugLine="Public Sub Initialize (Callback As Object, EventNa";
 //BA.debugLineNum = 10;BA.debugLine="Drawer.Initialize(Callback, EventName, Root, Widt";
_drawer._initialize /*String*/ (ba,_callback,_eventname,_root,_width);
 //BA.debugLineNum = 11;BA.debugLine="mRoot = Root";
_mroot = _root;
 //BA.debugLineNum = 12;BA.debugLine="DrawerBasePanel = mRoot.GetView(0)";
_drawerbasepanel = _mroot.GetView((int) (0));
 //BA.debugLineNum = 13;BA.debugLine="HamburgerIcon = xui.LoadBitmapResize(File.DirAsse";
_hamburgericon = _xui.LoadBitmapResize(__c.File.getDirAssets(),"hamburger.png",__c.DipToCurrent((int) (32)),__c.DipToCurrent((int) (32)),__c.True);
 //BA.debugLineNum = 14;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
