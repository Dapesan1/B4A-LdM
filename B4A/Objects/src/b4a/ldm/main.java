package b4a.ldm;


import anywheresoftware.b4a.B4AMenuItem;
import android.app.Activity;
import android.os.Bundle;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import java.lang.reflect.InvocationTargetException;
import anywheresoftware.b4a.B4AUncaughtException;
import anywheresoftware.b4a.debug.*;
import java.lang.ref.WeakReference;

public class main extends Activity implements B4AActivity{
	public static main mostCurrent;
	static boolean afterFirstLayout;
	static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
	BALayout layout;
	public static BA processBA;
	BA activityBA;
    ActivityWrapper _activity;
    java.util.ArrayList<B4AMenuItem> menuItems;
	public static final boolean fullScreen = false;
	public static final boolean includeTitle = false;
    public static WeakReference<Activity> previousOne;
    public static boolean dontPause;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
        mostCurrent = this;
		if (processBA == null) {
			processBA = new BA(this.getApplicationContext(), null, null, "b4a.ldm", "b4a.ldm.main");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (main).");
				p.finish();
			}
		}
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
		if (!includeTitle) {
        	this.getWindow().requestFeature(android.view.Window.FEATURE_NO_TITLE);
        }
        if (fullScreen) {
        	getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,   
        			android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
		
        processBA.sharedProcessBA.activityBA = null;
		layout = new BALayout(this);
		setContentView(layout);
		afterFirstLayout = false;
        WaitForLayout wl = new WaitForLayout();
        if (anywheresoftware.b4a.objects.ServiceHelper.StarterHelper.startFromActivity(this, processBA, wl, false))
		    BA.handler.postDelayed(wl, 5);

	}
	static class WaitForLayout implements Runnable {
		public void run() {
			if (afterFirstLayout)
				return;
			if (mostCurrent == null)
				return;
            
			if (mostCurrent.layout.getWidth() == 0) {
				BA.handler.postDelayed(this, 5);
				return;
			}
			mostCurrent.layout.getLayoutParams().height = mostCurrent.layout.getHeight();
			mostCurrent.layout.getLayoutParams().width = mostCurrent.layout.getWidth();
			afterFirstLayout = true;
			mostCurrent.afterFirstLayout();
		}
	}
	private void afterFirstLayout() {
        if (this != mostCurrent)
			return;
		activityBA = new BA(this, layout, processBA, "b4a.ldm", "b4a.ldm.main");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "b4a.ldm.main", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (main) Create " + (isFirst ? "(first time)" : "") + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (main) Resume **");
        processBA.raiseEvent(null, "activity_resume");
        if (android.os.Build.VERSION.SDK_INT >= 11) {
			try {
				android.app.Activity.class.getMethod("invalidateOptionsMenu").invoke(this,(Object[]) null);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}
	public void addMenuItem(B4AMenuItem item) {
		if (menuItems == null)
			menuItems = new java.util.ArrayList<B4AMenuItem>();
		menuItems.add(item);
	}
	@Override
	public boolean onCreateOptionsMenu(android.view.Menu menu) {
		super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", boolean.class).invoke(
                    getClass().getMethod("getActionBar").invoke(this), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[] {menu}))
            return true;
		if (menuItems == null)
			return false;
		for (B4AMenuItem bmi : menuItems) {
			android.view.MenuItem mi = menu.add(bmi.title);
			if (bmi.drawable != null)
				mi.setIcon(bmi.drawable);
            if (android.os.Build.VERSION.SDK_INT >= 11) {
				try {
                    if (bmi.addToBar) {
				        android.view.MenuItem.class.getMethod("setShowAsAction", int.class).invoke(mi, 1);
                    }
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mi.setOnMenuItemClickListener(new B4AMenuItemsClickListener(bmi.eventName.toLowerCase(BA.cul)));
		}
        
		return true;
	}   
 @Override
 public boolean onOptionsItemSelected(android.view.MenuItem item) {
    if (item.getItemId() == 16908332) {
        processBA.raiseEvent(null, "activity_actionbarhomeclick");
        return true;
    }
    else
        return super.onOptionsItemSelected(item); 
}
@Override
 public boolean onPrepareOptionsMenu(android.view.Menu menu) {
    super.onPrepareOptionsMenu(menu);
    processBA.runHook("onprepareoptionsmenu", this, new Object[] {menu});
    return true;
    
 }
 protected void onStart() {
    super.onStart();
    processBA.runHook("onstart", this, null);
}
 protected void onStop() {
    super.onStop();
    processBA.runHook("onstop", this, null);
}
    public void onWindowFocusChanged(boolean hasFocus) {
       super.onWindowFocusChanged(hasFocus);
       if (processBA.subExists("activity_windowfocuschanged"))
           processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, hasFocus);
    }
	private class B4AMenuItemsClickListener implements android.view.MenuItem.OnMenuItemClickListener {
		private final String eventName;
		public B4AMenuItemsClickListener(String eventName) {
			this.eventName = eventName;
		}
		public boolean onMenuItemClick(android.view.MenuItem item) {
			processBA.raiseEventFromUI(item.getTitle(), eventName + "_click");
			return true;
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
	@Override
	public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeydown", this, new Object[] {keyCode, event}))
            return true;
		if (onKeySubExist == null)
			onKeySubExist = processBA.subExists("activity_keypress");
		if (onKeySubExist) {
			if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK &&
					android.os.Build.VERSION.SDK_INT >= 18) {
				HandleKeyDelayed hk = new HandleKeyDelayed();
				hk.kc = keyCode;
				BA.handler.post(hk);
				return true;
			}
			else {
				boolean res = new HandleKeyDelayed().runDirectly(keyCode);
				if (res)
					return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}
	private class HandleKeyDelayed implements Runnable {
		int kc;
		public void run() {
			runDirectly(kc);
		}
		public boolean runDirectly(int keyCode) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keypress", false, keyCode);
			if (res == null || res == true) {
                return true;
            }
            else if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK) {
				finish();
				return true;
			}
            return false;
		}
		
	}
    @Override
	public boolean onKeyUp(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeyup", this, new Object[] {keyCode, event}))
            return true;
		if (onKeyUpSubExist == null)
			onKeyUpSubExist = processBA.subExists("activity_keyup");
		if (onKeyUpSubExist) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keyup", false, keyCode);
			if (res == null || res == true)
				return true;
		}
		return super.onKeyUp(keyCode, event);
	}
	@Override
	public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
		this.setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[] {intent});
	}
    @Override 
	public void onPause() {
		super.onPause();
        if (_activity == null)
            return;
        if (this != mostCurrent)
			return;
		anywheresoftware.b4a.Msgbox.dismiss(true);
        if (!dontPause)
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
        else
            BA.LogInfo("** Activity (main) Pause event (activity is not paused). **");
        if (mostCurrent != null)
            processBA.raiseEvent2(_activity, true, "activity_pause", false, activityBA.activity.isFinishing());		
        if (!dontPause) {
            processBA.setActivityPaused(true);
            mostCurrent = null;
        }

        if (!activityBA.activity.isFinishing())
			previousOne = new WeakReference<Activity>(this);
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        processBA.runHook("onpause", this, null);
	}

	@Override
	public void onDestroy() {
        super.onDestroy();
		previousOne = null;
        processBA.runHook("ondestroy", this, null);
	}
    @Override 
	public void onResume() {
		super.onResume();
        mostCurrent = this;
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (activityBA != null) { //will be null during activity create (which waits for AfterLayout).
        	ResumeMessage rm = new ResumeMessage(mostCurrent);
        	BA.handler.post(rm);
        }
        processBA.runHook("onresume", this, null);
	}
    private static class ResumeMessage implements Runnable {
    	private final WeakReference<Activity> activity;
    	public ResumeMessage(Activity activity) {
    		this.activity = new WeakReference<Activity>(activity);
    	}
		public void run() {
            main mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (main) Resume **");
            if (mc != mostCurrent)
                return;
		    processBA.raiseEvent(mc._activity, "activity_resume", (Object[])null);
		}
    }
	@Override
	protected void onActivityResult(int requestCode, int resultCode,
	      android.content.Intent data) {
		processBA.onActivityResult(requestCode, resultCode, data);
        processBA.runHook("onactivityresult", this, new Object[] {requestCode, resultCode});
	}
	private static void initializeGlobals() {
		processBA.raiseEvent2(null, true, "globals", false, (Object[])null);
	}
    public void onRequestPermissionsResult(int requestCode,
        String permissions[], int[] grantResults) {
        for (int i = 0;i < permissions.length;i++) {
            Object[] o = new Object[] {permissions[i], grantResults[i] == 0};
            processBA.raiseEventFromDifferentThread(null,null, 0, "activity_permissionresult", true, o);
        }
            
    }

