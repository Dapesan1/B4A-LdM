package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class googleoauth2 extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.googleoauth2");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.googleoauth2.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.IntentWrapper _lastintent = null;
public Object _mtarget = null;
public String _meventname = "";
public String _mclientid = "";
public String _mscope = "";
public b4a.ldm.googleoauth2._tokeninformation _ti = null;
public String _tokenfile = "";
public String _tokenfolder = "";
public String _packagename = "";
public String _mclientsecret = "";
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public static class _tokeninformation{
public boolean IsInitialized;
public String AccessToken;
public String RefreshToken;
public long AccessExpiry;
public boolean Valid;
public void Initialize() {
IsInitialized = true;
AccessToken = "";
RefreshToken = "";
AccessExpiry = 0L;
Valid = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _addclientsecret(String _s) throws Exception{
 //BA.debugLineNum = 211;BA.debugLine="Private Sub AddClientSecret (s As String) As Strin";
 //BA.debugLineNum = 212;BA.debugLine="If mClientSecret <> \"\" Then";
if ((_mclientsecret).equals("") == false) { 
 //BA.debugLineNum = 213;BA.debugLine="s = s & \"&client_secret=\" & mClientSecret";
_s = _s+"&client_secret="+_mclientsecret;
 };
 //BA.debugLineNum = 215;BA.debugLine="Return s";
if (true) return _s;
 //BA.debugLineNum = 216;BA.debugLine="End Sub";
return "";
}
public String  _authenticate() throws Exception{
String _link = "";
anywheresoftware.b4a.phone.Phone.PhoneIntents _pi = null;
 //BA.debugLineNum = 83;BA.debugLine="Private Sub Authenticate";
 //BA.debugLineNum = 87;BA.debugLine="Dim link As String = BuildLink(\"https://accounts.";
_link = _buildlink("https://accounts.google.com/o/oauth2/v2/auth",__c.createMap(new Object[] {(Object)("client_id"),(Object)(_mclientid),(Object)("redirect_uri"),(Object)(_getredirecturi()),(Object)("response_type"),(Object)("code"),(Object)("scope"),(Object)(_mscope)}));
 //BA.debugLineNum = 92;BA.debugLine="Dim pi As PhoneIntents";
_pi = new anywheresoftware.b4a.phone.Phone.PhoneIntents();
 //BA.debugLineNum = 93;BA.debugLine="StartActivity(pi.OpenBrowser(link))";
__c.StartActivity(ba,(Object)(_pi.OpenBrowser(_link)));
 //BA.debugLineNum = 99;BA.debugLine="End Sub";
return "";
}
public String  _buildlink(String _url,anywheresoftware.b4a.objects.collections.Map _params) throws Exception{
anywheresoftware.b4a.objects.StringUtils _su = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
String _k = "";
 //BA.debugLineNum = 231;BA.debugLine="Private Sub BuildLink(Url As String, Params As Map";
 //BA.debugLineNum = 232;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 233;BA.debugLine="Dim sb As StringBuilder";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 234;BA.debugLine="sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 235;BA.debugLine="sb.Append(Url)";
_sb.Append(_url);
 //BA.debugLineNum = 236;BA.debugLine="If Params.Size > 0 Then";
if (_params.getSize()>0) { 
 //BA.debugLineNum = 237;BA.debugLine="sb.Append(\"?\")";
_sb.Append("?");
 //BA.debugLineNum = 238;BA.debugLine="For Each k As String In Params.Keys";
{
final anywheresoftware.b4a.BA.IterableList group7 = _params.Keys();
final int groupLen7 = group7.getSize()
;int index7 = 0;
;
for (; index7 < groupLen7;index7++){
_k = BA.ObjectToString(group7.Get(index7));
 //BA.debugLineNum = 239;BA.debugLine="sb.Append(su.EncodeUrl(k, \"utf8\")).Append(\"=\").";
_sb.Append(_su.EncodeUrl(_k,"utf8")).Append("=").Append(_su.EncodeUrl(BA.ObjectToString(_params.Get((Object)(_k))),"utf8"));
 //BA.debugLineNum = 240;BA.debugLine="sb.Append(\"&\")";
_sb.Append("&");
 }
};
 //BA.debugLineNum = 242;BA.debugLine="sb.Remove(sb.Length - 1, sb.Length)";
_sb.Remove((int) (_sb.getLength()-1),_sb.getLength());
 };
 //BA.debugLineNum = 244;BA.debugLine="Return sb.ToString";
if (true) return _sb.ToString();
 //BA.debugLineNum = 245;BA.debugLine="End Sub";
return "";
}
public String  _callfromresume(anywheresoftware.b4a.objects.IntentWrapper _intent) throws Exception{
 //BA.debugLineNum = 133;BA.debugLine="Public Sub CallFromResume(Intent As Intent)";
 //BA.debugLineNum = 134;BA.debugLine="If IsNewOAuth2Intent(Intent) Then";
if (_isnewoauth2intent(_intent)) { 
 //BA.debugLineNum = 135;BA.debugLine="LastIntent = Intent";
_lastintent = _intent;
 //BA.debugLineNum = 136;BA.debugLine="ParseBrowserUrl(Intent.GetData)";
_parsebrowserurl(_intent.GetData());
 };
 //BA.debugLineNum = 138;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 3;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 5;BA.debugLine="Private LastIntent As Intent";
_lastintent = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Private mTarget As Object";
_mtarget = new Object();
 //BA.debugLineNum = 8;BA.debugLine="Private mEventName As String";
_meventname = "";
 //BA.debugLineNum = 9;BA.debugLine="Private mClientId As String";
_mclientid = "";
 //BA.debugLineNum = 10;BA.debugLine="Private mScope As String";
_mscope = "";
 //BA.debugLineNum = 11;BA.debugLine="Type TokenInformation (AccessToken As String, Ref";
;
 //BA.debugLineNum = 12;BA.debugLine="Private ti As TokenInformation";
_ti = new b4a.ldm.googleoauth2._tokeninformation();
 //BA.debugLineNum = 13;BA.debugLine="Private Const TokenFile As String = \"oauth2token.";
_tokenfile = "oauth2token.dat";
 //BA.debugLineNum = 14;BA.debugLine="Private TokenFolder As String";
_tokenfolder = "";
 //BA.debugLineNum = 15;BA.debugLine="Private packageName As String 'ignore";
_packagename = "";
 //BA.debugLineNum = 16;BA.debugLine="Private mClientSecret As String";
_mclientsecret = "";
 //BA.debugLineNum = 23;BA.debugLine="End Sub";
return "";
}
public String  _getaccesstoken() throws Exception{
 //BA.debugLineNum = 65;BA.debugLine="Public Sub GetAccessToken";
 //BA.debugLineNum = 66;BA.debugLine="If ti.Valid = False Then";
if (_ti.Valid /*boolean*/ ==__c.False) { 
 //BA.debugLineNum = 67;BA.debugLine="Authenticate";
_authenticate();
 }else if(_ti.AccessExpiry /*long*/ <__c.DateTime.getNow()) { 
 //BA.debugLineNum = 69;BA.debugLine="GetTokenFromRefresh";
_gettokenfromrefresh();
 }else {
 //BA.debugLineNum = 71;BA.debugLine="RaiseEvent(True)";
_raiseevent(__c.True);
 };
 //BA.debugLineNum = 73;BA.debugLine="End Sub";
return "";
}
public String  _getredirecturi() throws Exception{
 //BA.debugLineNum = 75;BA.debugLine="Private Sub GetRedirectUri As String";
 //BA.debugLineNum = 79;BA.debugLine="Return packageName & \":/oath\"";
if (true) return _packagename+":/oath";
 //BA.debugLineNum = 81;BA.debugLine="End Sub";
return "";
}
public void  _gettokenfromauthorizationcode(String _code) throws Exception{
ResumableSub_GetTokenFromAuthorizationCode rsub = new ResumableSub_GetTokenFromAuthorizationCode(this,_code);
rsub.resume(ba, null);
}
public static class ResumableSub_GetTokenFromAuthorizationCode extends BA.ResumableSub {
public ResumableSub_GetTokenFromAuthorizationCode(b4a.ldm.googleoauth2 parent,String _code) {
this.parent = parent;
this._code = _code;
}
b4a.ldm.googleoauth2 parent;
String _code;
b4a.ldm.httpjob _j = null;
String _poststring = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 178;BA.debugLine="Log(\"Getting access token from authorization code";
parent.__c.LogImpl("47012353","Getting access token from authorization code...",0);
 //BA.debugLineNum = 179;BA.debugLine="Dim j As HttpJob";
_j = new b4a.ldm.httpjob();
 //BA.debugLineNum = 180;BA.debugLine="j.Initialize(\"\", Me)";
_j._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 181;BA.debugLine="Dim postString As String = $\"code=${Code}&client_";
_poststring = ("code="+parent.__c.SmartStringFormatter("",(Object)(_code))+"&client_id="+parent.__c.SmartStringFormatter("",(Object)(parent._mclientid))+"&grant_type=authorization_code&redirect_uri="+parent.__c.SmartStringFormatter("",(Object)(parent._getredirecturi()))+"");
 //BA.debugLineNum = 182;BA.debugLine="postString = AddClientSecret(postString)";
_poststring = parent._addclientsecret(_poststring);
 //BA.debugLineNum = 183;BA.debugLine="j.PostString(\"https://www.googleapis.com/oauth2/v";
_j._poststring /*String*/ ("https://www.googleapis.com/oauth2/v4/token",_poststring);
 //BA.debugLineNum = 185;BA.debugLine="Wait For (j) JobDone(j As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_j));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_j = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 186;BA.debugLine="If j.Success Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_j._success /*boolean*/ ) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 187;BA.debugLine="TokenInformationFromResponse(j.GetString)";
parent._tokeninformationfromresponse(_j._getstring /*String*/ ());
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 189;BA.debugLine="ResetToken";
parent._resettoken();
 //BA.debugLineNum = 190;BA.debugLine="RaiseEvent(False)";
parent._raiseevent(parent.__c.False);
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 192;BA.debugLine="j.Release";
_j._release /*String*/ ();
 //BA.debugLineNum = 193;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _jobdone(b4a.ldm.httpjob _j) throws Exception{
}
public void  _gettokenfromrefresh() throws Exception{
ResumableSub_GetTokenFromRefresh rsub = new ResumableSub_GetTokenFromRefresh(this);
rsub.resume(ba, null);
}
public static class ResumableSub_GetTokenFromRefresh extends BA.ResumableSub {
public ResumableSub_GetTokenFromRefresh(b4a.ldm.googleoauth2 parent) {
this.parent = parent;
}
b4a.ldm.googleoauth2 parent;
b4a.ldm.httpjob _j = null;
String _poststring = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 196;BA.debugLine="Log(\"Getting access token from refresh token...\")";
parent.__c.LogImpl("47077889","Getting access token from refresh token...",0);
 //BA.debugLineNum = 197;BA.debugLine="Dim j As HttpJob";
_j = new b4a.ldm.httpjob();
 //BA.debugLineNum = 198;BA.debugLine="j.Initialize(\"\", Me)";
_j._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 199;BA.debugLine="Dim postString As String = $\"refresh_token=${ti.R";
_poststring = ("refresh_token="+parent.__c.SmartStringFormatter("",(Object)(parent._ti.RefreshToken /*String*/ ))+"&client_id="+parent.__c.SmartStringFormatter("",(Object)(parent._mclientid))+"&grant_type=refresh_token&redirect_uri="+parent.__c.SmartStringFormatter("",(Object)(parent._getredirecturi()))+"");
 //BA.debugLineNum = 200;BA.debugLine="postString = AddClientSecret(postString)";
_poststring = parent._addclientsecret(_poststring);
 //BA.debugLineNum = 201;BA.debugLine="j.PostString(\"https://www.googleapis.com/oauth2/v";
_j._poststring /*String*/ ("https://www.googleapis.com/oauth2/v4/token",_poststring);
 //BA.debugLineNum = 202;BA.debugLine="Wait For (j) JobDone(j As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_j));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_j = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 203;BA.debugLine="If j.Success Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_j._success /*boolean*/ ) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 204;BA.debugLine="TokenInformationFromResponse(j.GetString)";
parent._tokeninformationfromresponse(_j._getstring /*String*/ ());
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 206;BA.debugLine="RaiseEvent(False)";
parent._raiseevent(parent.__c.False);
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 208;BA.debugLine="j.Release";
_j._release /*String*/ ();
 //BA.debugLineNum = 209;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _target,String _eventname,String _clientid,String _scope) throws Exception{
innerInitialize(_ba);
anywheresoftware.b4a.randomaccessfile.RandomAccessFile _raf = null;
 //BA.debugLineNum = 28;BA.debugLine="Public Sub Initialize (Target As Object, EventName";
 //BA.debugLineNum = 30;BA.debugLine="mTarget = Target";
_mtarget = _target;
 //BA.debugLineNum = 31;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 32;BA.debugLine="mClientId = ClientId";
_mclientid = _clientid;
 //BA.debugLineNum = 33;BA.debugLine="mScope = Scope";
_mscope = _scope;
 //BA.debugLineNum = 35;BA.debugLine="packageName = Application.PackageName";
_packagename = __c.Application.getPackageName();
 //BA.debugLineNum = 36;BA.debugLine="TokenFolder = File.DirInternal";
_tokenfolder = __c.File.getDirInternal();
 //BA.debugLineNum = 44;BA.debugLine="If File.Exists(TokenFolder, TokenFile) Then";
if (__c.File.Exists(_tokenfolder,_tokenfile)) { 
 //BA.debugLineNum = 45;BA.debugLine="Dim raf As RandomAccessFile";
_raf = new anywheresoftware.b4a.randomaccessfile.RandomAccessFile();
 //BA.debugLineNum = 46;BA.debugLine="raf.Initialize(TokenFolder, TokenFile, True)";
_raf.Initialize(_tokenfolder,_tokenfile,__c.True);
 //BA.debugLineNum = 47;BA.debugLine="ti = raf.ReadB4XObject(raf.CurrentPosition)";
_ti = (b4a.ldm.googleoauth2._tokeninformation)(_raf.ReadB4XObject(_raf.CurrentPosition));
 //BA.debugLineNum = 48;BA.debugLine="raf.Close";
_raf.Close();
 };
 //BA.debugLineNum = 50;BA.debugLine="End Sub";
return "";
}
public boolean  _isnewoauth2intent(anywheresoftware.b4a.objects.IntentWrapper _intent) throws Exception{
 //BA.debugLineNum = 140;BA.debugLine="Private Sub IsNewOAuth2Intent(Intent As Intent) As";
 //BA.debugLineNum = 141;BA.debugLine="Return Intent.IsInitialized And Intent <> LastInt";
if (true) return _intent.IsInitialized() && (_intent).equals(_lastintent) == false && (_intent.getAction()).equals(_intent.ACTION_VIEW) && _intent.GetData()!= null && _intent.GetData().startsWith(__c.Application.getPackageName());
 //BA.debugLineNum = 143;BA.debugLine="End Sub";
return false;
}
public String  _parsebrowserurl(String _response) throws Exception{
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m = null;
String _code = "";
 //BA.debugLineNum = 160;BA.debugLine="Private Sub ParseBrowserUrl(Response As String)";
 //BA.debugLineNum = 161;BA.debugLine="Dim m As Matcher = Regex.Matcher(\"code=([^&\\s]+)\"";
_m = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
_m = __c.Regex.Matcher("code=([^&\\s]+)",_response);
 //BA.debugLineNum = 162;BA.debugLine="If m.Find Then";
if (_m.Find()) { 
 //BA.debugLineNum = 163;BA.debugLine="Dim code As String = m.Group(1)";
_code = _m.Group((int) (1));
 //BA.debugLineNum = 164;BA.debugLine="GetTokenFromAuthorizationCode(code)";
_gettokenfromauthorizationcode(_code);
 }else {
 //BA.debugLineNum = 166;BA.debugLine="Log(\"Error parsing server response: \" & Response";
__c.LogImpl("46881286","Error parsing server response: "+_response,0);
 //BA.debugLineNum = 167;BA.debugLine="ResetToken";
_resettoken();
 //BA.debugLineNum = 168;BA.debugLine="RaiseEvent(False)";
_raiseevent(__c.False);
 };
 //BA.debugLineNum = 170;BA.debugLine="End Sub";
return "";
}
public String  _raiseevent(boolean _success) throws Exception{
 //BA.debugLineNum = 172;BA.debugLine="Private Sub RaiseEvent(Success As Boolean)";
 //BA.debugLineNum = 173;BA.debugLine="CallSubDelayed3(mTarget, mEventName & \"_AccessTok";
__c.CallSubDelayed3(ba,_mtarget,_meventname+"_AccessTokenAvailable",(Object)(_success),(Object)(_ti.AccessToken /*String*/ ));
 //BA.debugLineNum = 174;BA.debugLine="End Sub";
return "";
}
public String  _resettoken() throws Exception{
 //BA.debugLineNum = 59;BA.debugLine="Public Sub ResetToken";
 //BA.debugLineNum = 60;BA.debugLine="Log(\"Token reset!!!\")";
__c.LogImpl("46488065","Token reset!!!",0);
 //BA.debugLineNum = 61;BA.debugLine="ti.Valid = False";
_ti.Valid /*boolean*/  = __c.False;
 //BA.debugLineNum = 62;BA.debugLine="SaveToken";
_savetoken();
 //BA.debugLineNum = 63;BA.debugLine="End Sub";
return "";
}
public String  _savetoken() throws Exception{
anywheresoftware.b4a.randomaccessfile.RandomAccessFile _raf = null;
 //BA.debugLineNum = 52;BA.debugLine="Private Sub SaveToken";
 //BA.debugLineNum = 53;BA.debugLine="Dim raf As RandomAccessFile";
_raf = new anywheresoftware.b4a.randomaccessfile.RandomAccessFile();
 //BA.debugLineNum = 54;BA.debugLine="raf.Initialize(TokenFolder, TokenFile, False)";
_raf.Initialize(_tokenfolder,_tokenfile,__c.False);
 //BA.debugLineNum = 55;BA.debugLine="raf.WriteB4XObject(ti, raf.CurrentPosition)";
_raf.WriteB4XObject((Object)(_ti),_raf.CurrentPosition);
 //BA.debugLineNum = 56;BA.debugLine="raf.Close";
_raf.Close();
 //BA.debugLineNum = 57;BA.debugLine="End Sub";
return "";
}
public String  _tokeninformationfromresponse(String _s) throws Exception{
anywheresoftware.b4a.objects.collections.JSONParser _jp = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
 //BA.debugLineNum = 218;BA.debugLine="Private Sub TokenInformationFromResponse (s As Str";
 //BA.debugLineNum = 219;BA.debugLine="Dim jp As JSONParser";
_jp = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 220;BA.debugLine="jp.Initialize(s)";
_jp.Initialize(_s);
 //BA.debugLineNum = 221;BA.debugLine="Dim m As Map = jp.NextObject";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = _jp.NextObject();
 //BA.debugLineNum = 222;BA.debugLine="ti.AccessExpiry = DateTime.Now + m.Get(\"expires_i";
_ti.AccessExpiry /*long*/  = (long) (__c.DateTime.getNow()+(double)(BA.ObjectToNumber(_m.Get((Object)("expires_in"))))*1000-5*60*1000);
 //BA.debugLineNum = 223;BA.debugLine="ti.AccessToken = m.Get(\"access_token\")";
_ti.AccessToken /*String*/  = BA.ObjectToString(_m.Get((Object)("access_token")));
 //BA.debugLineNum = 224;BA.debugLine="If m.ContainsKey(\"refresh_token\") Then ti.Refresh";
if (_m.ContainsKey((Object)("refresh_token"))) { 
_ti.RefreshToken /*String*/  = BA.ObjectToString(_m.Get((Object)("refresh_token")));};
 //BA.debugLineNum = 225;BA.debugLine="ti.Valid = True";
_ti.Valid /*boolean*/  = __c.True;
 //BA.debugLineNum = 226;BA.debugLine="Log($\"Token received. Expires: $DateTime{ti.Acces";
__c.LogImpl("47208968",("Token received. Expires: "+__c.SmartStringFormatter("datetime",(Object)(_ti.AccessExpiry /*long*/ ))+""),0);
 //BA.debugLineNum = 227;BA.debugLine="SaveToken";
_savetoken();
 //BA.debugLineNum = 228;BA.debugLine="RaiseEvent(True)";
_raiseevent(__c.True);
 //BA.debugLineNum = 229;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
