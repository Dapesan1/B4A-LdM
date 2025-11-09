package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class mailcreator extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.mailcreator");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.mailcreator.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.collections.List _tolist = null;
public anywheresoftware.b4a.objects.collections.List _cclist = null;
public anywheresoftware.b4a.objects.collections.List _bcclist = null;
public String _subject = "";
public String _body = "";
public boolean _htmlbody = false;
public String _eol = "";
public anywheresoftware.b4a.objects.collections.List _attachments = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 2;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 3;BA.debugLine="Public ToList As List";
_tolist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 4;BA.debugLine="Public CcList As List";
_cclist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 5;BA.debugLine="Public BccList As List";
_bcclist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 6;BA.debugLine="Public Subject As String";
_subject = "";
 //BA.debugLineNum = 7;BA.debugLine="Public Body As String";
_body = "";
 //BA.debugLineNum = 8;BA.debugLine="Public HtmlBody As Boolean";
_htmlbody = false;
 //BA.debugLineNum = 9;BA.debugLine="Private eol As String = Chr(13) & Chr(10)";
_eol = BA.ObjectToString(__c.Chr((int) (13)))+BA.ObjectToString(__c.Chr((int) (10)));
 //BA.debugLineNum = 10;BA.debugLine="Public Attachments As List";
_attachments = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 11;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 13;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 14;BA.debugLine="ToList.Initialize";
_tolist.Initialize();
 //BA.debugLineNum = 15;BA.debugLine="CcList.Initialize";
_cclist.Initialize();
 //BA.debugLineNum = 16;BA.debugLine="BccList.Initialize";
_bcclist.Initialize();
 //BA.debugLineNum = 17;BA.debugLine="Attachments.Initialize";
_attachments.Initialize();
 //BA.debugLineNum = 18;BA.debugLine="HtmlBody = False";
_htmlbody = __c.False;
 //BA.debugLineNum = 19;BA.debugLine="End Sub";
return "";
}
public String  _listtocommaseparated(String _header,anywheresoftware.b4a.objects.collections.List _l1) throws Exception{
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
String _s = "";
 //BA.debugLineNum = 55;BA.debugLine="Private Sub ListToCommaSeparated(Header As String,";
 //BA.debugLineNum = 56;BA.debugLine="Dim sb As StringBuilder";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 57;BA.debugLine="sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 58;BA.debugLine="For Each s As String In l1";
{
final anywheresoftware.b4a.BA.IterableList group3 = _l1;
final int groupLen3 = group3.getSize()
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_s = BA.ObjectToString(group3.Get(index3));
 //BA.debugLineNum = 59;BA.debugLine="sb.Append(s).Append(\", \")";
_sb.Append(_s).Append(", ");
 }
};
 //BA.debugLineNum = 61;BA.debugLine="If sb.Length > 0 Then";