public anywheresoftware.b4a.keywords.Common __c = null;
public static boolean _actionbarhomeclicked = false;
public static int _filtrar_empleado = 0;
public static anywheresoftware.b4a.net.FTPWrapper _ftp = null;
public static anywheresoftware.b4a.phone.Phone _phone = null;
public static anywheresoftware.b4a.objects.collections.List _result = null;
public static anywheresoftware.b4a.objects.collections.Map _m = null;
public static String _contraseña_real = "";
public static adr.stringfunctions.stringfunctions _sf = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.LabelWrapper _label3 = null;
public b4a.ldm.keyvaluestore _kvs = null;
public anywheresoftware.b4a.objects.LabelWrapper _label2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _mem_libre = null;
public b4a.ldm.fileprovider _provider = null;
public anywheresoftware.b4a.objects.LabelWrapper _version = null;
public anywheresoftware.b4a.objects.LabelWrapper _novedades = null;
public anywheresoftware.b4a.objects.LabelWrapper _manual_instrucciones = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnsign = null;
public anywheresoftware.b4a.objects.EditTextWrapper _num_usuario = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbledit1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbledit2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbltitle1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbltitle2 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnledit1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnledit2 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlimage = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnltoolbar = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _recordar_usuario = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _imageview1 = null;
public anywheresoftware.b4a.objects.EditTextWrapper _keyword = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;

public static boolean isAnyActivityVisible() {
    boolean vis = false;
vis = vis | (main.mostCurrent != null);
vis = vis | (ppal.mostCurrent != null);
return vis;}
public static void  _activity_create(boolean _firsttime) throws Exception{
ResumableSub_Activity_Create rsub = new ResumableSub_Activity_Create(null,_firsttime);
rsub.resume(processBA, null);
}
public static class ResumableSub_Activity_Create extends BA.ResumableSub {
public ResumableSub_Activity_Create(b4a.ldm.main parent,boolean _firsttime) {
this.parent = parent;
this._firsttime = _firsttime;
}
b4a.ldm.main parent;
boolean _firsttime;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 67;BA.debugLine="Activity.LoadLayout(\"usuario_ani\")";
parent.mostCurrent._activity.LoadLayout("usuario_ani",mostCurrent.activityBA);
 //BA.debugLineNum = 68;BA.debugLine="Animaciones";
_animaciones();
 //BA.debugLineNum = 69;BA.debugLine="Sleep(1200)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (1200));
this.state = 9;
return;
case 9:
//C
this.state = 1;
;
 //BA.debugLineNum = 70;BA.debugLine="Version.Text=\"Version: \" & Starter.Vers";
parent.mostCurrent._version.setText(BA.ObjectToCharSequence("Version: "+parent.mostCurrent._starter._vers /*String*/ ));
 //BA.debugLineNum = 71;BA.debugLine="kvs.Initialize(xui.DefaultFolder, \"kvs.dat\")";
parent.mostCurrent._kvs._initialize /*String*/ (processBA,parent.mostCurrent._xui.getDefaultFolder(),"kvs.dat");
 //BA.debugLineNum = 72;BA.debugLine="DateTime.DateFormat = \"dd/MM/yyyy HH:mm:ss\"";
anywheresoftware.b4a.keywords.Common.DateTime.setDateFormat("dd/MM/yyyy HH:mm:ss");
 //BA.debugLineNum = 73;BA.debugLine="If kvs.Get(\"Ult_Conexion\")<>Null Then";
if (true) break;

case 1:
//if
this.state = 8;
if (parent.mostCurrent._kvs._get /*Object*/ ("Ult_Conexion")!= null) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 74;BA.debugLine="Label3.Text=\"Última conexión: \" & DateTime.Date(";
parent.mostCurrent._label3.setText(BA.ObjectToCharSequence("Última conexión: "+anywheresoftware.b4a.keywords.Common.DateTime.Date(BA.ObjectToLongNumber(parent.mostCurrent._kvs._get /*Object*/ ("Ult_Conexion")))));
 //BA.debugLineNum = 75;BA.debugLine="Log(kvs.Get(\"Recordar_Usuario\"))";
anywheresoftware.b4a.keywords.Common.LogImpl("4131081",BA.ObjectToString(parent.mostCurrent._kvs._get /*Object*/ ("Recordar_Usuario")),0);
 //BA.debugLineNum = 76;BA.debugLine="If kvs.Get(\"Recordar_Usuario\")=True Then";
if (true) break;

case 4:
//if
this.state = 7;
if ((parent.mostCurrent._kvs._get /*Object*/ ("Recordar_Usuario")).equals((Object)(anywheresoftware.b4a.keywords.Common.True))) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 77;BA.debugLine="Recordar_Usuario.Checked=True";
parent.mostCurrent._recordar_usuario.setChecked(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 78;BA.debugLine="Num_Usuario.Text=kvs.Get(\"Num_Usuario\")";
parent.mostCurrent._num_usuario.setText(BA.ObjectToCharSequence(parent.mostCurrent._kvs._get /*Object*/ ("Num_Usuario")));
 //BA.debugLineNum = 79;BA.debugLine="Keyword.Text=kvs.Get(\"Contraseña\")";
parent.mostCurrent._keyword.setText(BA.ObjectToCharSequence(parent.mostCurrent._kvs._get /*Object*/ ("Contraseña")));
 if (true) break;

case 7:
//C
this.state = 8;
;
 if (true) break;

case 8:
//C
this.state = -1;
;
 //BA.debugLineNum = 82;BA.debugLine="Provider.Initialize";
parent.mostCurrent._provider._initialize /*String*/ (processBA);
 //BA.debugLineNum = 89;BA.debugLine="Label2.Text=\"© Realizado por David Pérez para la";
parent.mostCurrent._label2.setText(BA.ObjectToCharSequence("© Realizado por David Pérez para la Starter.Empresa "+parent.mostCurrent._starter._empresa /*String*/ ));
 //BA.debugLineNum = 95;BA.debugLine="MemoryUsage";
_memoryusage();
 //BA.debugLineNum = 97;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _activity_resume() throws Exception{
 //BA.debugLineNum = 98;BA.debugLine="Sub Activity_Resume";
 //BA.debugLineNum = 99;BA.debugLine="Starter.oauth2.CallFromResume(Activity.GetStartin";
mostCurrent._starter._oauth2 /*b4a.ldm.googleoauth2*/ ._callfromresume /*String*/ (mostCurrent._activity.GetStartingIntent());
 //BA.debugLineNum = 100;BA.debugLine="End Sub";
return "";
}
public static String  _animaciones() throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _img = null;
 //BA.debugLineNum = 106;BA.debugLine="Sub Animaciones()";
 //BA.debugLineNum = 107;BA.debugLine="Dim jo As JavaObject=PnlToolbar.Background";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(mostCurrent._pnltoolbar.getBackground()));
 //BA.debugLineNum = 108;BA.debugLine="jo.RunMethod(\"setCornerRadii\",Array As  Object(Ar";
_jo.RunMethod("setCornerRadii",new Object[]{(Object)(new float[]{(float) (0),(float) (0),(float) (0),(float) (0),(float) (anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (500))),(float) (anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (150))),(float) (anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (500))),(float) (anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (150)))})});
 //BA.debugLineNum = 111;BA.debugLine="Dim img As B4XBitmap = xui.LoadBitmap(File.DirAss";
_img = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_img = mostCurrent._xui.LoadBitmap(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"pantalla_ppal_ico.jpg");
 //BA.debugLineNum = 112;BA.debugLine="ImageView1.SetBitmap(CreateRoundBitmap(img, Image";
mostCurrent._imageview1.SetBitmap((android.graphics.Bitmap)(_createroundbitmap(_img,mostCurrent._imageview1.getWidth()).getObject()));
 //BA.debugLineNum = 115;BA.debugLine="Num_Usuario.Color=Colors.Transparent";
mostCurrent._num_usuario.setColor(anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 116;BA.debugLine="Keyword.Color=Colors.Transparent";
mostCurrent._keyword.setColor(anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 118;BA.debugLine="PnlToolbar.SetVisibleAnimated(1000,True)";
mostCurrent._pnltoolbar.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 119;BA.debugLine="PnlToolbar.SetLayoutAnimated(1000,PnlToolbar.Left";
mostCurrent._pnltoolbar.SetLayoutAnimated((int) (1000),mostCurrent._pnltoolbar.getLeft(),(int) (0),mostCurrent._pnltoolbar.getWidth(),mostCurrent._pnltoolbar.getHeight());
 //BA.debugLineNum = 120;BA.debugLine="PnlImage.SetVisibleAnimated(1000,True)";
mostCurrent._pnlimage.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 122;BA.debugLine="BtnSign.SetVisibleAnimated(1000,True)";
mostCurrent._btnsign.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 123;BA.debugLine="BtnSign.SetLayoutAnimated(1000,50%x-(BtnSign.Widt";
mostCurrent._btnsign.SetLayoutAnimated((int) (1000),(int) (anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (50),mostCurrent.activityBA)-(mostCurrent._btnsign.getWidth()/(double)2)),mostCurrent._btnsign.getTop(),mostCurrent._btnsign.getWidth(),mostCurrent._btnsign.getHeight());
 //BA.debugLineNum = 124;BA.debugLine="Recordar_Usuario.SetVisibleAnimated(1000,True)";
mostCurrent._recordar_usuario.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 125;BA.debugLine="Recordar_Usuario.SetLayoutAnimated(1000,50%x-(Rec";
mostCurrent._recordar_usuario.SetLayoutAnimated((int) (1000),(int) (anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (50),mostCurrent.activityBA)-(mostCurrent._recordar_usuario.getWidth()/(double)2)),mostCurrent._recordar_usuario.getTop(),mostCurrent._recordar_usuario.getWidth(),mostCurrent._recordar_usuario.getHeight());
 //BA.debugLineNum = 127;BA.debugLine="LblTitle1.SetVisibleAnimated(1000,True)";
