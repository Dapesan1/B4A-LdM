package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class googleauthorization extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.googleauthorization");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.googleauthorization.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4j.object.JavaObject _authorizationclient = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public Object _ion = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public static class _authorizationresult{
public boolean IsInitialized;
public boolean ResolutionNeeded;
public String Token;
public String Error;
public boolean Success;
public anywheresoftware.b4j.object.JavaObject Result;
public void Initialize() {
IsInitialized = true;
ResolutionNeeded = false;
Token = "";
Error = "";
Success = false;
Result = new anywheresoftware.b4j.object.JavaObject();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _authorizemaybeautomatic(anywheresoftware.b4a.objects.collections.List _scopes) throws Exception{
ResumableSub_AuthorizeMaybeAutomatic rsub = new ResumableSub_AuthorizeMaybeAutomatic(this,_scopes);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_AuthorizeMaybeAutomatic extends BA.ResumableSub {
public ResumableSub_AuthorizeMaybeAutomatic(b4a.ldm.googleauthorization parent,anywheresoftware.b4a.objects.collections.List _scopes) {
this.parent = parent;
this._scopes = _scopes;
}
b4a.ldm.googleauthorization parent;
anywheresoftware.b4a.objects.collections.List _scopes;
anywheresoftware.b4j.object.JavaObject _authorizationrequest = null;
anywheresoftware.b4a.objects.collections.List _scoresconverted = null;
String _s = "";
anywheresoftware.b4j.object.JavaObject _scope = null;
anywheresoftware.b4j.object.JavaObject _task = null;
anywheresoftware.b4j.object.JavaObject _authorizationresult = null;
anywheresoftware.b4a.BA.IterableList group3;
int index3;
int groupLen3;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 18;BA.debugLine="Dim AuthorizationRequest As JavaObject";
_authorizationrequest = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 19;BA.debugLine="Dim ScoresConverted As List = B4XCollections.Crea";
_scoresconverted = new anywheresoftware.b4a.objects.collections.List();
_scoresconverted = parent._b4xcollections._createlist /*anywheresoftware.b4a.objects.collections.List*/ (parent.getActivityBA(),(anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(parent.__c.Null)));
 //BA.debugLineNum = 20;BA.debugLine="For Each s As String In Scopes";
if (true) break;

case 1:
//for
this.state = 4;
group3 = _scopes;
index3 = 0;
groupLen3 = group3.getSize();
this.state = 20;
if (true) break;

case 20:
//C
this.state = 4;
if (index3 < groupLen3) {
this.state = 3;
_s = BA.ObjectToString(group3.Get(index3));}
if (true) break;

case 21:
//C
this.state = 20;
index3++;
if (true) break;

case 3:
//C
this.state = 21;
 //BA.debugLineNum = 21;BA.debugLine="Dim scope As JavaObject";
_scope = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 22;BA.debugLine="scope.InitializeNewInstance(\"com/google/android/";
_scope.InitializeNewInstance("com/google/android/gms/common/api/Scope".replace("/","."),new Object[]{(Object)(_s)});
 //BA.debugLineNum = 23;BA.debugLine="ScoresConverted.Add(scope)";
_scoresconverted.Add((Object)(_scope.getObject()));
 if (true) break;
if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 25;BA.debugLine="AuthorizationRequest = AuthorizationRequest.Initi";
_authorizationrequest = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_authorizationrequest.InitializeNewInstance("com.google.android.gms.auth.api.identity.AuthorizationRequest$Builder",(Object[])(parent.__c.Null)).RunMethodJO("setRequestedScopes",new Object[]{(Object)(_scoresconverted.getObject())}).RunMethod("build",(Object[])(parent.__c.Null))));
 //BA.debugLineNum = 27;BA.debugLine="Dim task As JavaObject = AuthorizationClient.RunM";
_task = new anywheresoftware.b4j.object.JavaObject();
_task = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(parent._authorizationclient.RunMethod("authorize",new Object[]{(Object)(_authorizationrequest.getObject())})));
 //BA.debugLineNum = 28;BA.debugLine="Do While task.RunMethod(\"isComplete\", Null).As(Bo";
if (true) break;

case 5:
//do while
this.state = 8;
while ((BA.ObjectToBoolean(_task.RunMethod("isComplete",(Object[])(parent.__c.Null))))==parent.__c.False) {
this.state = 7;
if (true) break;
}
if (true) break;

