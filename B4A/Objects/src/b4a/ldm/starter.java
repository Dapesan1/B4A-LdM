package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class starter extends android.app.Service{
	public static class starter_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (starter) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, starter.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, true, BA.class);
		}

	}
    static starter mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return starter.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "b4a.ldm", "b4a.ldm.starter");
            if (BA.isShellModeRuntimeCheck(processBA)) {
                processBA.raiseEvent2(null, true, "SHELL", false);
		    }
            try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals").invoke(null, null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            processBA.loadHtSubs(this.getClass());
            ServiceHelper.init();
        }
        _service = new ServiceHelper(this);
        processBA.service = this;
        
        if (BA.isShellModeRuntimeCheck(processBA)) {
			processBA.raiseEvent2(null, true, "CREATE", true, "b4a.ldm.starter", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!true && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (starter) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (true) {
			if (ServiceHelper.StarterHelper.runWaitForLayouts() == false) {
                BA.LogInfo("stopping spontaneous created service");
                stopSelf();
            }
		}
    }
		@Override
	public void onStart(android.content.Intent intent, int startId) {
		onStartCommand(intent, 0, 0);
    }
    @Override
    public int onStartCommand(final android.content.Intent intent, int flags, int startId) {
    	if (ServiceHelper.StarterHelper.onStartCommand(processBA, new Runnable() {
            public void run() {
                handleStart(intent);
            }}))
			;
		else {
			ServiceHelper.StarterHelper.addWaitForLayout (new Runnable() {
				public void run() {
                    processBA.setActivityPaused(false);
                    BA.LogInfo("** Service (starter) Create **");
                    processBA.raiseEvent(null, "service_create");
					handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
				}
			});
		}
        processBA.runHook("onstartcommand", this, new Object[] {intent, flags, startId});
		return android.app.Service.START_NOT_STICKY;
    }
    public void onTaskRemoved(android.content.Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (true)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (starter) Start **");
    	java.lang.reflect.Method startEvent = processBA.htSubs.get("service_start");
    	if (startEvent != null) {
    		if (startEvent.getParameterTypes().length > 0) {
    			anywheresoftware.b4a.objects.IntentWrapper iw = ServiceHelper.StarterHelper.handleStartIntent(intent, _service, processBA);
    			processBA.raiseEvent(null, "service_start", iw);
    		}
    		else {
    			processBA.raiseEvent(null, "service_start");
    		}
    	}
    }

	public void onTimeout(int startId) {
        BA.LogInfo("** Service (starter) Timeout **");
        anywheresoftware.b4a.objects.collections.Map params = new anywheresoftware.b4a.objects.collections.Map();
        params.Initialize();
        params.Put("StartId", startId);
        processBA.raiseEvent(null, "service_timeout", params);
            
    }
	@Override
	public void onDestroy() {
        super.onDestroy();
        if (true) {
            BA.LogInfo("** Service (starter) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (starter) Destroy **");
		    processBA.raiseEvent(null, "service_destroy");
            processBA.service = null;
		    mostCurrent = null;
		    processBA.setActivityPaused(true);
            processBA.runHook("ondestroy", this, null);
        }
	}

@Override
	public android.os.IBinder onBind(android.content.Intent intent) {
		return null;
	}public anywheresoftware.b4a.keywords.Common __c = null;
public static b4a.ldm.fileprovider _provider = null;
public static b4a.ldm.googleauthorization _googleauth = null;
public static b4a.ldm.googleoauth2 _oauth2 = null;
public static String _clientid = "";
public static anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
public static anywheresoftware.b4a.net.FTPWrapper _ftp = null;
public static String _nombre_aplicacion = "";
public static String _vers = "";
public static String _empresa = "";
public static String _enlace_php = "";
public static String _bd_ldm = "";
public static String _bd_empleados = "";
public static String _hcon_ldm = "";
public static String _bd_movs_cabecera = "";
public static String _bd_movs_lineas = "";
public static String _ftp_host = "";
public static String _ftp_usuario = "";
public static String _ftp_clave = "";
public static String _ftp_ruta_planos = "";
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public static boolean  _application_error(anywheresoftware.b4a.objects.B4AException _error,String _stacktrace) throws Exception{
 //BA.debugLineNum = 74;BA.debugLine="Sub Application_Error (Error As Exception, StackTr";
 //BA.debugLineNum = 75;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 76;BA.debugLine="End Sub";
return false;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 15;BA.debugLine="Private Provider As FileProvider";
_provider = new b4a.ldm.fileprovider();
 //BA.debugLineNum = 16;BA.debugLine="Public GoogleAuth As GoogleAuthorization	'Novedad";
_googleauth = new b4a.ldm.googleauthorization();
 //BA.debugLineNum = 17;BA.debugLine="Public oauth2 As GoogleOAuth2";
_oauth2 = new b4a.ldm.googleoauth2();
 //BA.debugLineNum = 18;BA.debugLine="Public ClientId As String = \"986980711708-vkbfr74";
_clientid = "986980711708-vkbfr74a1c60g0liocpb0a81atsf7eec.apps.googleusercontent.com";
 //BA.debugLineNum = 19;BA.debugLine="Public rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 20;BA.debugLine="Public Provider As FileProvider";
_provider = new b4a.ldm.fileprovider();
 //BA.debugLineNum = 21;BA.debugLine="Dim ftp As FTP";
_ftp = new anywheresoftware.b4a.net.FTPWrapper();
 //BA.debugLineNum = 23;BA.debugLine="Dim Nombre_Aplicacion As String=\"LdM\"";
_nombre_aplicacion = "LdM";
 //BA.debugLineNum = 24;BA.debugLine="Dim Vers As String=\"1.00\"";
_vers = "1.00";
 //BA.debugLineNum = 25;BA.debugLine="Dim Empresa As String=\"Equimodal\"";
_empresa = "Equimodal";
 //BA.debugLineNum = 26;BA.debugLine="Dim Enlace_Php As String=\"https://equimodal.cloud";
_enlace_php = "https://equimodal.cloud/Almacen.php";
 //BA.debugLineNum = 27;BA.debugLine="Dim BD_LdM As String=\"LdM\"";
_bd_ldm = "LdM";
 //BA.debugLineNum = 28;BA.debugLine="Dim BD_Empleados As String=\"Empleados\"";
_bd_empleados = "Empleados";
 //BA.debugLineNum = 29;BA.debugLine="Dim HCon_LdM As String=\"HCon_LdM\"";
_hcon_ldm = "HCon_LdM";
 //BA.debugLineNum = 32;BA.debugLine="Dim BD_Movs_Cabecera As String=\"Movs_Cabecera\"";
_bd_movs_cabecera = "Movs_Cabecera";
 //BA.debugLineNum = 33;BA.debugLine="Dim BD_Movs_Lineas As String=\"Movs_Lineas\"";
_bd_movs_lineas = "Movs_Lineas";
 //BA.debugLineNum = 35;BA.debugLine="Dim ftp_Host As String=\"equimodal.cloud\"";
_ftp_host = "equimodal.cloud";
 //BA.debugLineNum = 36;BA.debugLine="Dim ftp_Usuario As String=\"u466957278.dapesan\"";
_ftp_usuario = "u466957278.dapesan";
 //BA.debugLineNum = 37;BA.debugLine="Dim ftp_Clave As String=\"Equimodal1975\"";
_ftp_clave = "Equimodal1975";
 //BA.debugLineNum = 39;BA.debugLine="Dim ftp_Ruta_Planos As String=\"/Planos/\"";
_ftp_ruta_planos = "/Planos/";
 //BA.debugLineNum = 55;BA.debugLine="End Sub";
return "";
}
public static void  _send(b4a.ldm.mailcreator _msg) throws Exception{
ResumableSub_Send rsub = new ResumableSub_Send(null,_msg);
rsub.resume(processBA, null);
}
public static class ResumableSub_Send extends BA.ResumableSub {
public ResumableSub_Send(b4a.ldm.starter parent,b4a.ldm.mailcreator _msg) {
this.parent = parent;
this._msg = _msg;
}
b4a.ldm.starter parent;
b4a.ldm.mailcreator _msg;
boolean _success = false;
String _token = "";
b4a.ldm.httpjob _j = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 220;BA.debugLine="oauth2.GetAccessToken";
parent._oauth2._getaccesstoken /*String*/ ();
 //BA.debugLineNum = 221;BA.debugLine="Wait For OAuth2_AccessTokenAvailable (Success As";
anywheresoftware.b4a.keywords.Common.WaitFor("oauth2_accesstokenavailable", processBA, this, null);
this.state = 13;
return;
case 13:
//C
this.state = 1;
_success = (Boolean) result[0];
_token = (String) result[1];
;
 //BA.debugLineNum = 222;BA.debugLine="If Success = False Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_success==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 223;BA.debugLine="Log(\"Error accessing account.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45308420","Error accessing account.",0);
 //BA.debugLineNum = 224;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 226;BA.debugLine="Log(\"Token success true\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45308423","Token success true",0);
 if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 228;BA.debugLine="Dim j As HttpJob";
_j = new b4a.ldm.httpjob();
 //BA.debugLineNum = 229;BA.debugLine="j.Initialize(\"\", Me)";
_j._initialize /*String*/ (processBA,"",starter.getObject());
 //BA.debugLineNum = 230;BA.debugLine="j.PostString(\"https://www.googleapis.com/upload/g";
_j._poststring /*String*/ ("https://www.googleapis.com/upload/gmail/v1/users/me/messages/send?uploadType=multipart",_msg._tostring /*String*/ ());
 //BA.debugLineNum = 231;BA.debugLine="j.GetRequest.SetHeader(\"Authorization\", \"Bearer \"";
_j._getrequest /*anywheresoftware.b4h.okhttp.OkHttpClientWrapper.OkHttpRequest*/ ().SetHeader("Authorization","Bearer "+_token);
 //BA.debugLineNum = 232;BA.debugLine="j.GetRequest.SetContentType(\"message/rfc822\")";
_j._getrequest /*anywheresoftware.b4h.okhttp.OkHttpClientWrapper.OkHttpRequest*/ ().SetContentType("message/rfc822");
 //BA.debugLineNum = 234;BA.debugLine="Wait For (j) JobDone(j As HttpJob)";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, this, (Object)(_j));
this.state = 14;
return;
case 14:
//C
this.state = 7;
_j = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 235;BA.debugLine="If j.Success Then";
if (true) break;

case 7:
//if
this.state = 12;
if (_j._success /*boolean*/ ) { 
this.state = 9;
}else {
this.state = 11;
}if (true) break;

case 9:
//C
this.state = 12;
 //BA.debugLineNum = 236;BA.debugLine="Log(\"Mail sent successfully\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45308433","Mail sent successfully",0);
 //BA.debugLineNum = 237;BA.debugLine="Log(j.GetString)";
anywheresoftware.b4a.keywords.Common.LogImpl("45308434",_j._getstring /*String*/ (),0);
 //BA.debugLineNum = 238;BA.debugLine="ToastMessageShow(\"Mensaje enviado\", True)";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Mensaje enviado"),anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 241;BA.debugLine="Log(\"Failed to send mail.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45308438","Failed to send mail.",0);
 //BA.debugLineNum = 242;BA.debugLine="ToastMessageShow(\"Algo ha fallado. No ha sido en";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Algo ha fallado. No ha sido enviado el mensaje"),anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 12:
//C
this.state = -1;
;
 //BA.debugLineNum = 244;BA.debugLine="j.Release";
_j._release /*String*/ ();
 //BA.debugLineNum = 245;BA.debugLine="Log(\"Done!!!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45308442","Done!!!",0);
 //BA.debugLineNum = 246;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _oauth2_accesstokenavailable(boolean _success,String _token) throws Exception{
}
public static void  _jobdone(b4a.ldm.httpjob _j) throws Exception{
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 57;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 60;BA.debugLine="GoogleAuth.Initialize	'Novedad GMAIL";
_googleauth._initialize /*String*/ (processBA);
 //BA.debugLineNum = 61;BA.debugLine="oauth2.Initialize(Ppal, \"oauth2\", ClientId, \"http";
_oauth2._initialize /*String*/ (processBA,(Object)(mostCurrent._ppal.getObject()),"oauth2",_clientid,"https://www.googleapis.com/auth/gmail.send");
 //BA.debugLineNum = 62;BA.debugLine="Provider.Initialize";
_provider._initialize /*String*/ (processBA);
 //BA.debugLineNum = 63;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 78;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 80;BA.debugLine="End Sub";
return "";
}
public static String  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 65;BA.debugLine="Sub Service_Start (StartingIntent As Intent)";
 //BA.debugLineNum = 66;BA.debugLine="Service.StopAutomaticForeground 'Starter service";
mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 67;BA.debugLine="End Sub";
return "";
}
public static String  _service_taskremoved() throws Exception{
 //BA.debugLineNum = 69;BA.debugLine="Sub Service_TaskRemoved";
 //BA.debugLineNum = 71;BA.debugLine="End Sub";
return "";
}
public static String  _setbackgroundtintlist(anywheresoftware.b4a.objects.ConcreteViewWrapper _view,int _active,int _enabled) throws Exception{
int[][] _states = null;
int[] _color = null;
anywheresoftware.b4j.object.JavaObject _csl = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 94;BA.debugLine="Sub SetBackgroundTintList(View As View,Active As I";
 //BA.debugLineNum = 95;BA.debugLine="Dim States(2,1) As Int";
_states = new int[(int) (2)][];
{
int d0 = _states.length;
int d1 = (int) (1);
for (int i0 = 0;i0 < d0;i0++) {
_states[i0] = new int[d1];
}
}
;
 //BA.debugLineNum = 96;BA.debugLine="States(0,0) = 16842908     'Active";
_states[(int) (0)][(int) (0)] = (int) (16842908);
 //BA.debugLineNum = 97;BA.debugLine="States(1,0) = 16842910    'Enabled";
_states[(int) (1)][(int) (0)] = (int) (16842910);
 //BA.debugLineNum = 98;BA.debugLine="Dim Color(2) As Int = Array As Int(Active,Enabled";
_color = new int[]{_active,_enabled};
 //BA.debugLineNum = 99;BA.debugLine="Dim CSL As JavaObject";
_csl = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 100;BA.debugLine="CSL.InitializeNewInstance(\"android.content.res.Co";
_csl.InitializeNewInstance("android.content.res.ColorStateList",new Object[]{(Object)(_states),(Object)(_color)});
 //BA.debugLineNum = 101;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 102;BA.debugLine="jo.InitializeStatic(\"android.support.v4.view.View";
_jo.InitializeStatic("androidx.core.view.ViewCompat");
 //BA.debugLineNum = 103;BA.debugLine="jo.RunMethod(\"setBackgroundTintList\", Array(View,";
_jo.RunMethod("setBackgroundTintList",new Object[]{(Object)(_view.getObject()),(Object)(_csl.getObject())});
 //BA.debugLineNum = 104;BA.debugLine="End Sub";
return "";
}
public static String  _setbuttontintlist(anywheresoftware.b4a.objects.ConcreteViewWrapper _view,int _disabled,int _enabled) throws Exception{
int[][] _states = null;
anywheresoftware.b4a.objects.drawable.StateListDrawable _sd = null;
int[] _color = null;
anywheresoftware.b4j.object.JavaObject _csl = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 82;BA.debugLine="Public Sub SetButtonTintList(View As View, Disable";
 //BA.debugLineNum = 83;BA.debugLine="Dim States(2,1) As Int";
_states = new int[(int) (2)][];
{
int d0 = _states.length;
int d1 = (int) (1);
for (int i0 = 0;i0 < d0;i0++) {
_states[i0] = new int[d1];
}
}
;
 //BA.debugLineNum = 84;BA.debugLine="Dim sd As StateListDrawable 'ignore";
_sd = new anywheresoftware.b4a.objects.drawable.StateListDrawable();
 //BA.debugLineNum = 85;BA.debugLine="States(0, 0) = sd.State_Enabled";
_states[(int) (0)][(int) (0)] = _sd.State_Enabled;
 //BA.debugLineNum = 86;BA.debugLine="States(1, 0) = sd.State_Disabled";
_states[(int) (1)][(int) (0)] = _sd.State_Disabled;
 //BA.debugLineNum = 87;BA.debugLine="Dim Color(2) As Int = Array As Int(Enabled, Disab";
_color = new int[]{_enabled,_disabled};
 //BA.debugLineNum = 88;BA.debugLine="Dim CSL As JavaObject";
_csl = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 89;BA.debugLine="CSL.InitializeNewInstance(\"android.content.res.Co";
_csl.InitializeNewInstance("android.content.res.ColorStateList",new Object[]{(Object)(_states),(Object)(_color)});
 //BA.debugLineNum = 90;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 91;BA.debugLine="jo.InitializeStatic(\"android.support.v4.widget.Co";
_jo.InitializeStatic("androidx.core.widget.CompoundButtonCompat");
 //BA.debugLineNum = 92;BA.debugLine="jo.RunMethod(\"setButtonTintList\", Array(View, CSL";
_jo.RunMethod("setButtonTintList",new Object[]{(Object)(_view.getObject()),(Object)(_csl.getObject())});
 //BA.debugLineNum = 93;BA.debugLine="End Sub";
return "";
}
}