mostCurrent._lbltitle1.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 128;BA.debugLine="LblTitle1.SetLayout(50%x-(LblTitle1.Width/2),LblT";
mostCurrent._lbltitle1.SetLayout((int) (anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (50),mostCurrent.activityBA)-(mostCurrent._lbltitle1.getWidth()/(double)2)),mostCurrent._lbltitle1.getTop(),mostCurrent._lbltitle1.getWidth(),mostCurrent._lbltitle1.getHeight());
 //BA.debugLineNum = 129;BA.debugLine="LblTitle2.SetVisibleAnimated(1000,True)";
mostCurrent._lbltitle2.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 130;BA.debugLine="LblTitle2.SetLayout(50%x-(LblTitle2.Width/2),LblT";
mostCurrent._lbltitle2.SetLayout((int) (anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (50),mostCurrent.activityBA)-(mostCurrent._lbltitle2.getWidth()/(double)2)),mostCurrent._lbltitle2.getTop(),mostCurrent._lbltitle2.getWidth(),mostCurrent._lbltitle2.getHeight());
 //BA.debugLineNum = 132;BA.debugLine="PnlEdit1.SetVisibleAnimated(1000,True)";
mostCurrent._pnledit1.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 133;BA.debugLine="PnlEdit1.SetLayoutAnimated(1000,50%x-(PnlEdit1.Wi";
mostCurrent._pnledit1.SetLayoutAnimated((int) (1000),(int) (anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (50),mostCurrent.activityBA)-(mostCurrent._pnledit1.getWidth()/(double)2)),mostCurrent._pnledit1.getTop(),mostCurrent._pnledit1.getWidth(),mostCurrent._pnledit1.getHeight());
 //BA.debugLineNum = 134;BA.debugLine="PnlEdit2.SetVisibleAnimated(1000,True)";
mostCurrent._pnledit2.SetVisibleAnimated((int) (1000),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 135;BA.debugLine="PnlEdit2.SetLayoutAnimated(1000,50%x-(PnlEdit2.Wi";
mostCurrent._pnledit2.SetLayoutAnimated((int) (1000),(int) (anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (50),mostCurrent.activityBA)-(mostCurrent._pnledit2.getWidth()/(double)2)),mostCurrent._pnledit2.getTop(),mostCurrent._pnledit2.getWidth(),mostCurrent._pnledit2.getHeight());
 //BA.debugLineNum = 137;BA.debugLine="SetButtonTintList(Recordar_Usuario,Colors.Red, Co";
_setbuttontintlist((anywheresoftware.b4a.objects.ConcreteViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ConcreteViewWrapper(), (android.view.View)(mostCurrent._recordar_usuario.getObject())),anywheresoftware.b4a.keywords.Common.Colors.Red,anywheresoftware.b4a.keywords.Common.Colors.ARGB((int) (255),(int) (59),(int) (108),(int) (166)));
 //BA.debugLineNum = 138;BA.debugLine="End Sub";