case 7:
//C
this.state = 5;
 //BA.debugLineNum = 29;BA.debugLine="Sleep(50)";
parent.__c.Sleep(ba,this,(int) (50));
this.state = 22;
return;
case 22:
//C
this.state = 5;
;
 if (true) break;
;
 //BA.debugLineNum = 31;BA.debugLine="If task.RunMethod(\"isSuccessful\", Null) Then";

case 8:
//if
this.state = 19;
if (BA.ObjectToBoolean(_task.RunMethod("isSuccessful",(Object[])(parent.__c.Null)))) { 
this.state = 10;
}else {
this.state = 18;
}if (true) break;

case 10:
//C
this.state = 11;
 //BA.debugLineNum = 32;BA.debugLine="Dim AuthorizationResult As JavaObject = task.Run";
_authorizationresult = new anywheresoftware.b4j.object.JavaObject();
_authorizationresult = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_task.RunMethod("getResult",(Object[])(parent.__c.Null))));
 //BA.debugLineNum = 33;BA.debugLine="If AuthorizationResult.RunMethod(\"hasResolution\"";
if (true) break;

case 11:
//if
this.state = 16;
if ((BA.ObjectToBoolean(_authorizationresult.RunMethod("hasResolution",(Object[])(parent.__c.Null))))) { 
this.state = 13;
}else {
this.state = 15;
}if (true) break;

case 13:
//C
this.state = 16;
 //BA.debugLineNum = 34;BA.debugLine="Return CreateAuthorizationResult(True, \"\", \"\",";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createauthorizationresult(parent.__c.True,"","",parent.__c.True,_authorizationresult)));return;};
 if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 36;BA.debugLine="Return CreateAuthorizationResult(False, Authori";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createauthorizationresult(parent.__c.False,BA.ObjectToString(_authorizationresult.RunMethod("getAccessToken",(Object[])(parent.__c.Null))),"",parent.__c.True,_authorizationresult)));return;};
 if (true) break;

case 16:
//C
this.state = 19;
;
 if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 39;BA.debugLine="Return CreateAuthorizationResult(False, \"\", task";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createauthorizationresult(parent.__c.False,"",BA.ObjectToString(_task.RunMethod("getException",(Object[])(parent.__c.Null))),parent.__c.False,(anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(parent.__c.Null)))));return;};
 if (true) break;

case 19:
//C
this.state = -1;
;
 //BA.debugLineNum = 41;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _authorizerequestaccess(b4a.ldm.googleauthorization._authorizationresult _result) throws Exception{
ResumableSub_AuthorizeRequestAccess rsub = new ResumableSub_AuthorizeRequestAccess(this,_result);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_AuthorizeRequestAccess extends BA.ResumableSub {
public ResumableSub_AuthorizeRequestAccess(b4a.ldm.googleauthorization parent,b4a.ldm.googleauthorization._authorizationresult _result) {
this.parent = parent;
this._result = _result;
}
b4a.ldm.googleauthorization parent;
b4a.ldm.googleauthorization._authorizationresult _result;
anywheresoftware.b4j.object.JavaObject _intentsender = null;
String _methodname = "";
Object[] _args = null;
anywheresoftware.b4j.object.JavaObject _result2 = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 45;BA.debugLine="Dim IntentSender As JavaObject = Result.Result.Ru";
_intentsender = new anywheresoftware.b4j.object.JavaObject();
_intentsender = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_result.Result /*anywheresoftware.b4j.object.JavaObject*/ .RunMethodJO("getPendingIntent",(Object[])(parent.__c.Null)).RunMethod("getIntentSender",(Object[])(parent.__c.Null))));
 //BA.debugLineNum = 47;BA.debugLine="StartIntentSenderForResult(IntentSender)";
parent._startintentsenderforresult((Object)(_intentsender.getObject()));
 //BA.debugLineNum = 48;BA.debugLine="Wait For ion_Event(MethodName As String, Args() A";
parent.__c.WaitFor("ion_event", ba, this, null);
this.state = 7;
return;
case 7:
//C
this.state = 1;
_methodname = (String) result[0];
_args = (Object[]) result[1];
;
 //BA.debugLineNum = 49;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 6;
this.catchState = 5;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 6;
this.catchState = 5;
 //BA.debugLineNum = 50;BA.debugLine="Dim Result2 As JavaObject = AuthorizationClient.";