if (_sb.getLength()>0) { 
 //BA.debugLineNum = 62;BA.debugLine="sb.Remove(sb.Length - 2, sb.Length)";
_sb.Remove((int) (_sb.getLength()-2),_sb.getLength());
 //BA.debugLineNum = 63;BA.debugLine="Return Header & \": \" & sb.ToString & eol";
if (true) return _header+": "+_sb.ToString()+_eol;
 }else {
 //BA.debugLineNum = 65;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 67;BA.debugLine="End Sub";
return "";
}
public String  _tostring() throws Exception{
String _boundary = "";
anywheresoftware.b4a.objects.StringUtils _su = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
String _mime = "";
b4a.ldm.httpjob._multipartfiledata _fd = null;
byte[] _b = null;
 //BA.debugLineNum = 21;BA.debugLine="Public Sub ToString As String";
 //BA.debugLineNum = 22;BA.debugLine="Dim boundary As String = \"-----------------------";
_boundary = "---------------------------1461124740693";
 //BA.debugLineNum = 23;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 24;BA.debugLine="Dim sb As StringBuilder";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 25;BA.debugLine="sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 26;BA.debugLine="sb.Append($\"Content-Type: multipart/mixed; bounda";
_sb.Append(("Content-Type: multipart/mixed; boundary=\""+__c.SmartStringFormatter("",(Object)(_boundary))+"\"")).Append(_eol);
 //BA.debugLineNum = 27;BA.debugLine="sb.Append(\"MIME-Version: 1.0\").Append(eol)";
_sb.Append("MIME-Version: 1.0").Append(_eol);
 //BA.debugLineNum = 28;BA.debugLine="sb.Append(ListToCommaSeparated(\"To\", ToList))";
_sb.Append(_listtocommaseparated("To",_tolist));
 //BA.debugLineNum = 29;BA.debugLine="sb.Append(ListToCommaSeparated(\"Cc\", CcList))";
_sb.Append(_listtocommaseparated("Cc",_cclist));
 //BA.debugLineNum = 30;BA.debugLine="sb.Append(ListToCommaSeparated(\"Bcc\", BccList))";
_sb.Append(_listtocommaseparated("Bcc",_bcclist));
 //BA.debugLineNum = 31;BA.debugLine="sb.Append(\"Subject: \").Append(\"=?UTF-8?B?\").Appen";
_sb.Append("Subject: ").Append("=?UTF-8?B?").Append(_su.EncodeBase64(_subject.getBytes("utf8"))).Append("?=").Append(_eol);
 //BA.debugLineNum = 32;BA.debugLine="sb.Append(eol)";
_sb.Append(_eol);
 //BA.debugLineNum = 33;BA.debugLine="sb.Append(\"--\").Append(boundary).Append(eol)";
_sb.Append("--").Append(_boundary).Append(_eol);
 //BA.debugLineNum = 34;BA.debugLine="Dim mime As String";
_mime = "";
 //BA.debugLineNum = 35;BA.debugLine="If HtmlBody Then mime = \"html\" Else mime = \"plain";
if (_htmlbody) { 
_mime = "html";}
else {
_mime = "plain";};
 //BA.debugLineNum = 36;BA.debugLine="sb.Append($\"Content-Type: text/${mime}; charset=\"";
_sb.Append(("Content-Type: text/"+__c.SmartStringFormatter("",(Object)(_mime))+"; charset=\"UTF-8\"")).Append(_eol);
 //BA.debugLineNum = 37;BA.debugLine="sb.Append(\"Content-Transfer-Encoding: 7bit\").Appe";
_sb.Append("Content-Transfer-Encoding: 7bit").Append(_eol);
 //BA.debugLineNum = 38;BA.debugLine="sb.Append(eol)";
_sb.Append(_eol);
 //BA.debugLineNum = 39;BA.debugLine="sb.Append(Body).Append(eol)";
_sb.Append(_body).Append(_eol);
 //BA.debugLineNum = 41;BA.debugLine="For Each fd As MultipartFileData In Attachments";
{
final anywheresoftware.b4a.BA.IterableList group19 = _attachments;
final int groupLen19 = group19.getSize()
;int index19 = 0;
;
for (; index19 < groupLen19;index19++){
_fd = (b4a.ldm.httpjob._multipartfiledata)(group19.Get(index19));
 //BA.debugLineNum = 42;BA.debugLine="sb.Append(\"--\").Append(boundary).Append(eol)";
_sb.Append("--").Append(_boundary).Append(_eol);
 //BA.debugLineNum = 43;BA.debugLine="sb.Append($\"Content-Disposition: attachment; fil";
_sb.Append(("Content-Disposition: attachment; filename=\""+__c.SmartStringFormatter("",(Object)(_fd.FileName /*String*/ ))+"\"")).Append(_eol);
 //BA.debugLineNum = 44;BA.debugLine="sb.Append($\"Content-Transfer-Encoding: base64\"$)";
_sb.Append(("Content-Transfer-Encoding: base64")).Append(_eol);
 //BA.debugLineNum = 45;BA.debugLine="sb.Append($\"Content-Type: ${fd.ContentType}\"$).A";
_sb.Append(("Content-Type: "+__c.SmartStringFormatter("",(Object)(_fd.ContentType /*String*/ ))+"")).Append(_eol);
 //BA.debugLineNum = 46;BA.debugLine="sb.Append(eol)";
_sb.Append(_eol);
 //BA.debugLineNum = 48;BA.debugLine="Dim b() As Byte = Bit.InputStreamToBytes(File.Op";
_b = __c.Bit.InputStreamToBytes((java.io.InputStream)(__c.File.OpenInput(_fd.Dir /*String*/ ,_fd.FileName /*String*/ ).getObject()));
 //BA.debugLineNum = 49;BA.debugLine="sb.Append(su.EncodeBase64(b)).Append(eol)";
_sb.Append(_su.EncodeBase64(_b)).Append(_eol);
 }
};
 //BA.debugLineNum = 51;BA.debugLine="sb.Append(\"--\").Append(boundary).Append(\"--\")";
_sb.Append("--").Append(_boundary).Append("--");
 //BA.debugLineNum = 52;BA.debugLine="Return sb.ToString";
if (true) return _sb.ToString();
 //BA.debugLineNum = 53;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