return "";
}
public static String  _ayuda_click() throws Exception{
String _filename = "";
anywheresoftware.b4a.objects.IntentWrapper _in = null;
 //BA.debugLineNum = 321;BA.debugLine="Private Sub Ayuda_Click";
 //BA.debugLineNum = 322;BA.debugLine="Dim FileName As String = \"Instrucciones_FotoDoc.p";
_filename = "Instrucciones_FotoDoc.pdf";
 //BA.debugLineNum = 323;BA.debugLine="If File.Exists(File.DirAssets, FileName) Then";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename)) { 
 //BA.debugLineNum = 324;BA.debugLine="Try";
try { //BA.debugLineNum = 325;BA.debugLine="File.Copy(File.DirAssets, FileName, Starter.Pro";
anywheresoftware.b4a.keywords.Common.File.Copy(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename,mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_filename);
 //BA.debugLineNum = 326;BA.debugLine="Dim in As Intent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 327;BA.debugLine="in.Initialize(in.ACTION_VIEW, \"\")";
_in.Initialize(_in.ACTION_VIEW,"");
 //BA.debugLineNum = 328;BA.debugLine="Starter.Provider.SetFileUriAsIntentData(in, Fil";
mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._setfileuriasintentdata /*String*/ (_in,_filename);
 //BA.debugLineNum = 331;BA.debugLine="in.SetType(\"application/pdf\")";
_in.SetType("application/pdf");
 //BA.debugLineNum = 332;BA.debugLine="StartActivity(in)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_in.getObject()));
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 334;BA.debugLine="Log(LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("4851981",anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 }else {
 //BA.debugLineNum = 337;BA.debugLine="ToastMessageShow(\"No encuentro el fichero de ayu";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("No encuentro el fichero de ayuda"),anywheresoftware.b4a.keywords.Common.False);
 };
 //BA.debugLineNum = 340;BA.debugLine="End Sub";
return "";
}
public static String  _btnsign_click() throws Exception{
String _consulta = "";
 //BA.debugLineNum = 220;BA.debugLine="Sub BtnSign_Click";
 //BA.debugLineNum = 221;BA.debugLine="kvs.Put(\"Ult_Conexion\", DateTime.Now)";
mostCurrent._kvs._put /*String*/ ("Ult_Conexion",(Object)(anywheresoftware.b4a.keywords.Common.DateTime.getNow()));
 //BA.debugLineNum = 222;BA.debugLine="kvs.Put(\"Recordar_Usuario\",Recordar_Usuario.Check";
mostCurrent._kvs._put /*String*/ ("Recordar_Usuario",(Object)(mostCurrent._recordar_usuario.getChecked()));
 //BA.debugLineNum = 223;BA.debugLine="If Recordar_Usuario.Checked Then";
if (mostCurrent._recordar_usuario.getChecked()) { 
 //BA.debugLineNum = 224;BA.debugLine="xui.SetDataFolder(\"kvs\")";
mostCurrent._xui.SetDataFolder("kvs");
 //BA.debugLineNum = 225;BA.debugLine="kvs.Put(\"Num_Usuario\",Num_Usuario.Text)";
mostCurrent._kvs._put /*String*/ ("Num_Usuario",(Object)(mostCurrent._num_usuario.getText()));
 //BA.debugLineNum = 226;BA.debugLine="kvs.Put(\"Contraseña\",Keyword.Text)";
mostCurrent._kvs._put /*String*/ ("Contraseña",(Object)(mostCurrent._keyword.getText()));
 };
 //BA.debugLineNum = 228;BA.debugLine="ProgressDialogShow(\"Comprobando credenciales\")";
anywheresoftware.b4a.keywords.Common.ProgressDialogShow(mostCurrent.activityBA,BA.ObjectToCharSequence("Comprobando credenciales"));
 //BA.debugLineNum = 229;BA.debugLine="Dim Consulta As String =\"SELECT * FROM \" & Starte";
_consulta = "SELECT * FROM "+mostCurrent._starter._bd_empleados /*String*/ +" WHERE Cod_Empleado='"+mostCurrent._num_usuario.getText()+"'";
 //BA.debugLineNum = 230;BA.debugLine="Log(Consulta)";
anywheresoftware.b4a.keywords.Common.LogImpl("4524298",_consulta,0);
 //BA.debugLineNum = 231;BA.debugLine="EjecutarConsulta(Consulta, Filtrar_Empleado)";
_ejecutarconsulta(_consulta,BA.NumberToString(_filtrar_empleado));
 //BA.debugLineNum = 236;BA.debugLine="End Sub";
return "";
}
public static boolean  _canrequestpackageinstalls() throws Exception{
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _packagemanager = null;
 //BA.debugLineNum = 441;BA.debugLine="Private Sub CanRequestPackageInstalls As Boolean";
 //BA.debugLineNum = 442;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 443;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 444;BA.debugLine="Dim PackageManager As JavaObject = ctxt.RunMethod";
_packagemanager = new anywheresoftware.b4j.object.JavaObject();
_packagemanager = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getPackageManager",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 445;BA.debugLine="Return PackageManager.RunMethod(\"canRequestPackag";
if (true) return BA.ObjectToBoolean(_packagemanager.RunMethod("canRequestPackageInstalls",(Object[])(anywheresoftware.b4a.keywords.Common.Null)));
 //BA.debugLineNum = 446;BA.debugLine="End Sub";
return false;
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _checkinstallationrequirements() throws Exception{
ResumableSub_CheckInstallationRequirements rsub = new ResumableSub_CheckInstallationRequirements(null);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_CheckInstallationRequirements extends BA.ResumableSub {
public ResumableSub_CheckInstallationRequirements(b4a.ldm.main parent) {
this.parent = parent;
}
b4a.ldm.main parent;
int _result1 = 0;
anywheresoftware.b4a.objects.IntentWrapper _in = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 422;BA.debugLine="If File.ExternalWritable = False Then";
if (true) break;

case 1:
//if
this.state = 10;
if (anywheresoftware.b4a.keywords.Common.File.getExternalWritable()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
}else if(parent._phone.getSdkVersion()>=26 && _canrequestpackageinstalls()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 5;
}else if(_checknonmarketappsenabled()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 7;
}else {
this.state = 9;
}if (true) break;

case 3:
//C
this.state = 10;
 //BA.debugLineNum = 423;BA.debugLine="MsgboxAsync(\"Storage card not available. Make su";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence("Storage card not available. Make sure that your device is not connected in USB storage mode."),BA.ObjectToCharSequence(""),processBA);
 //BA.debugLineNum = 424;BA.debugLine="Return False";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(anywheresoftware.b4a.keywords.Common.False));return;};
 if (true) break;

case 5:
//C
this.state = 10;
 //BA.debugLineNum = 426;BA.debugLine="MsgboxAsync(\"Please allow me to install applicat";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence("Please allow me to install applications."),BA.ObjectToCharSequence(""),processBA);
 //BA.debugLineNum = 427;BA.debugLine="Wait For Msgbox_Result1(Result1 As Int)";
anywheresoftware.b4a.keywords.Common.WaitFor("msgbox_result1", processBA, this, null);
this.state = 11;
return;
case 11:
//C
this.state = 10;
_result1 = (Integer) result[0];
;
 //BA.debugLineNum = 428;BA.debugLine="Dim in As Intent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 429;BA.debugLine="in.Initialize(\"android.settings.MANAGE_UNKNOWN_A";
_in.Initialize("android.settings.MANAGE_UNKNOWN_APP_SOURCES","package:"+anywheresoftware.b4a.keywords.Common.Application.getPackageName());
 //BA.debugLineNum = 430;BA.debugLine="StartActivity(in)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_in.getObject()));
 //BA.debugLineNum = 431;BA.debugLine="Wait For Activity_Resume '<-- wait for Activity_";
anywheresoftware.b4a.keywords.Common.WaitFor("activity_resume", processBA, this, null);
this.state = 12;
return;
case 12:
//C
this.state = 10;
;
 //BA.debugLineNum = 432;BA.debugLine="Return CanRequestPackageInstalls";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(_canrequestpackageinstalls()));return;};
 if (true) break;

case 7:
//C
this.state = 10;
 //BA.debugLineNum = 434;BA.debugLine="MsgboxAsync(\"Please enable installation of non-m";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence("Please enable installation of non-market applications."+anywheresoftware.b4a.keywords.Common.CRLF+"Under Settings - Security - Unknown sources"+anywheresoftware.b4a.keywords.Common.CRLF+"Or Settings - Applications - Unknown sources"),BA.ObjectToCharSequence(""),processBA);
 //BA.debugLineNum = 436;BA.debugLine="Return False";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(anywheresoftware.b4a.keywords.Common.False));return;};
 if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 438;BA.debugLine="Return True";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(anywheresoftware.b4a.keywords.Common.True));return;};
 if (true) break;

case 10:
//C
this.state = -1;
;
 //BA.debugLineNum = 440;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _msgbox_result1(int _result1) throws Exception{
}
public static boolean  _checknonmarketappsenabled() throws Exception{
anywheresoftware.b4j.object.JavaObject _context = null;
anywheresoftware.b4j.object.JavaObject _resolver = null;
anywheresoftware.b4j.object.JavaObject _global = null;
 //BA.debugLineNum = 447;BA.debugLine="Private Sub CheckNonMarketAppsEnabled As Boolean";
 //BA.debugLineNum = 448;BA.debugLine="If phone.SdkVersion >= 26 Then Return True";
if (_phone.getSdkVersion()>=26) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 449;BA.debugLine="If phone.SdkVersion < 17 Or phone.SdkVersion >= 2";
if (_phone.getSdkVersion()<17 || _phone.getSdkVersion()>=21) { 
 //BA.debugLineNum = 450;BA.debugLine="Return phone.GetSettings(\"install_non_market_app";
if (true) return (_phone.GetSettings("install_non_market_apps")).equals("1");
 }else {
 //BA.debugLineNum = 452;BA.debugLine="Dim context As JavaObject";
_context = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 453;BA.debugLine="context.InitializeContext";
_context.InitializeContext(processBA);
 //BA.debugLineNum = 454;BA.debugLine="Dim resolver As JavaObject = context.RunMethod(\"";
_resolver = new anywheresoftware.b4j.object.JavaObject();
_resolver = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_context.RunMethod("getContentResolver",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 455;BA.debugLine="Dim global As JavaObject";
_global = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 456;BA.debugLine="global.InitializeStatic(\"android.provider.Settin";
_global.InitializeStatic("android.provider.Settings.Global");
 //BA.debugLineNum = 457;BA.debugLine="Return global.RunMethod(\"getString\", Array(resol";
if (true) return (_global.RunMethod("getString",new Object[]{(Object)(_resolver.getObject()),(Object)("install_non_market_apps")})).equals((Object)("1"));
 };
 //BA.debugLineNum = 459;BA.debugLine="End Sub";
return false;
}
public static anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper  _createroundbitmap(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _input,int _size) throws Exception{
int _l = 0;
anywheresoftware.b4a.objects.B4XCanvas _c = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xview = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XPath _path = null;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _res = null;
 //BA.debugLineNum = 140;BA.debugLine="Sub CreateRoundBitmap (Input As B4XBitmap, Size As";
 //BA.debugLineNum = 141;BA.debugLine="If Input.Width <> Input.Height Then";
if (_input.getWidth()!=_input.getHeight()) { 
 //BA.debugLineNum = 143;BA.debugLine="Dim l As Int = Min(Input.Width, Input.Height)";
_l = (int) (anywheresoftware.b4a.keywords.Common.Min(_input.getWidth(),_input.getHeight()));
 //BA.debugLineNum = 144;BA.debugLine="Input = Input.Crop(Input.Width / 2 - l / 2, Inpu";
_input = _input.Crop((int) (_input.getWidth()/(double)2-_l/(double)2),(int) (_input.getHeight()/(double)2-_l/(double)2),_l,_l);
 };
 //BA.debugLineNum = 146;BA.debugLine="Dim c As B4XCanvas";
_c = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 147;BA.debugLine="Dim xview As B4XView = xui.CreatePanel(\"\")";
_xview = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xview = mostCurrent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 148;BA.debugLine="xview.SetLayoutAnimated(0, 0, 0, Size, Size)";
_xview.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_size,_size);
 //BA.debugLineNum = 149;BA.debugLine="c.Initialize(xview)";
_c.Initialize(_xview);
 //BA.debugLineNum = 150;BA.debugLine="Dim path As B4XPath";
_path = new anywheresoftware.b4a.objects.B4XCanvas.B4XPath();
 //BA.debugLineNum = 151;BA.debugLine="path.InitializeOval(c.TargetRect)";
_path.InitializeOval(_c.getTargetRect());
 //BA.debugLineNum = 152;BA.debugLine="c.ClipPath(path)";
_c.ClipPath(_path);
 //BA.debugLineNum = 153;BA.debugLine="c.DrawBitmap(Input.Resize(Size, Size, False), c.T";
_c.DrawBitmap((android.graphics.Bitmap)(_input.Resize(_size,_size,anywheresoftware.b4a.keywords.Common.False).getObject()),_c.getTargetRect());
 //BA.debugLineNum = 154;BA.debugLine="c.RemoveClip";
_c.RemoveClip();
 //BA.debugLineNum = 155;BA.debugLine="c.DrawCircle(c.TargetRect.CenterX, c.TargetRect.C";
_c.DrawCircle(_c.getTargetRect().getCenterX(),_c.getTargetRect().getCenterY(),(float) (_c.getTargetRect().getWidth()/(double)2-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (2))),mostCurrent._xui.Color_White,anywheresoftware.b4a.keywords.Common.False,(float) (anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (5))));
 //BA.debugLineNum = 156;BA.debugLine="c.Invalidate";
_c.Invalidate();
 //BA.debugLineNum = 157;BA.debugLine="Dim res As B4XBitmap = c.CreateBitmap";
_res = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_res = _c.CreateBitmap();
 //BA.debugLineNum = 158;BA.debugLine="c.Release";
_c.Release();
 //BA.debugLineNum = 159;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 160;BA.debugLine="End Sub";