_result2 = new anywheresoftware.b4j.object.JavaObject();
_result2 = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(parent._authorizationclient.RunMethod("getAuthorizationResultFromIntent",new Object[]{_args[(int) (1)]})));
 //BA.debugLineNum = 51;BA.debugLine="Return CreateAuthorizationResult(False, Result2.";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createauthorizationresult(parent.__c.False,BA.ObjectToString(_result2.RunMethod("getAccessToken",(Object[])(parent.__c.Null))),"",parent.__c.True,_result2)));return;};
 if (true) break;

case 5:
//C
this.state = 6;
this.catchState = 0;
 //BA.debugLineNum = 53;BA.debugLine="Log(LastException)";
parent.__c.LogImpl("45636105",BA.ObjectToString(parent.__c.LastException(parent.getActivityBA())),0);
 //BA.debugLineNum = 54;BA.debugLine="Return CreateAuthorizationResult(False, \"\", Last";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createauthorizationresult(parent.__c.False,"",BA.ObjectToString(parent.__c.LastException(parent.getActivityBA())),parent.__c.False,(anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(parent.__c.Null)))));return;};
 if (true) break;
if (true) break;

case 6:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 56;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
ba.setLastException(e0);}
            }
        }
    }
}
public void  _ion_event(String _methodname,Object[] _args) throws Exception{
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private  AuthorizationClient As JavaObject";
_authorizationclient = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 3;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 4;BA.debugLine="Private ion As Object";
_ion = new Object();
 //BA.debugLineNum = 5;BA.debugLine="Type AuthorizationResult (ResolutionNeeded As Boo";
;
 //BA.debugLineNum = 6;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _cleartoken(String _token) throws Exception{
ResumableSub_ClearToken rsub = new ResumableSub_ClearToken(this,_token);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_ClearToken extends BA.ResumableSub {
public ResumableSub_ClearToken(b4a.ldm.googleauthorization parent,String _token) {
this.parent = parent;
this._token = _token;
}
b4a.ldm.googleauthorization parent;
String _token;
anywheresoftware.b4j.object.JavaObject _cleartokenrequest = null;
anywheresoftware.b4j.object.JavaObject _task = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 75;BA.debugLine="Dim ClearTokenRequest As JavaObject";
_cleartokenrequest = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 76;BA.debugLine="ClearTokenRequest = ClearTokenRequest.InitializeS";
_cleartokenrequest = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cleartokenrequest.InitializeStatic("com/google/android/gms/auth/api/identity/ClearTokenRequest".replace("/",".")).RunMethodJO("builder",(Object[])(parent.__c.Null)).RunMethodJO("setToken",new Object[]{(Object)(_token)}).RunMethod("build",(Object[])(parent.__c.Null))));
 //BA.debugLineNum = 79;BA.debugLine="Dim task As JavaObject = AuthorizationClient.RunM";
_task = new anywheresoftware.b4j.object.JavaObject();
_task = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(parent._authorizationclient.RunMethod("clearToken",new Object[]{(Object)(_cleartokenrequest.getObject())})));
 //BA.debugLineNum = 80;BA.debugLine="Do While task.RunMethod(\"isComplete\", Null).As(Bo";
if (true) break;

case 1:
//do while
this.state = 4;
while ((BA.ObjectToBoolean(_task.RunMethod("isComplete",(Object[])(parent.__c.Null))))==parent.__c.False) {
this.state = 3;
if (true) break;
}
if (true) break;

case 3:
//C
this.state = 1;
 //BA.debugLineNum = 81;BA.debugLine="Sleep(50)";
parent.__c.Sleep(ba,this,(int) (50));
this.state = 5;
return;
case 5:
//C
this.state = 1;
;
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 83;BA.debugLine="Return task.RunMethod(\"isSuccessful\", Null).As(Bo";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)((BA.ObjectToBoolean(_task.RunMethod("isSuccessful",(Object[])(parent.__c.Null))))));return;};
 //BA.debugLineNum = 84;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public b4a.ldm.googleauthorization._authorizationresult  _createauthorizationresult(boolean _resolutionneeded,String _token,String _error,boolean _success,anywheresoftware.b4j.object.JavaObject _result) throws Exception{
b4a.ldm.googleauthorization._authorizationresult _t1 = null;
 //BA.debugLineNum = 110;BA.debugLine="Private Sub CreateAuthorizationResult (ResolutionN";
 //BA.debugLineNum = 111;BA.debugLine="Dim t1 As AuthorizationResult";