return null;
}
public static String  _ejecutarconsulta(String _query,String _jobname) throws Exception{
b4a.ldm.httpjob _job = null;
 //BA.debugLineNum = 265;BA.debugLine="Sub EjecutarConsulta(Query As String, JobName As S";
 //BA.debugLineNum = 266;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 267;BA.debugLine="job.Initialize(JobName, Me)";
_job._initialize /*String*/ (processBA,_jobname,main.getObject());
 //BA.debugLineNum = 269;BA.debugLine="job.PostString(Starter.Enlace_Php, Query)";
_job._poststring /*String*/ (mostCurrent._starter._enlace_php /*String*/ ,_query);
 //BA.debugLineNum = 275;BA.debugLine="End Sub";
return "";
}
public static String  _ftp_downloadcompleted(String _serverpath,boolean _success) throws Exception{
 //BA.debugLineNum = 414;BA.debugLine="Sub FTP_DownloadCompleted (ServerPath As String, S";
 //BA.debugLineNum = 415;BA.debugLine="Log(ServerPath & \", Success=\" & Success)";
anywheresoftware.b4a.keywords.Common.LogImpl("41114113",_serverpath+", Success="+BA.ObjectToString(_success),0);
 //BA.debugLineNum = 416;BA.debugLine="If Success = False Then Log(LastException.Message";
if (_success==anywheresoftware.b4a.keywords.Common.False) { 
anywheresoftware.b4a.keywords.Common.LogImpl("41114114",anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);};
 //BA.debugLineNum = 418;BA.debugLine="End Sub";
return "";
}
public static String  _ftp_downloadprogress(String _serverpath,long _totaldownloaded,long _total) throws Exception{
String _s = "";
 //BA.debugLineNum = 408;BA.debugLine="Sub FTP_DownloadProgress (ServerPath As String, To";
 //BA.debugLineNum = 409;BA.debugLine="Dim s As String";
_s = "";
 //BA.debugLineNum = 410;BA.debugLine="s = \"Downloaded \" & Round(TotalDownloaded / 1000)";
_s = "Downloaded "+BA.NumberToString(anywheresoftware.b4a.keywords.Common.Round(_totaldownloaded/(double)1000))+"KB";
 //BA.debugLineNum = 411;BA.debugLine="If Total > 0 Then s = s & \" out of \" & Round(Tota";
if (_total>0) { 
_s = _s+" out of "+BA.NumberToString(anywheresoftware.b4a.keywords.Common.Round(_total/(double)1000))+"KB";};
 //BA.debugLineNum = 412;BA.debugLine="Log(s)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048580",_s,0);
 //BA.debugLineNum = 413;BA.debugLine="End Sub";
return "";
}
public static String  _globals() throws Exception{
 //BA.debugLineNum = 31;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 34;BA.debugLine="Private xui As XUI";
mostCurrent._xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 39;BA.debugLine="Private Label3 As Label";
mostCurrent._label3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 40;BA.debugLine="Dim kvs As KeyValueStore";
mostCurrent._kvs = new b4a.ldm.keyvaluestore();
 //BA.debugLineNum = 41;BA.debugLine="Private Label2 As Label";
mostCurrent._label2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 42;BA.debugLine="Private Mem_Libre As Label";
mostCurrent._mem_libre = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 43;BA.debugLine="Private Provider As FileProvider";
mostCurrent._provider = new b4a.ldm.fileprovider();
 //BA.debugLineNum = 45;BA.debugLine="Private Version As Label";
mostCurrent._version = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 46;BA.debugLine="Private Novedades As Label";
mostCurrent._novedades = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 47;BA.debugLine="Private Manual_Instrucciones As Label";
mostCurrent._manual_instrucciones = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 50;BA.debugLine="Private BtnSign As Button";
mostCurrent._btnsign = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 51;BA.debugLine="Private Num_Usuario As EditText";
mostCurrent._num_usuario = new anywheresoftware.b4a.objects.EditTextWrapper();
 //BA.debugLineNum = 52;BA.debugLine="Private LblEdit1 As Label";
mostCurrent._lbledit1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 53;BA.debugLine="Private Lbledit2 As Label";
mostCurrent._lbledit2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 54;BA.debugLine="Private LblTitle1 As Label";
mostCurrent._lbltitle1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 55;BA.debugLine="Private LblTitle2 As Label";
mostCurrent._lbltitle2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 56;BA.debugLine="Private PnlEdit1 As Panel";
mostCurrent._pnledit1 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 57;BA.debugLine="Private PnlEdit2 As Panel";
mostCurrent._pnledit2 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 58;BA.debugLine="Private PnlImage As Panel";
mostCurrent._pnlimage = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 59;BA.debugLine="Private PnlToolbar As Panel";
mostCurrent._pnltoolbar = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 60;BA.debugLine="Private Recordar_Usuario As CheckBox";
mostCurrent._recordar_usuario = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 61;BA.debugLine="Private ImageView1 As B4XView";
mostCurrent._imageview1 = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 62;BA.debugLine="Private Keyword As EditText";
mostCurrent._keyword = new anywheresoftware.b4a.objects.EditTextWrapper();
 //BA.debugLineNum = 64;BA.debugLine="End Sub";
return "";
}
public static String  _jobdone(b4a.ldm.httpjob _job) throws Exception{
String _res = "";
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
 //BA.debugLineNum = 276;BA.debugLine="Sub JobDone(job As HttpJob)";
 //BA.debugLineNum = 277;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 //BA.debugLineNum = 278;BA.debugLine="If job.Success Then";
if (_job._success /*boolean*/ ) { 
 //BA.debugLineNum = 279;BA.debugLine="Dim Res As String";
_res = "";
 //BA.debugLineNum = 280;BA.debugLine="Res = job.GetString";
_res = _job._getstring /*String*/ ();
 //BA.debugLineNum = 281;BA.debugLine="Log(\"Response from server: \" & Res)";
anywheresoftware.b4a.keywords.Common.LogImpl("4786437","Response from server: "+_res,0);
 //BA.debugLineNum = 282;BA.debugLine="Dim parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 283;BA.debugLine="parser.Initialize(Res)";
_parser.Initialize(_res);
 //BA.debugLineNum = 284;BA.debugLine="Select job.JobName";
switch (BA.switchObjectToInt(_job._jobname /*String*/ ,BA.NumberToString(_filtrar_empleado))) {
case 0: {
 //BA.debugLineNum = 286;BA.debugLine="Result = parser.NextArray 'returns a list with";
_result = _parser.NextArray();
 //BA.debugLineNum = 287;BA.debugLine="If Result.Size>0 Then";
if (_result.getSize()>0) { 
 //BA.debugLineNum = 288;BA.debugLine="m = Result.Get(0)";
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_result.Get((int) (0))));
 //BA.debugLineNum = 289;BA.debugLine="Contraseña_Real=m.Get(\"Contraseña\")";
_contraseña_real = BA.ObjectToString(_m.Get((Object)("Contraseña")));
 //BA.debugLineNum = 290;BA.debugLine="If Keyword.Text=Contraseña_Real Then";
if ((mostCurrent._keyword.getText()).equals(_contraseña_real)) { 
 //BA.debugLineNum = 291;BA.debugLine="StartActivity(Ppal)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(mostCurrent._ppal.getObject()));
 //BA.debugLineNum = 292;BA.debugLine="Ppal.Num_Usuario=Num_Usuario.Text";
mostCurrent._ppal._num_usuario /*String*/  = mostCurrent._num_usuario.getText();
 //BA.debugLineNum = 293;BA.debugLine="Ppal.Nombre_Usuario= m.Get(\"Nombre_Completo\"";
mostCurrent._ppal._nombre_usuario /*String*/  = BA.ObjectToString(_m.Get((Object)("Nombre_Completo")));
 //BA.debugLineNum = 295;BA.debugLine="Activity.Finish";
mostCurrent._activity.Finish();
 }else {
 //BA.debugLineNum = 298;BA.debugLine="ToastMessageShow(\"La contraseña no es correc";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("La contraseña no es correcta"),anywheresoftware.b4a.keywords.Common.False);
 };
 }else {
 //BA.debugLineNum = 302;BA.debugLine="ToastMessageShow(\"El usuario no existe. Habla";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("El usuario no existe. Habla con el administrador del programa"),anywheresoftware.b4a.keywords.Common.False);
 };
 break; }
}
;
 }else {
 //BA.debugLineNum = 306;BA.debugLine="Log(job.ErrorMessage)";
anywheresoftware.b4a.keywords.Common.LogImpl("4786462",_job._errormessage /*String*/ ,0);
 //BA.debugLineNum = 307;BA.debugLine="ToastMessageShow(\"Error: \" & job.ErrorMessage, T";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Error: "+_job._errormessage /*String*/ ),anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 309;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 311;BA.debugLine="End Sub";
return "";
}
public static String  _keyword_focuschanged(boolean _hasfocus) throws Exception{
anywheresoftware.b4a.objects.drawable.ColorDrawable _colord = null;
 //BA.debugLineNum = 238;BA.debugLine="Private Sub Keyword_FocusChanged (HasFocus As Bool";
 //BA.debugLineNum = 239;BA.debugLine="Dim colord As ColorDrawable";
_colord = new anywheresoftware.b4a.objects.drawable.ColorDrawable();
 //BA.debugLineNum = 240;BA.debugLine="colord.Initialize2(0xfFF1EDEE,45,2dip,0xfF507AE7)";
_colord.Initialize2(((int)0xfff1edee),(int) (45),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (2)),((int)0xff507ae7));
 //BA.debugLineNum = 241;BA.debugLine="PnlEdit2.Background=colord";
mostCurrent._pnledit2.setBackground((android.graphics.drawable.Drawable)(_colord.getObject()));
 //BA.debugLineNum = 242;BA.debugLine="colord.Initialize2(0xfFF1EDEE,45,2dip,Colors.Tran";
_colord.Initialize2(((int)0xfff1edee),(int) (45),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (2)),anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 243;BA.debugLine="PnlEdit1.Background=colord";
mostCurrent._pnledit1.setBackground((android.graphics.drawable.Drawable)(_colord.getObject()));
 //BA.debugLineNum = 245;BA.debugLine="Keyword.HintColor=0xFF505050";
mostCurrent._keyword.setHintColor(((int)0xff505050));
 //BA.debugLineNum = 246;BA.debugLine="Num_Usuario.HintColor=0xFFA1A1A1";
mostCurrent._num_usuario.setHintColor(((int)0xffa1a1a1));
 //BA.debugLineNum = 248;BA.debugLine="Lbledit2.TextColor=0xFF505050";
mostCurrent._lbledit2.setTextColor(((int)0xff505050));
 //BA.debugLineNum = 249;BA.debugLine="LblEdit1.TextColor=0xFFA1A1A1";
mostCurrent._lbledit1.setTextColor(((int)0xffa1a1a1));
 //BA.debugLineNum = 250;BA.debugLine="End Sub";
return "";
}
public static String  _manual_instrucciones_click() throws Exception{
String _filename = "";
anywheresoftware.b4a.objects.IntentWrapper _in = null;
 //BA.debugLineNum = 478;BA.debugLine="Private Sub Manual_Instrucciones_Click";
 //BA.debugLineNum = 479;BA.debugLine="Dim FileName As String = \"Instrucciones_FotoDoc.p";
_filename = "Instrucciones_FotoDoc.pdf";
 //BA.debugLineNum = 480;BA.debugLine="If File.Exists(File.DirAssets, FileName) Then";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename)) { 
 //BA.debugLineNum = 481;BA.debugLine="Try";
try { //BA.debugLineNum = 482;BA.debugLine="File.Copy(File.DirAssets, FileName, Starter.Pro";
anywheresoftware.b4a.keywords.Common.File.Copy(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename,mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_filename);
 //BA.debugLineNum = 483;BA.debugLine="Dim in As Intent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 484;BA.debugLine="in.Initialize(in.ACTION_VIEW, \"\")";
_in.Initialize(_in.ACTION_VIEW,"");
 //BA.debugLineNum = 485;BA.debugLine="Starter.Provider.SetFileUriAsIntentData(in, Fil";
mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._setfileuriasintentdata /*String*/ (_in,_filename);
 //BA.debugLineNum = 488;BA.debugLine="in.SetType(\"application/pdf\")";
_in.SetType("application/pdf");
 //BA.debugLineNum = 489;BA.debugLine="StartActivity(in)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_in.getObject()));
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 491;BA.debugLine="Log(LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("41507341",anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 }else {
 //BA.debugLineNum = 494;BA.debugLine="ToastMessageShow(\"No encuentro el fichero de ayu";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("No encuentro el fichero de ayuda"),anywheresoftware.b4a.keywords.Common.False);
 };
 //BA.debugLineNum = 496;BA.debugLine="End Sub";
return "";
}
public static String  _memoryusage() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
String _text = "";
long _maxmemory = 0L;
long _freememory = 0L;
long _totalmemory = 0L;
long _usedmemory = 0L;
long _totalfree = 0L;
 //BA.debugLineNum = 184;BA.debugLine="Public  Sub MemoryUsage As String";
 //BA.debugLineNum = 185;BA.debugLine="Dim r            As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 186;BA.debugLine="Dim Text        As String";
_text = "";
 //BA.debugLineNum = 188;BA.debugLine="Dim MaxMemory    As Long";
_maxmemory = 0L;
 //BA.debugLineNum = 189;BA.debugLine="Dim FreeMemory   As Long";
_freememory = 0L;
 //BA.debugLineNum = 190;BA.debugLine="Dim TotalMemory As Long";
_totalmemory = 0L;
 //BA.debugLineNum = 191;BA.debugLine="Dim UsedMemory   As Long";
_usedmemory = 0L;
 //BA.debugLineNum = 192;BA.debugLine="Dim TotalFree   As Long";
_totalfree = 0L;
 //BA.debugLineNum = 195;BA.debugLine="r.Target    = r.RunStaticMethod(\"java.lang.Runtim";