_t1 = new b4a.ldm.googleauthorization._authorizationresult();
 //BA.debugLineNum = 112;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 113;BA.debugLine="t1.ResolutionNeeded = ResolutionNeeded";
_t1.ResolutionNeeded /*boolean*/  = _resolutionneeded;
 //BA.debugLineNum = 114;BA.debugLine="t1.Token = Token";
_t1.Token /*String*/  = _token;
 //BA.debugLineNum = 115;BA.debugLine="t1.Error = Error";
_t1.Error /*String*/  = _error;
 //BA.debugLineNum = 116;BA.debugLine="t1.Success = Success";
_t1.Success /*boolean*/  = _success;
 //BA.debugLineNum = 117;BA.debugLine="t1.Result = Result";
_t1.Result /*anywheresoftware.b4j.object.JavaObject*/  = _result;
 //BA.debugLineNum = 118;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 119;BA.debugLine="End Sub";
return null;
}
public Object  _getba() throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 67;BA.debugLine="Private Sub GetBA As Object";
 //BA.debugLineNum = 68;BA.debugLine="Dim jo As JavaObject = Me";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(this));
 //BA.debugLineNum = 69;BA.debugLine="Return jo.RunMethod(\"getBA\", Null)";
if (true) return _jo.RunMethod("getBA",(Object[])(__c.Null));
 //BA.debugLineNum = 70;BA.debugLine="End Sub";
return null;
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
anywheresoftware.b4j.object.JavaObject _context = null;
 //BA.debugLineNum = 9;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 10;BA.debugLine="Dim context As JavaObject";
_context = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 11;BA.debugLine="context.InitializeContext";
_context.InitializeContext(ba);
 //BA.debugLineNum = 12;BA.debugLine="AuthorizationClient =  AuthorizationClient.Initia";
_authorizationclient = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_authorizationclient.InitializeStatic("com/google/android/gms/auth/api/identity/Identity".replace("/",".")).RunMethod("getAuthorizationClient",new Object[]{(Object)(_context.getObject())})));
 //BA.debugLineNum = 14;BA.debugLine="End Sub";
return "";
}
public String  _startintentsenderforresult(Object _intentsender) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
int _requestcode = 0;
anywheresoftware.b4j.object.JavaObject _ctxt = null;
 //BA.debugLineNum = 58;BA.debugLine="Private Sub StartIntentSenderForResult(IntentSende";
 //BA.debugLineNum = 59;BA.debugLine="Dim jo As JavaObject = GetBA";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_getba()));
 //BA.debugLineNum = 60;BA.debugLine="ion = jo.CreateEvent(\"anywheresoftware.b4a.IOnAct";
_ion = _jo.CreateEvent(ba,"anywheresoftware.b4a.IOnActivityResult","ion",__c.Null);
 //BA.debugLineNum = 61;BA.debugLine="Dim RequestCode As Int = Me.As(JavaObject).RunMet";
_requestcode = (int)(BA.ObjectToNumber(((anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(this))).RunMethod("getRequestCode",new Object[]{_ion})));
 //BA.debugLineNum = 62;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 63;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(ba);
 //BA.debugLineNum = 64;BA.debugLine="ctxt.RunMethod(\"startIntentSenderForResult\", Arra";
_ctxt.RunMethod("startIntentSenderForResult",new Object[]{_intentsender,(Object)(_requestcode),__c.Null,(Object)(0),(Object)(0),(Object)(0),__c.Null});
 //BA.debugLineNum = 65;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
//https://www.b4x.com/android/forum/threads/java-guide-using-onactivityresult.7297/#content
public int getRequestCode(anywheresoftware.b4a.IOnActivityResult ion) {
	try {
		BA ba = getBA();
         ba.startActivityForResult(ion, null); //<-- passing null instead of an intent
      } catch (NullPointerException npe) {
         //required...
      }
      BA.SharedProcessBA sba = ba.sharedProcessBA;
      try {
         java.lang.reflect.Field f = BA.SharedProcessBA.class.getDeclaredField("onActivityResultCode");
         f.setAccessible(true);
         int requestCode = f.getInt(sba) - 1;
		 return requestCode;
      } catch (Exception e) {
         throw new RuntimeException(e);
      }
}
}