_r.Target = _r.RunStaticMethod("java.lang.Runtime","getRuntime",(Object[])(anywheresoftware.b4a.keywords.Common.Null),(String[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 197;BA.debugLine="MaxMemory      = r.RunMethod(\"maxMemory\")";
_maxmemory = BA.ObjectToLongNumber(_r.RunMethod("maxMemory"));
 //BA.debugLineNum = 198;BA.debugLine="FreeMemory    = r.RunMethod(\"freeMemory\")";
_freememory = BA.ObjectToLongNumber(_r.RunMethod("freeMemory"));
 //BA.debugLineNum = 199;BA.debugLine="TotalMemory   = r.RunMethod(\"totalMemory\")";
_totalmemory = BA.ObjectToLongNumber(_r.RunMethod("totalMemory"));
 //BA.debugLineNum = 200;BA.debugLine="UsedMemory   = TotalMemory - FreeMemory";
_usedmemory = (long) (_totalmemory-_freememory);
 //BA.debugLineNum = 201;BA.debugLine="TotalFree   = MaxMemory   - UsedMemory";
_totalfree = (long) (_maxmemory-_usedmemory);
 //BA.debugLineNum = 203;BA.debugLine="Text = \"  Max Memory = \" &NumberFormat2((MaxMemor";
_text = "  Max Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_maxmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB"+anywheresoftware.b4a.keywords.Common.CRLF+" Total Free        = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_totalfree/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB"+anywheresoftware.b4a.keywords.Common.CRLF+" Total Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_totalmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB"+anywheresoftware.b4a.keywords.Common.CRLF+" Used Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_usedmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB"+anywheresoftware.b4a.keywords.Common.CRLF+"  Free Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_freememory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB";
 //BA.debugLineNum = 209;BA.debugLine="Log(\"  Max Memory = \" & NumberFormat2((MaxMemory";
anywheresoftware.b4a.keywords.Common.LogImpl("4458777","  Max Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_maxmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB",0);
 //BA.debugLineNum = 210;BA.debugLine="Log(\"Total Free   = \" & NumberFormat2((UsedMemory";
anywheresoftware.b4a.keywords.Common.LogImpl("4458778","Total Free   = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_usedmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB",0);
 //BA.debugLineNum = 211;BA.debugLine="Log(\"Total Memory = \" & NumberFormat2((TotalMemor";
anywheresoftware.b4a.keywords.Common.LogImpl("4458779","Total Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_totalmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB",0);
 //BA.debugLineNum = 212;BA.debugLine="Log(\" Used Memory = \" & NumberFormat2((UsedMemory";
anywheresoftware.b4a.keywords.Common.LogImpl("4458780"," Used Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_usedmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB",0);
 //BA.debugLineNum = 213;BA.debugLine="Log(\" Free Memory = \" & NumberFormat2((FreeMemory";
anywheresoftware.b4a.keywords.Common.LogImpl("4458781"," Free Memory = "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_freememory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB",0);
 //BA.debugLineNum = 215;BA.debugLine="Mem_Libre.Text=\"Memoria libre/max: \"   & NumberFo";
mostCurrent._mem_libre.setText(BA.ObjectToCharSequence("Memoria libre/max: "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_freememory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB/ "+anywheresoftware.b4a.keywords.Common.NumberFormat2((_maxmemory/(double)(1024*1024)),(int) (1),(int) (2),(int) (2),anywheresoftware.b4a.keywords.Common.True)+" MB"));
 //BA.debugLineNum = 218;BA.debugLine="Return Text";
if (true) return _text;
 //BA.debugLineNum = 219;BA.debugLine="End Sub";
return "";
}
public static String  _novedades_click() throws Exception{
 //BA.debugLineNum = 475;BA.debugLine="Private Sub Novedades_Click";
 //BA.debugLineNum = 476;BA.debugLine="Resumen_Cambios(Starter.Vers)";
_resumen_cambios(mostCurrent._starter._vers /*String*/ );
 //BA.debugLineNum = 477;BA.debugLine="End Sub";
return "";
}
public static String  _num_usuario_focuschanged(boolean _hasfocus) throws Exception{
anywheresoftware.b4a.objects.drawable.ColorDrawable _colord = null;
 //BA.debugLineNum = 251;BA.debugLine="Private Sub Num_Usuario_FocusChanged (HasFocus As";
 //BA.debugLineNum = 252;BA.debugLine="Dim colord As ColorDrawable";
_colord = new anywheresoftware.b4a.objects.drawable.ColorDrawable();
 //BA.debugLineNum = 253;BA.debugLine="colord.Initialize2(0xfFF1EDEE,45,2dip,0xfF507AE7)";
_colord.Initialize2(((int)0xfff1edee),(int) (45),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (2)),((int)0xff507ae7));
 //BA.debugLineNum = 254;BA.debugLine="PnlEdit1.Background=colord";
mostCurrent._pnledit1.setBackground((android.graphics.drawable.Drawable)(_colord.getObject()));
 //BA.debugLineNum = 255;BA.debugLine="colord.Initialize2(0xfFF1EDEE,45,2dip,Colors.Tran";
_colord.Initialize2(((int)0xfff1edee),(int) (45),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (2)),anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 256;BA.debugLine="PnlEdit2.Background=colord";
mostCurrent._pnledit2.setBackground((android.graphics.drawable.Drawable)(_colord.getObject()));
 //BA.debugLineNum = 258;BA.debugLine="Keyword.HintColor=0xFFA1A1A1";
mostCurrent._keyword.setHintColor(((int)0xffa1a1a1));
 //BA.debugLineNum = 259;BA.debugLine="Num_Usuario.HintColor=0xFF505050";
mostCurrent._num_usuario.setHintColor(((int)0xff505050));
 //BA.debugLineNum = 261;BA.debugLine="Lbledit2.TextColor=0xFFA1A1A1";
mostCurrent._lbledit2.setTextColor(((int)0xffa1a1a1));
 //BA.debugLineNum = 262;BA.debugLine="LblEdit1.TextColor=0xFF505050";
mostCurrent._lbledit1.setTextColor(((int)0xff505050));
 //BA.debugLineNum = 263;BA.debugLine="End Sub";
return "";
}

public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        b4a.example.dateutils._process_globals();
main._process_globals();
ppal._process_globals();
starter._process_globals();
b4xcollections._process_globals();
b4xpages._process_globals();
httputils2service._process_globals();
xuiviewsutils._process_globals();
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 17;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 18;BA.debugLine="Public ActionBarHomeClicked As Boolean";
_actionbarhomeclicked = false;
 //BA.debugLineNum = 21;BA.debugLine="Dim Filtrar_Empleado As Int=1";
_filtrar_empleado = (int) (1);
 //BA.debugLineNum = 22;BA.debugLine="Dim ftp As FTP";
_ftp = new anywheresoftware.b4a.net.FTPWrapper();
 //BA.debugLineNum = 24;BA.debugLine="Dim phone As Phone";
_phone = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 25;BA.debugLine="Dim Result As List";
_result = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 26;BA.debugLine="Dim m As Map";
_m = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 27;BA.debugLine="Dim Contraseña_Real As String=\"\"";
_contraseña_real = "";
 //BA.debugLineNum = 28;BA.debugLine="Dim sf As StringFunctions";
_sf = new adr.stringfunctions.stringfunctions();
 //BA.debugLineNum = 29;BA.debugLine="End Sub";
return "";
}
public static String  _resumen_cambios(String _ver) throws Exception{
anywheresoftware.b4a.objects.collections.List _txtlist = null;
int _linea_ini = 0;
int _linea_fin = 0;
int _i = 0;
String _texto_vers = "";
 //BA.debugLineNum = 384;BA.debugLine="Private Sub Resumen_Cambios (Ver As String)";
 //BA.debugLineNum = 385;BA.debugLine="Log(Ver)";
anywheresoftware.b4a.keywords.Common.LogImpl("4983041",_ver,0);
 //BA.debugLineNum = 387;BA.debugLine="Dim txtlist As List=File.ReadList(Provider.Initia";
_txtlist = new anywheresoftware.b4a.objects.collections.List();
_txtlist = anywheresoftware.b4a.keywords.Common.File.ReadList(mostCurrent._provider._initialize /*String*/ (processBA),mostCurrent._starter._nombre_aplicacion /*String*/ +".inf");
 //BA.debugLineNum = 388;BA.debugLine="Dim Linea_Ini As Int=0";
_linea_ini = (int) (0);
 //BA.debugLineNum = 389;BA.debugLine="Dim Linea_Fin As Int=0";
_linea_fin = (int) (0);
 //BA.debugLineNum = 390;BA.debugLine="For i=1 To txtlist.Size-1";
{
final int step5 = 1;
final int limit5 = (int) (_txtlist.getSize()-1);
_i = (int) (1) ;
for (;_i <= limit5 ;_i = _i + step5 ) {
 //BA.debugLineNum = 391;BA.debugLine="Log(txtlist.Get(i) & \"-\" & sf.Left(txtlist.Get(i";
anywheresoftware.b4a.keywords.Common.LogImpl("4983047",BA.ObjectToString(_txtlist.Get(_i))+"-"+_sf._vvv6(BA.ObjectToString(_txtlist.Get(_i)),(long) (7)),0);
 //BA.debugLineNum = 392;BA.debugLine="If Linea_Ini>0 And Linea_Fin=0 And sf.Left(txtli";
if (_linea_ini>0 && _linea_fin==0 && (_sf._vvv6(BA.ObjectToString(_txtlist.Get(_i)),(long) (7))).equals("Version")) { 
_linea_fin = (int) (_i-1);};
 //BA.debugLineNum = 393;BA.debugLine="If txtlist.Get(i)=\"Version \" & Ver Then	Linea_In";
if ((_txtlist.Get(_i)).equals((Object)("Version "+_ver))) { 
_linea_ini = (int) (_i+1);};
 }
};
 //BA.debugLineNum = 395;BA.debugLine="Dim Texto_Vers As String=\"\"";
_texto_vers = "";
 //BA.debugLineNum = 396;BA.debugLine="Log(Linea_Ini & \"-\" & Linea_Fin)";
anywheresoftware.b4a.keywords.Common.LogImpl("4983052",BA.NumberToString(_linea_ini)+"-"+BA.NumberToString(_linea_fin),0);
 //BA.debugLineNum = 397;BA.debugLine="For i=Linea_Ini To Linea_Fin";
{
final int step12 = 1;
final int limit12 = _linea_fin;
_i = _linea_ini ;
for (;_i <= limit12 ;_i = _i + step12 ) {
 //BA.debugLineNum = 398;BA.debugLine="If Texto_Vers=\"\" Then";
if ((_texto_vers).equals("")) { 
 //BA.debugLineNum = 399;BA.debugLine="Texto_Vers=Texto_Vers & txtlist.Get(i)";
_texto_vers = _texto_vers+BA.ObjectToString(_txtlist.Get(_i));
 }else {
 //BA.debugLineNum = 401;BA.debugLine="Texto_Vers=Texto_Vers & CRLF & txtlist.Get(i)";
_texto_vers = _texto_vers+anywheresoftware.b4a.keywords.Common.CRLF+BA.ObjectToString(_txtlist.Get(_i));
 };
 }
};
 //BA.debugLineNum = 404;BA.debugLine="MsgboxAsync(Texto_Vers, \"Novedades de la versión";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence(_texto_vers),BA.ObjectToCharSequence("Novedades de la versión "+_ver),processBA);
 //BA.debugLineNum = 405;BA.debugLine="kvs.Put(\"Nueva_Version\",False)";
mostCurrent._kvs._put /*String*/ ("Nueva_Version",(Object)(anywheresoftware.b4a.keywords.Common.False));
 //BA.debugLineNum = 406;BA.debugLine="End Sub";
return "";
}
public static void  _revisar_nueva_version() throws Exception{
ResumableSub_Revisar_Nueva_Version rsub = new ResumableSub_Revisar_Nueva_Version(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_Revisar_Nueva_Version extends BA.ResumableSub {
public ResumableSub_Revisar_Nueva_Version(b4a.ldm.main parent) {
this.parent = parent;
}
b4a.ldm.main parent;
String _serverpath = "";
boolean _success = false;
anywheresoftware.b4a.objects.collections.List _txtlist = null;
String _s = "";
String _ver = "";
b4a.ldm.b4xdialog _dialog = null;
anywheresoftware.b4a.keywords.Common.ResumableSubWrapper _rs = null;
int _resultado = 0;
boolean _result1 = false;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 342;BA.debugLine="ftp.Initialize(\"FTP\", Starter.ftp_Host, 21, Start";
parent._ftp.Initialize(processBA,"FTP",parent.mostCurrent._starter._ftp_host /*String*/ ,(int) (21),parent.mostCurrent._starter._ftp_usuario /*String*/ ,parent.mostCurrent._starter._ftp_clave /*String*/ );
 //BA.debugLineNum = 343;BA.debugLine="ftp.PassiveMode=True";
parent._ftp.setPassiveMode(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 344;BA.debugLine="ftp.DownloadFile(\"/public_html/Apks/\" & Starter.N";
parent._ftp.DownloadFile(processBA,"/public_html/Apks/"+parent.mostCurrent._starter._nombre_aplicacion /*String*/ +".inf",anywheresoftware.b4a.keywords.Common.False,parent.mostCurrent._provider._sharedfolder /*String*/ ,parent.mostCurrent._starter._nombre_aplicacion /*String*/ +".inf");
 //BA.debugLineNum = 345;BA.debugLine="Wait for FTP_DownloadCompleted(ServerPath As Stri";
anywheresoftware.b4a.keywords.Common.WaitFor("ftp_downloadcompleted", processBA, this, null);
this.state = 25;
return;
case 25:
//C
this.state = 1;
_serverpath = (String) result[0];
_success = (Boolean) result[1];
;
 //BA.debugLineNum = 346;BA.debugLine="If Success=True Then";
if (true) break;

case 1:
//if
this.state = 24;
if (_success==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 3;
}else {
this.state = 23;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 347;BA.debugLine="Dim txtlist As List=File.ReadList(Provider.Initi";
_txtlist = new anywheresoftware.b4a.objects.collections.List();
_txtlist = anywheresoftware.b4a.keywords.Common.File.ReadList(parent.mostCurrent._provider._initialize /*String*/ (processBA),parent.mostCurrent._starter._nombre_aplicacion /*String*/ +".inf");
 //BA.debugLineNum = 348;BA.debugLine="Dim s As String = txtlist.Get(0)		'Primera linea";
_s = BA.ObjectToString(_txtlist.Get((int) (0)));
 //BA.debugLineNum = 349;BA.debugLine="Dim ver As String = sf.Mid(s,(sf.InString(s,\"=\")";
_ver = parent._sf._vvvv5(_s,(int) ((parent._sf._vvv4(_s,"=")+2)),(int) (parent._sf._vvv7(_s)-(parent._sf._vvv4(_s,"=")+1)));
 //BA.debugLineNum = 350;BA.debugLine="Log(\"Version actual:\" & Starter.Vers & \" - Versi";
anywheresoftware.b4a.keywords.Common.LogImpl("4917513","Version actual:"+parent.mostCurrent._starter._vers /*String*/ +" - Versión más reciente:"+_ver,0);
 //BA.debugLineNum = 351;BA.debugLine="If ver<>Starter.Vers Then";
if (true) break;

case 4:
//if
this.state = 21;
if ((_ver).equals(parent.mostCurrent._starter._vers /*String*/ ) == false) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 355;BA.debugLine="Dim Dialog As B4XDialog";
_dialog = new b4a.ldm.b4xdialog();
 //BA.debugLineNum = 356;BA.debugLine="Dialog.Initialize(Activity)";
_dialog._initialize /*String*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._activity.getObject())));
 //BA.debugLineNum = 357;BA.debugLine="Dialog.Title = \"Nueva versión\"";
_dialog._title /*Object*/  = (Object)("Nueva versión");
 //BA.debugLineNum = 358;BA.debugLine="Dim rs As ResumableSub = Dialog.Show(\"Detecto q";
_rs = new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper();
_rs = _dialog._show /*anywheresoftware.b4a.keywords.Common.ResumableSubWrapper*/ ((Object)("Detecto que hay una nueva versión del programa. Es recomendable estar actualizado ¿Quieres instalarla ahora?"),(Object)("Si"),(Object)(""),(Object)("Cancelar"));
 //BA.debugLineNum = 359;BA.debugLine="Wait For (rs) Complete (Resultado As Int)";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _rs);
this.state = 26;
return;
case 26:
//C
this.state = 7;
_resultado = (Integer) result[0];
;
 //BA.debugLineNum = 360;BA.debugLine="If Resultado = xui.DialogResponse_Positive Then";
if (true) break;

case 7:
//if
this.state = 20;
if (_resultado==parent.mostCurrent._xui.DialogResponse_Positive) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 361;BA.debugLine="Wait For (CheckInstallationRequirements) Compl";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _checkinstallationrequirements());
this.state = 27;
return;
case 27:
//C
this.state = 10;
_result1 = (Boolean) result[0];
;
 //BA.debugLineNum = 362;BA.debugLine="If Result1 Then";
if (true) break;

case 10:
//if
this.state = 19;
if (_result1) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 363;BA.debugLine="ftp.Initialize(\"FTP\", Starter.ftp_Host, 21, S";
parent._ftp.Initialize(processBA,"FTP",parent.mostCurrent._starter._ftp_host /*String*/ ,(int) (21),parent.mostCurrent._starter._ftp_usuario /*String*/ ,parent.mostCurrent._starter._ftp_clave /*String*/ );
 //BA.debugLineNum = 364;BA.debugLine="ftp.PassiveMode=True";
parent._ftp.setPassiveMode(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 365;BA.debugLine="ftp.DownloadFile(\"/public_html/Apks/\" & Start";
parent._ftp.DownloadFile(processBA,"/public_html/Apks/"+parent.mostCurrent._starter._nombre_aplicacion /*String*/ +".apk",anywheresoftware.b4a.keywords.Common.False,parent.mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,parent.mostCurrent._starter._nombre_aplicacion /*String*/ +".apk");
 //BA.debugLineNum = 366;BA.debugLine="ProgressDialogShow(\"Encontrada una nueva vers";
anywheresoftware.b4a.keywords.Common.ProgressDialogShow(mostCurrent.activityBA,BA.ObjectToCharSequence("Encontrada una nueva versión del programa. Procediendo a su descarga"));
 //BA.debugLineNum = 367;BA.debugLine="Wait for FTP_DownloadCompleted(ServerPath As";
anywheresoftware.b4a.keywords.Common.WaitFor("ftp_downloadcompleted", processBA, this, null);
this.state = 28;
return;
case 28:
//C
this.state = 13;
_serverpath = (String) result[0];
_success = (Boolean) result[1];
;
 //BA.debugLineNum = 368;BA.debugLine="If Success=True Then";
if (true) break;

case 13:
//if
this.state = 18;
if (_success==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 15;
}else {
this.state = 17;
}if (true) break;

case 15:
//C
this.state = 18;
 //BA.debugLineNum = 369;BA.debugLine="kvs.Put(\"Nueva_Version\",True)		'Para avisar";
parent.mostCurrent._kvs._put /*String*/ ("Nueva_Version",(Object)(anywheresoftware.b4a.keywords.Common.True));
 //BA.debugLineNum = 370;BA.debugLine="SendInstallIntent (Starter.Nombre_Aplicacion";
_sendinstallintent(parent.mostCurrent._starter._nombre_aplicacion /*String*/ +".apk");
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 374;BA.debugLine="ToastMessageShow(\"Ha habido algún problema c";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Ha habido algún problema con la descarga del archivo. Apaga la conexión de datos y vuélvela a encender"),anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 18:
//C
this.state = 19;
;
 if (true) break;

case 19:
//C
this.state = 20;
;
 if (true) break;

case 20:
//C
this.state = 21;
;
 if (true) break;

case 21:
//C
this.state = 24;
;
 if (true) break;

case 23:
//C
this.state = 24;
 //BA.debugLineNum = 380;BA.debugLine="ToastMessageShow(\"No consigo conectar con el ser";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("No consigo conectar con el servidor. Prueba a apagar y encender los datos y vuelve a ejecutar la aplicación"),anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 24:
//C
this.state = -1;
;
 //BA.debugLineNum = 383;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _complete(int _resultado) throws Exception{
}
public static String  _sendinstallintent(String _fichero) throws Exception{
String _apkname = "";
anywheresoftware.b4a.objects.IntentWrapper _i = null;
 //BA.debugLineNum = 460;BA.debugLine="Private Sub SendInstallIntent (Fichero As String)";
 //BA.debugLineNum = 461;BA.debugLine="Dim ApkName As String = Fichero";
_apkname = _fichero;
 //BA.debugLineNum = 462;BA.debugLine="Log(ApkName)";
anywheresoftware.b4a.keywords.Common.LogImpl("41376258",_apkname,0);
 //BA.debugLineNum = 464;BA.debugLine="Dim i As Intent";
_i = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 465;BA.debugLine="If phone.SdkVersion >= 24 Then";
if (_phone.getSdkVersion()>=24) { 
 //BA.debugLineNum = 466;BA.debugLine="i.Initialize(\"android.intent.action.INSTALL_PACK";
_i.Initialize("android.intent.action.INSTALL_PACKAGE",BA.ObjectToString(mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._getfileuri /*Object*/ (_apkname)));
 //BA.debugLineNum = 467;BA.debugLine="i.Flags = Bit.Or(i.Flags, 1) 'FLAG_GRANT_READ_UR";
_i.setFlags(anywheresoftware.b4a.keywords.Common.Bit.Or(_i.getFlags(),(int) (1)));
 }else {
 //BA.debugLineNum = 469;BA.debugLine="i.Initialize(i.ACTION_VIEW, \"file://\" & File.Com";
_i.Initialize(_i.ACTION_VIEW,"file://"+anywheresoftware.b4a.keywords.Common.File.Combine(mostCurrent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_apkname));
 //BA.debugLineNum = 470;BA.debugLine="i.SetType(\"application/vnd.android.package-archi";
_i.SetType("application/vnd.android.package-archive");
 };
 //BA.debugLineNum = 472;BA.debugLine="StartActivity(i)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_i.getObject()));
 //BA.debugLineNum = 473;BA.debugLine="End Sub";
return "";
}
public static String  _setbuttontintlist(anywheresoftware.b4a.objects.ConcreteViewWrapper _view,int _disabled,int _enabled) throws Exception{
int[][] _states = null;
anywheresoftware.b4a.objects.drawable.StateListDrawable _sd = null;
int[] _color = null;
anywheresoftware.b4j.object.JavaObject _csl = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 161;BA.debugLine="Sub SetButtonTintList(View As View, Disabled As In";
 //BA.debugLineNum = 162;BA.debugLine="Dim States(2,1) As Int";
_states = new int[(int) (2)][];
{
int d0 = _states.length;
int d1 = (int) (1);
for (int i0 = 0;i0 < d0;i0++) {
_states[i0] = new int[d1];
}
}
;
 //BA.debugLineNum = 163;BA.debugLine="Dim sd As StateListDrawable 'ignore";
_sd = new anywheresoftware.b4a.objects.drawable.StateListDrawable();
 //BA.debugLineNum = 164;BA.debugLine="States(0, 0) = sd.State_Enabled";
_states[(int) (0)][(int) (0)] = _sd.State_Enabled;
 //BA.debugLineNum = 165;BA.debugLine="States(1, 0) = sd.State_Disabled";
_states[(int) (1)][(int) (0)] = _sd.State_Disabled;
 //BA.debugLineNum = 166;BA.debugLine="Dim Color(2) As Int = Array As Int(Enabled, Disab";
_color = new int[]{_enabled,_disabled};
 //BA.debugLineNum = 167;BA.debugLine="Dim CSL As JavaObject";
_csl = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 168;BA.debugLine="CSL.InitializeNewInstance(\"android.content.res.Co";
_csl.InitializeNewInstance("android.content.res.ColorStateList",new Object[]{(Object)(_states),(Object)(_color)});
 //BA.debugLineNum = 169;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 170;BA.debugLine="jo.InitializeStatic(\"android.support.v4.widget.Co";
_jo.InitializeStatic("androidx.core.widget.CompoundButtonCompat");
 //BA.debugLineNum = 171;BA.debugLine="jo.RunMethod(\"setButtonTintList\", Array(View, CSL";
_jo.RunMethod("setButtonTintList",new Object[]{(Object)(_view.getObject()),(Object)(_csl.getObject())});
 //BA.debugLineNum = 172;BA.debugLine="End Sub";
return "";
}
}
