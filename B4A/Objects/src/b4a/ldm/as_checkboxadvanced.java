package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class as_checkboxadvanced extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.as_checkboxadvanced");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.as_checkboxadvanced.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public String _meventname = "";
public Object _mcallback = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _mbase = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public Object _tag = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_checkbox = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_text = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_clickpanel = null;
public String _m_icon = "";
public boolean _m_isfontaswesome = false;
public int _m_iconcolor = 0;
public int _m_checkedbackgroundcolor = 0;
public int _m_uncheckedbackgroundcolor = 0;
public int _m_uncheckediconcolor = 0;
public int _m_disabledcolor = 0;
public int _m_disablediconcolor = 0;
public boolean _m_ischecked = false;
public int _m_borderwidth = 0;
public int _m_cornerradius = 0;
public boolean _m_ischeckedanimated = false;
public boolean _m_ishaptic = false;
public boolean _m_isevent = false;
public boolean _m_isenabled = false;
public boolean _m_isround = false;
public boolean _m_isfilluncheckedbackgroundcolor = false;
public String _m_themechangetransition = "";
public float _m_checkboxwidthheight = 0f;
public float _m_checkbox2textgap = 0f;
public float _m_checkboxgap = 0f;
public anywheresoftware.b4a.objects.B4XViewWrapper _xiv_refreshimage = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public static class _as_checkboxadvanced_theme{
public boolean IsInitialized;
public int TextColor;
public int CheckedBackgroundColor;
public int IconColor;
public int UncheckedBackgroundColor;
public int UncheckedIconColor;
public int DisabledBackgroundColor;
public int DisabledIconColor;
public void Initialize() {
IsInitialized = true;
TextColor = 0;
CheckedBackgroundColor = 0;
IconColor = 0;
UncheckedBackgroundColor = 0;
UncheckedIconColor = 0;
DisabledBackgroundColor = 0;
DisabledIconColor = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _base_resize(double _width,double _height) throws Exception{
 //BA.debugLineNum = 202;BA.debugLine="Public Sub Base_Resize (Width As Double, Height As";
 //BA.debugLineNum = 203;BA.debugLine="xiv_RefreshImage.SetLayoutAnimated(0,0,0,Width,He";
_xiv_refreshimage.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 //BA.debugLineNum = 204;BA.debugLine="xlbl_CheckBox.SetLayoutAnimated(0,m_CheckBoxGap,H";
_xlbl_checkbox.SetLayoutAnimated((int) (0),(int) (_m_checkboxgap),(int) (_height/(double)2-_m_checkboxwidthheight/(double)2),(int) (_m_checkboxwidthheight),(int) (_m_checkboxwidthheight));
 //BA.debugLineNum = 205;BA.debugLine="xlbl_Text.SetLayoutAnimated(0,m_CheckBoxWidthHeig";
_xlbl_text.SetLayoutAnimated((int) (0),(int) (_m_checkboxwidthheight+_m_checkbox2textgap+_xlbl_checkbox.getLeft()),(int) (0),(int) (_mbase.getWidth()-_m_checkboxwidthheight-_m_checkbox2textgap-_xlbl_checkbox.getLeft()),_mbase.getHeight());
 //BA.debugLineNum = 206;BA.debugLine="xpnl_ClickPanel.SetLayoutAnimated(0,0,0,Width,Hei";
_xpnl_clickpanel.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 //BA.debugLineNum = 212;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 213;BA.debugLine="End Sub";
return "";
}
public void  _check(boolean _isanimated,boolean _withevent) throws Exception{
ResumableSub_Check rsub = new ResumableSub_Check(this,_isanimated,_withevent);
rsub.resume(ba, null);
}
public static class ResumableSub_Check extends BA.ResumableSub {
public ResumableSub_Check(b4a.ldm.as_checkboxadvanced parent,boolean _isanimated,boolean _withevent) {
this.parent = parent;
this._isanimated = _isanimated;
this._withevent = _withevent;
}
b4a.ldm.as_checkboxadvanced parent;
boolean _isanimated;
boolean _withevent;
float _size = 0f;
double step5;
double limit5;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 247;BA.debugLine="UpdateStyle";
parent._updatestyle();
 //BA.debugLineNum = 248;BA.debugLine="xlbl_CheckBox.SetTextAlignment(\"CENTER\",\"CENTER\")";
parent._xlbl_checkbox.SetTextAlignment("CENTER","CENTER");
 //BA.debugLineNum = 249;BA.debugLine="xlbl_CheckBox.Font = IIf(m_isFontAswesome = False";
parent._xlbl_checkbox.setFont((anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont)(((parent._m_isfontaswesome==parent.__c.False) ? ((Object)(parent._xui.CreateMaterialIcons((float) (1)))) : ((Object)(parent._xui.CreateFontAwesome((float) (1)))))));
 //BA.debugLineNum = 250;BA.debugLine="Dim size As Float = 2";
_size = (float) (2);
 //BA.debugLineNum = 251;BA.debugLine="For size = 2 To 500";
if (true) break;

case 1:
//for
this.state = 10;
step5 = 1;
limit5 = (float) (500);
_size = (float) (2) ;
this.state = 29;
if (true) break;

case 29:
//C
this.state = 10;
if ((step5 > 0 && _size <= limit5) || (step5 < 0 && _size >= limit5)) this.state = 3;
if (true) break;

case 30:
//C
this.state = 29;
_size = ((float)(0 + _size + step5)) ;
if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 252;BA.debugLine="If CheckSize(size) Then Exit";
if (true) break;

case 4:
//if
this.state = 9;
if (parent._checksize(_size)) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
this.state = 10;
if (true) break;
if (true) break;

case 9:
//C
this.state = 30;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 254;BA.debugLine="If size > 10 Then size = size - 5";

case 10:
//if
this.state = 15;
if (_size>10) { 
this.state = 12;
;}if (true) break;

case 12:
//C
this.state = 15;
_size = (float) (_size-5);
if (true) break;

case 15:
//C
this.state = 16;
;
 //BA.debugLineNum = 256;BA.debugLine="If m_isCheckedAnimated = True And isAnimated = Tr";
if (true) break;

case 16:
//if
this.state = 25;
if (parent._m_ischeckedanimated==parent.__c.True && _isanimated==parent.__c.True) { 
this.state = 18;
}else {
this.state = 24;
}if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 257;BA.debugLine="xlbl_CheckBox.Font = IIf(m_isFontAswesome = Fals";
parent._xlbl_checkbox.setFont((anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont)(((parent._m_isfontaswesome==parent.__c.False) ? ((Object)(parent._xui.CreateMaterialIcons((float) (1)))) : ((Object)(parent._xui.CreateFontAwesome((float) (1)))))));
 //BA.debugLineNum = 259;BA.debugLine="Jump";
parent._jump();
 //BA.debugLineNum = 260;BA.debugLine="If (m_CornerRadius <> 0 And xui.IsB4i = False) O";
if (true) break;

case 19:
//if
this.state = 22;
if ((parent._m_cornerradius!=0 && parent._xui.getIsB4i()==parent.__c.False) || parent._m_cornerradius==0) { 
this.state = 21;
}if (true) break;

case 21:
//C
this.state = 22;
 //BA.debugLineNum = 261;BA.debugLine="Sleep(250)";
parent.__c.Sleep(ba,this,(int) (250));
this.state = 31;
return;
case 31:
//C
this.state = 22;
;
 if (true) break;

case 22:
//C
this.state = 25;
;
 //BA.debugLineNum = 265;BA.debugLine="xlbl_CheckBox.SetTextSizeAnimated(250,size)";
parent._xlbl_checkbox.SetTextSizeAnimated((int) (250),_size);
 if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 267;BA.debugLine="xlbl_CheckBox.Font = IIf(m_isFontAswesome = Fals";
parent._xlbl_checkbox.setFont((anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont)(((parent._m_isfontaswesome==parent.__c.False) ? ((Object)(parent._xui.CreateMaterialIcons(_size))) : ((Object)(parent._xui.CreateFontAwesome(_size))))));
 if (true) break;
;
 //BA.debugLineNum = 270;BA.debugLine="If WithEvent = True And m_isEvent = True Then";

case 25:
//if
this.state = 28;
if (_withevent==parent.__c.True && parent._m_isevent==parent.__c.True) { 
this.state = 27;
}if (true) break;

case 27:
//C
this.state = 28;
 //BA.debugLineNum = 271;BA.debugLine="CheckedChange";
parent._checkedchange();
 if (true) break;

case 28:
//C
this.state = -1;
;
 //BA.debugLineNum = 273;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _checkedchange() throws Exception{
 //BA.debugLineNum = 541;BA.debugLine="Private Sub CheckedChange";
 //BA.debugLineNum = 542;BA.debugLine="If xui.SubExists(mCallBack,mEventName & \"_Checked";
if (_xui.SubExists(ba,_mcallback,_meventname+"_CheckedChange",(int) (1))) { 
 //BA.debugLineNum = 543;BA.debugLine="CallSub2(mCallBack,mEventName & \"_CheckedChange\"";
__c.CallSubNew2(ba,_mcallback,_meventname+"_CheckedChange",(Object)(_m_ischecked));
 };
 //BA.debugLineNum = 545;BA.debugLine="End Sub";
return "";
}
public boolean  _checksize(float _size) throws Exception{
anywheresoftware.b4a.objects.StringUtils _stuti = null;
 //BA.debugLineNum = 484;BA.debugLine="Private Sub CheckSize(size As Float) As Boolean";
 //BA.debugLineNum = 485;BA.debugLine="xlbl_CheckBox.TextSize = size";
_xlbl_checkbox.setTextSize(_size);
 //BA.debugLineNum = 488;BA.debugLine="Dim stuti As StringUtils";
_stuti = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 489;BA.debugLine="Return MeasureTextWidth(xlbl_CheckBox.Text,xlbl_";
if (true) return _measuretextwidth(_xlbl_checkbox.getText(),_xlbl_checkbox.getFont())>_xlbl_checkbox.getWidth() || _stuti.MeasureMultilineTextHeight((android.widget.TextView)(_xlbl_checkbox.getObject()),BA.ObjectToCharSequence(_xlbl_checkbox.getText()))>_xlbl_checkbox.getHeight();
 //BA.debugLineNum = 494;BA.debugLine="End Sub";
return false;
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 47;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 48;BA.debugLine="Private mEventName As String 'ignore";
_meventname = "";
 //BA.debugLineNum = 49;BA.debugLine="Private mCallBack As Object 'ignore";
_mcallback = new Object();
 //BA.debugLineNum = 50;BA.debugLine="Public mBase As B4XView";
_mbase = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 51;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 52;BA.debugLine="Public Tag As Object";
_tag = new Object();
 //BA.debugLineNum = 53;BA.debugLine="Private xlbl_CheckBox As B4XView";
_xlbl_checkbox = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 54;BA.debugLine="Private xlbl_Text As B4XView";
_xlbl_text = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 55;BA.debugLine="Private xpnl_ClickPanel As B4XView";
_xpnl_clickpanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 57;BA.debugLine="Private m_Icon As String";
_m_icon = "";
 //BA.debugLineNum = 58;BA.debugLine="Private m_isFontAswesome As Boolean = False";
_m_isfontaswesome = __c.False;
 //BA.debugLineNum = 59;BA.debugLine="Private m_IconColor As Int";
_m_iconcolor = 0;
 //BA.debugLineNum = 60;BA.debugLine="Private m_CheckedBackgroundColor As Int";
_m_checkedbackgroundcolor = 0;
 //BA.debugLineNum = 61;BA.debugLine="Private m_UncheckedBackgroundColor As Int";
_m_uncheckedbackgroundcolor = 0;
 //BA.debugLineNum = 62;BA.debugLine="Private m_UncheckedIconColor As Int";
_m_uncheckediconcolor = 0;
 //BA.debugLineNum = 63;BA.debugLine="Private m_DisabledColor As Int";
_m_disabledcolor = 0;
 //BA.debugLineNum = 64;BA.debugLine="Private m_DisabledIconColor As Int";
_m_disablediconcolor = 0;
 //BA.debugLineNum = 65;BA.debugLine="Private m_isChecked As Boolean = False";
_m_ischecked = __c.False;
 //BA.debugLineNum = 66;BA.debugLine="Private m_BorderWidth As Int";
_m_borderwidth = 0;
 //BA.debugLineNum = 67;BA.debugLine="Private m_CornerRadius As Int";
_m_cornerradius = 0;
 //BA.debugLineNum = 68;BA.debugLine="Private m_isCheckedAnimated As Boolean";
_m_ischeckedanimated = false;
 //BA.debugLineNum = 69;BA.debugLine="Private m_isHaptic As Boolean'Ignore";
_m_ishaptic = false;
 //BA.debugLineNum = 70;BA.debugLine="Private m_isEvent As Boolean = True";
_m_isevent = __c.True;
 //BA.debugLineNum = 71;BA.debugLine="Private m_isEnabled As Boolean";
_m_isenabled = false;
 //BA.debugLineNum = 72;BA.debugLine="Private m_isRound As Boolean";
_m_isround = false;
 //BA.debugLineNum = 73;BA.debugLine="Private m_isFillUncheckedBackgroundColor As Boole";
_m_isfilluncheckedbackgroundcolor = false;
 //BA.debugLineNum = 74;BA.debugLine="Private m_ThemeChangeTransition As String";
_m_themechangetransition = "";
 //BA.debugLineNum = 76;BA.debugLine="Private m_CheckBoxWidthHeight As Float";
_m_checkboxwidthheight = 0f;
 //BA.debugLineNum = 77;BA.debugLine="Private m_CheckBox2TextGap As Float = 10dip";
_m_checkbox2textgap = (float) (__c.DipToCurrent((int) (10)));
 //BA.debugLineNum = 78;BA.debugLine="Private m_CheckBoxGap As Float = 5dip";
_m_checkboxgap = (float) (__c.DipToCurrent((int) (5)));
 //BA.debugLineNum = 80;BA.debugLine="Private xiv_RefreshImage As B4XView";
_xiv_refreshimage = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 82;BA.debugLine="Type AS_CheckBoxAdvanced_Theme(TextColor As Int,C";
;
 //BA.debugLineNum = 84;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createimageview(String _eventname) throws Exception{
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
 //BA.debugLineNum = 477;BA.debugLine="Private Sub CreateImageView(EventName As String) A";
 //BA.debugLineNum = 478;BA.debugLine="Dim iv As ImageView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 479;BA.debugLine="iv.Initialize(EventName)";
_iv.Initialize(ba,_eventname);
 //BA.debugLineNum = 480;BA.debugLine="Return iv";
if (true) return (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iv.getObject()));
 //BA.debugLineNum = 481;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createlabel(String _eventname) throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _tmp_lbl = null;
 //BA.debugLineNum = 472;BA.debugLine="Private Sub CreateLabel(EventName As String) As B4";
 //BA.debugLineNum = 473;BA.debugLine="Dim tmp_lbl As Label : tmp_lbl.Initialize(EventNa";
_tmp_lbl = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 473;BA.debugLine="Dim tmp_lbl As Label : tmp_lbl.Initialize(EventNa";
_tmp_lbl.Initialize(ba,_eventname);
 //BA.debugLineNum = 474;BA.debugLine="Return tmp_lbl";
if (true) return (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_tmp_lbl.getObject()));
 //BA.debugLineNum = 475;BA.debugLine="End Sub";
return null;
}
public String  _designercreateview(Object _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
 //BA.debugLineNum = 152;BA.debugLine="Public Sub DesignerCreateView (Base As Object, Lbl";
 //BA.debugLineNum = 153;BA.debugLine="mBase = Base";
_mbase = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_base));
 //BA.debugLineNum = 154;BA.debugLine="Tag = mBase.Tag";
_tag = _mbase.getTag();
 //BA.debugLineNum = 155;BA.debugLine="mBase.Tag = Me";
_mbase.setTag(this);
 //BA.debugLineNum = 156;BA.debugLine="ini_props(Props)";
_ini_props(_props);
 //BA.debugLineNum = 157;BA.debugLine="xlbl_CheckBox = CreateLabel(\"xlbl_CheckBox\")";
_xlbl_checkbox = _createlabel("xlbl_CheckBox");
 //BA.debugLineNum = 158;BA.debugLine="xlbl_Text = Lbl";
_xlbl_text = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_lbl.getObject()));
 //BA.debugLineNum = 159;BA.debugLine="xpnl_ClickPanel = xui.CreatePanel(\"xpnl_ClickPane";
_xpnl_clickpanel = _xui.CreatePanel(ba,"xpnl_ClickPanel");
 //BA.debugLineNum = 160;BA.debugLine="xpnl_ClickPanel.Color = xui.Color_Transparent";
_xpnl_clickpanel.setColor(_xui.Color_Transparent);
 //BA.debugLineNum = 162;BA.debugLine="mBase.AddView(xlbl_CheckBox,m_CheckBoxGap,0,0,0)";
_mbase.AddView((android.view.View)(_xlbl_checkbox.getObject()),(int) (_m_checkboxgap),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 163;BA.debugLine="mBase.AddView(xlbl_Text,m_CheckBoxWidthHeight + m";
_mbase.AddView((android.view.View)(_xlbl_text.getObject()),(int) (_m_checkboxwidthheight+_m_checkbox2textgap+_xlbl_checkbox.getLeft()),(int) (0),(int) (_mbase.getWidth()-_m_checkboxwidthheight-_m_checkbox2textgap-_xlbl_checkbox.getLeft()),_mbase.getHeight());
 //BA.debugLineNum = 164;BA.debugLine="mBase.AddView(xpnl_ClickPanel,0,0,mBase.Width,mBa";
_mbase.AddView((android.view.View)(_xpnl_clickpanel.getObject()),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 166;BA.debugLine="xlbl_CheckBox.Enabled = m_isEnabled";
_xlbl_checkbox.setEnabled(_m_isenabled);
 //BA.debugLineNum = 168;BA.debugLine="m_Icon = Chr(0xE5CA)";
_m_icon = BA.ObjectToString(__c.Chr(((int)0xe5ca)));
 //BA.debugLineNum = 169;BA.debugLine="xlbl_CheckBox.Text = m_Icon";
_xlbl_checkbox.setText(BA.ObjectToCharSequence(_m_icon));
 //BA.debugLineNum = 171;BA.debugLine="xiv_RefreshImage = CreateImageView(\"\")";
_xiv_refreshimage = _createimageview("");
 //BA.debugLineNum = 172;BA.debugLine="xiv_RefreshImage.Visible = False";
_xiv_refreshimage.setVisible(__c.False);
 //BA.debugLineNum = 173;BA.debugLine="mBase.AddView(xiv_RefreshImage,0,0,mBase.Width,mB";
_mbase.AddView((android.view.View)(_xiv_refreshimage.getObject()),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 175;BA.debugLine="Base_Resize(mBase.Width,mBase.Height)";
_base_resize(_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 177;BA.debugLine="Check(False,False)";
_check(__c.False,__c.False);
 //BA.debugLineNum = 178;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getcheckboxlabel() throws Exception{
 //BA.debugLineNum = 344;BA.debugLine="Public Sub getCheckBoxLabel As B4XView";
 //BA.debugLineNum = 345;BA.debugLine="Return xlbl_CheckBox";
if (true) return _xlbl_checkbox;
 //BA.debugLineNum = 346;BA.debugLine="End Sub";
return null;
}
public float  _getcheckboxwidthheight() throws Exception{
 //BA.debugLineNum = 324;BA.debugLine="Public Sub getCheckBoxWidthHeight As Float";
 //BA.debugLineNum = 325;BA.debugLine="Return m_CheckBoxWidthHeight";
if (true) return _m_checkboxwidthheight;
 //BA.debugLineNum = 326;BA.debugLine="End Sub";
return 0f;
}
public boolean  _getchecked() throws Exception{
 //BA.debugLineNum = 237;BA.debugLine="Public Sub getChecked As Boolean";
 //BA.debugLineNum = 238;BA.debugLine="Return m_isChecked";
if (true) return _m_ischecked;
 //BA.debugLineNum = 239;BA.debugLine="End Sub";
return false;
}
public int  _getdisabledbackgroundcolor() throws Exception{
 //BA.debugLineNum = 393;BA.debugLine="Public Sub getDisabledBackgroundColor As Int";
 //BA.debugLineNum = 394;BA.debugLine="Return  m_DisabledColor";
if (true) return _m_disabledcolor;
 //BA.debugLineNum = 395;BA.debugLine="End Sub";
return 0;
}
public int  _getdisablediconcolor() throws Exception{
 //BA.debugLineNum = 402;BA.debugLine="Public Sub getDisabledIconColor As Int";
 //BA.debugLineNum = 403;BA.debugLine="Return  m_DisabledIconColor";
if (true) return _m_disablediconcolor;
 //BA.debugLineNum = 404;BA.debugLine="End Sub";
return 0;
}
public boolean  _getenabled() throws Exception{
 //BA.debugLineNum = 389;BA.debugLine="Public Sub getEnabled As Boolean";
 //BA.debugLineNum = 390;BA.debugLine="Return m_isEnabled";
if (true) return _m_isenabled;
 //BA.debugLineNum = 391;BA.debugLine="End Sub";
return false;
}
public int  _geticoncolor() throws Exception{
 //BA.debugLineNum = 364;BA.debugLine="Public Sub getIconColor As Int";
 //BA.debugLineNum = 365;BA.debugLine="Return m_IconColor";
if (true) return _m_iconcolor;
 //BA.debugLineNum = 366;BA.debugLine="End Sub";
return 0;
}
public boolean  _getisevent() throws Exception{
 //BA.debugLineNum = 419;BA.debugLine="Public Sub getisEvent As Boolean";
 //BA.debugLineNum = 420;BA.debugLine="Return m_isEvent";
if (true) return _m_isevent;
 //BA.debugLineNum = 421;BA.debugLine="End Sub";
return false;
}
public boolean  _getisfilluncheckedbackgroundcolor() throws Exception{
 //BA.debugLineNum = 319;BA.debugLine="Public Sub getisFillUncheckedBackgroundColor As Bo";
 //BA.debugLineNum = 320;BA.debugLine="Return m_isFillUncheckedBackgroundColor";
if (true) return _m_isfilluncheckedbackgroundcolor;
 //BA.debugLineNum = 321;BA.debugLine="End Sub";
return false;
}
public boolean  _getisfontaswesome() throws Exception{
 //BA.debugLineNum = 427;BA.debugLine="Public Sub getisFontAswesome As Boolean";
 //BA.debugLineNum = 428;BA.debugLine="Return m_isFontAswesome";
if (true) return _m_isfontaswesome;
 //BA.debugLineNum = 429;BA.debugLine="End Sub";
return false;
}
public boolean  _getishaptic() throws Exception{
 //BA.debugLineNum = 411;BA.debugLine="Public Sub getisHaptic As Boolean";
 //BA.debugLineNum = 412;BA.debugLine="Return m_isHaptic";
if (true) return _m_ishaptic;
 //BA.debugLineNum = 413;BA.debugLine="End Sub";
return false;
}
public boolean  _getisround() throws Exception{
 //BA.debugLineNum = 295;BA.debugLine="Public Sub getisRound As Boolean";
 //BA.debugLineNum = 296;BA.debugLine="Return m_isRound";
if (true) return _m_isround;
 //BA.debugLineNum = 297;BA.debugLine="End Sub";
return false;
}
public String  _gettext() throws Exception{
 //BA.debugLineNum = 332;BA.debugLine="Public Sub getText As String";
 //BA.debugLineNum = 333;BA.debugLine="Return xlbl_Text.Text";
if (true) return _xlbl_text.getText();
 //BA.debugLineNum = 334;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _gettextlabel() throws Exception{
 //BA.debugLineNum = 340;BA.debugLine="Public Sub getTextLabel As B4XView";
 //BA.debugLineNum = 341;BA.debugLine="Return xlbl_Text";
if (true) return _xlbl_text;
 //BA.debugLineNum = 342;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme  _gettheme_dark() throws Exception{
b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme _theme = null;
 //BA.debugLineNum = 114;BA.debugLine="Public Sub getTheme_Dark As AS_CheckBoxAdvanced_Th";
 //BA.debugLineNum = 116;BA.debugLine="Dim Theme As AS_CheckBoxAdvanced_Theme";
_theme = new b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme();
 //BA.debugLineNum = 117;BA.debugLine="Theme.Initialize";
_theme.Initialize();
 //BA.debugLineNum = 118;BA.debugLine="Theme.CheckedBackgroundColor = xui.Color_White";
_theme.CheckedBackgroundColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 119;BA.debugLine="Theme.IconColor = xui.Color_Black";
_theme.IconColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 120;BA.debugLine="Theme.UncheckedBackgroundColor = xui.Color_White";
_theme.UncheckedBackgroundColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 121;BA.debugLine="Theme.UncheckedIconColor = xui.Color_ARGB(0,255,2";
_theme.UncheckedIconColor /*int*/  = _xui.Color_ARGB((int) (0),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 122;BA.debugLine="Theme.DisabledBackgroundColor = xui.Color_ARGB(25";
_theme.DisabledBackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (60),(int) (64),(int) (67));
 //BA.debugLineNum = 123;BA.debugLine="Theme.DisabledIconColor = xui.Color_ARGB(152,255,";
_theme.DisabledIconColor /*int*/  = _xui.Color_ARGB((int) (152),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 124;BA.debugLine="Theme.TextColor = xui.Color_White";
_theme.TextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 126;BA.debugLine="Return Theme";
if (true) return _theme;
 //BA.debugLineNum = 128;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme  _gettheme_light() throws Exception{
b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme _theme = null;
 //BA.debugLineNum = 130;BA.debugLine="Public Sub getTheme_Light As AS_CheckBoxAdvanced_T";
 //BA.debugLineNum = 132;BA.debugLine="Dim Theme As AS_CheckBoxAdvanced_Theme";
_theme = new b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme();
 //BA.debugLineNum = 133;BA.debugLine="Theme.Initialize";
_theme.Initialize();
 //BA.debugLineNum = 134;BA.debugLine="Theme.CheckedBackgroundColor = xui.Color_ARGB(255";
_theme.CheckedBackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (19),(int) (20),(int) (22));
 //BA.debugLineNum = 135;BA.debugLine="Theme.IconColor = xui.Color_White";
_theme.IconColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 136;BA.debugLine="Theme.UncheckedBackgroundColor = xui.Color_ARGB(2";
_theme.UncheckedBackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (19),(int) (20),(int) (22));
 //BA.debugLineNum = 137;BA.debugLine="Theme.UncheckedIconColor = xui.Color_ARGB(0,255,2";
_theme.UncheckedIconColor /*int*/  = _xui.Color_ARGB((int) (0),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 138;BA.debugLine="Theme.DisabledBackgroundColor = xui.Color_ARGB(25";
_theme.DisabledBackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (60),(int) (64),(int) (67));
 //BA.debugLineNum = 139;BA.debugLine="Theme.DisabledIconColor = xui.Color_ARGB(152,255,";
_theme.DisabledIconColor /*int*/  = _xui.Color_ARGB((int) (152),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 140;BA.debugLine="Theme.TextColor = xui.Color_Black";
_theme.TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 142;BA.debugLine="Return Theme";
if (true) return _theme;
 //BA.debugLineNum = 144;BA.debugLine="End Sub";
return null;
}
public int  _getuncheckedbackgroundcolor() throws Exception{
 //BA.debugLineNum = 311;BA.debugLine="Public Sub getUncheckedBackgroundColor As Int";
 //BA.debugLineNum = 312;BA.debugLine="Return m_UncheckedBackgroundColor";
if (true) return _m_uncheckedbackgroundcolor;
 //BA.debugLineNum = 313;BA.debugLine="End Sub";
return 0;
}
public int  _getuncheckediconcolor() throws Exception{
 //BA.debugLineNum = 303;BA.debugLine="Public Sub getUncheckedIconColor As Int";
 //BA.debugLineNum = 304;BA.debugLine="Return m_UncheckedIconColor";
if (true) return _m_uncheckediconcolor;
 //BA.debugLineNum = 305;BA.debugLine="End Sub";
return 0;
}
public String  _ini_props(anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
 //BA.debugLineNum = 180;BA.debugLine="Private Sub ini_props(Props As Map)";
 //BA.debugLineNum = 181;BA.debugLine="m_isEnabled = Props.GetDefault(\"Enabled\",True)";
_m_isenabled = BA.ObjectToBoolean(_props.GetDefault((Object)("Enabled"),(Object)(__c.True)));
 //BA.debugLineNum = 182;BA.debugLine="m_ThemeChangeTransition = Props.GetDefault(\"Theme";
_m_themechangetransition = BA.ObjectToString(_props.GetDefault((Object)("ThemeChangeTransition"),(Object)("None")));
 //BA.debugLineNum = 183;BA.debugLine="m_CheckedBackgroundColor = xui.PaintOrColorToColo";
_m_checkedbackgroundcolor = _xui.PaintOrColorToColor(_props.Get((Object)("CheckedBackgroundColor")));
 //BA.debugLineNum = 184;BA.debugLine="m_IconColor = xui.PaintOrColorToColor(Props.Get(\"";
_m_iconcolor = _xui.PaintOrColorToColor(_props.Get((Object)("IconColor")));
 //BA.debugLineNum = 185;BA.debugLine="m_DisabledColor = xui.PaintOrColorToColor(Props.G";
_m_disabledcolor = _xui.PaintOrColorToColor(_props.Get((Object)("DisabledBackgroundColor")));
 //BA.debugLineNum = 186;BA.debugLine="m_DisabledIconColor = xui.PaintOrColorToColor(Pro";
_m_disablediconcolor = _xui.PaintOrColorToColor(_props.Get((Object)("DisabledIconColor")));
 //BA.debugLineNum = 187;BA.debugLine="m_BorderWidth = Props.Get(\"BorderWidth\")";
_m_borderwidth = (int)(BA.ObjectToNumber(_props.Get((Object)("BorderWidth"))));
 //BA.debugLineNum = 188;BA.debugLine="m_CornerRadius = Props.Get(\"CornerRadius\")";
_m_cornerradius = (int)(BA.ObjectToNumber(_props.Get((Object)("CornerRadius"))));
 //BA.debugLineNum = 189;BA.debugLine="m_isCheckedAnimated = Props.Get(\"CheckedAnimated\"";
_m_ischeckedanimated = BA.ObjectToBoolean(_props.Get((Object)("CheckedAnimated")));
 //BA.debugLineNum = 190;BA.debugLine="m_isHaptic = Props.Get(\"HapticFeedback\")";
_m_ishaptic = BA.ObjectToBoolean(_props.Get((Object)("HapticFeedback")));
 //BA.debugLineNum = 191;BA.debugLine="m_isChecked = Props.GetDefault(\"Checked\",False)";
_m_ischecked = BA.ObjectToBoolean(_props.GetDefault((Object)("Checked"),(Object)(__c.False)));
 //BA.debugLineNum = 192;BA.debugLine="m_isFillUncheckedBackgroundColor = Props.GetDefau";
_m_isfilluncheckedbackgroundcolor = BA.ObjectToBoolean(_props.GetDefault((Object)("FillUncheckedBackgroundColor"),(Object)(__c.False)));
 //BA.debugLineNum = 193;BA.debugLine="m_UncheckedBackgroundColor = xui.PaintOrColorToCo";
_m_uncheckedbackgroundcolor = _xui.PaintOrColorToColor(_props.GetDefault((Object)("UncheckedBackgroundColor"),(Object)(_xui.Color_ARGB((int) (255),(int) (19),(int) (20),(int) (22)))));
 //BA.debugLineNum = 194;BA.debugLine="m_UncheckedIconColor = xui.PaintOrColorToColor(Pr";
_m_uncheckediconcolor = _xui.PaintOrColorToColor(_props.GetDefault((Object)("UncheckedIconColor"),(Object)(_xui.Color_ARGB((int) (0),(int) (255),(int) (255),(int) (255)))));
 //BA.debugLineNum = 195;BA.debugLine="m_isRound = Props.GetDefault(\"Round\",False)";
_m_isround = BA.ObjectToBoolean(_props.GetDefault((Object)("Round"),(Object)(__c.False)));
 //BA.debugLineNum = 197;BA.debugLine="m_CheckBoxWidthHeight = DipToCurrent(Props.Get(\"C";
_m_checkboxwidthheight = (float) (__c.DipToCurrent((int)(BA.ObjectToNumber(_props.Get((Object)("CheckBoxWidthHeight"))))));
 //BA.debugLineNum = 198;BA.debugLine="m_CheckBox2TextGap = DipToCurrent(Props.GetDefaul";
_m_checkbox2textgap = (float) (__c.DipToCurrent((int)(BA.ObjectToNumber(_props.GetDefault((Object)("CheckBox2TextGap"),(Object)(__c.DipToCurrent((int) (10))))))));
 //BA.debugLineNum = 200;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callback,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 146;BA.debugLine="Public Sub Initialize (Callback As Object, EventNa";
 //BA.debugLineNum = 147;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 148;BA.debugLine="mCallBack = Callback";
_mcallback = _callback;
 //BA.debugLineNum = 149;BA.debugLine="End Sub";
return "";
}
public void  _jump() throws Exception{
ResumableSub_Jump rsub = new ResumableSub_Jump(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Jump extends BA.ResumableSub {
public ResumableSub_Jump(b4a.ldm.as_checkboxadvanced parent) {
this.parent = parent;
}
b4a.ldm.as_checkboxadvanced parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = -1;
 //BA.debugLineNum = 283;BA.debugLine="xlbl_CheckBox.SetLayoutAnimated(250,m_CheckBoxGap";
parent._xlbl_checkbox.SetLayoutAnimated((int) (250),(int) (parent._m_checkboxgap+parent._m_checkboxwidthheight/(double)4),(int) (parent._mbase.getHeight()/(double)2-parent._m_checkboxwidthheight/(double)4),(int) (parent._m_checkboxwidthheight/(double)2),(int) (parent._m_checkboxwidthheight/(double)2));
 //BA.debugLineNum = 284;BA.debugLine="Sleep(250)";
parent.__c.Sleep(ba,this,(int) (250));
this.state = 1;
return;
case 1:
//C
this.state = -1;
;
 //BA.debugLineNum = 285;BA.debugLine="xlbl_CheckBox.SetLayoutAnimated(250,m_CheckBoxGap";
parent._xlbl_checkbox.SetLayoutAnimated((int) (250),(int) (parent._m_checkboxgap),(int) (parent._mbase.getHeight()/(double)2-parent._m_checkboxwidthheight/(double)2),(int) (parent._m_checkboxwidthheight),(int) (parent._m_checkboxwidthheight));
 //BA.debugLineNum = 287;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public int  _measuretextheight(String _text,anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _font1) throws Exception{
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _bmp = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper _cvs = null;
 //BA.debugLineNum = 518;BA.debugLine="Private Sub MeasureTextHeight(Text As String, Font";
 //BA.debugLineNum = 520;BA.debugLine="Private bmp As Bitmap";
_bmp = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
 //BA.debugLineNum = 521;BA.debugLine="bmp.InitializeMutable(1, 1)'ignore";
_bmp.InitializeMutable((int) (1),(int) (1));
 //BA.debugLineNum = 522;BA.debugLine="Private cvs As Canvas";
_cvs = new anywheresoftware.b4a.objects.drawable.CanvasWrapper();
 //BA.debugLineNum = 523;BA.debugLine="cvs.Initialize2(bmp)";
_cvs.Initialize2((android.graphics.Bitmap)(_bmp.getObject()));
 //BA.debugLineNum = 524;BA.debugLine="Return cvs.MeasureStringHeight(Text, Font1.ToNati";
if (true) return (int) (_cvs.MeasureStringHeight(_text,(android.graphics.Typeface)(_font1.ToNativeFont().getObject()),_font1.getSize()));
 //BA.debugLineNum = 537;BA.debugLine="End Sub";
return 0;
}
public int  _measuretextwidth(String _text,anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _font1) throws Exception{
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _bmp = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper _cvs = null;
 //BA.debugLineNum = 497;BA.debugLine="Private Sub MeasureTextWidth(Text As String, Font1";
 //BA.debugLineNum = 499;BA.debugLine="Private bmp As Bitmap";
_bmp = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
 //BA.debugLineNum = 500;BA.debugLine="bmp.InitializeMutable(1, 1)'ignore";
_bmp.InitializeMutable((int) (1),(int) (1));
 //BA.debugLineNum = 501;BA.debugLine="Private cvs As Canvas";
_cvs = new anywheresoftware.b4a.objects.drawable.CanvasWrapper();
 //BA.debugLineNum = 502;BA.debugLine="cvs.Initialize2(bmp)";
_cvs.Initialize2((android.graphics.Bitmap)(_bmp.getObject()));
 //BA.debugLineNum = 503;BA.debugLine="Return cvs.MeasureStringWidth(Text, Font1.ToNativ";
if (true) return (int) (_cvs.MeasureStringWidth(_text,(android.graphics.Typeface)(_font1.ToNativeFont().getObject()),_font1.getSize()));
 //BA.debugLineNum = 515;BA.debugLine="End Sub";
return 0;
}
public String  _refresh() throws Exception{
 //BA.debugLineNum = 241;BA.debugLine="Public Sub Refresh";
 //BA.debugLineNum = 242;BA.debugLine="Base_Resize(mBase.Width,mBase.Height)";
_base_resize(_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 243;BA.debugLine="End Sub";
return "";
}
public String  _setbordercornerradius(int _radius) throws Exception{
 //BA.debugLineNum = 354;BA.debugLine="Public Sub setBorderCornerRadius(radius As Int)";
 //BA.debugLineNum = 355;BA.debugLine="m_CornerRadius = radius";
_m_cornerradius = _radius;
 //BA.debugLineNum = 356;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 357;BA.debugLine="End Sub";
return "";
}
public String  _setborderwidth(int _width) throws Exception{
 //BA.debugLineNum = 359;BA.debugLine="Public Sub setBorderWidth(width As Int)";
 //BA.debugLineNum = 360;BA.debugLine="m_BorderWidth = width";
_m_borderwidth = _width;
 //BA.debugLineNum = 361;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 362;BA.debugLine="End Sub";
return "";
}
public String  _setcheckboxwidthheight(float _widthheight) throws Exception{
 //BA.debugLineNum = 328;BA.debugLine="Public Sub setCheckBoxWidthHeight(WidthHeight As F";
 //BA.debugLineNum = 329;BA.debugLine="m_CheckBoxWidthHeight = WidthHeight";
_m_checkboxwidthheight = _widthheight;
 //BA.debugLineNum = 330;BA.debugLine="End Sub";
return "";
}
public String  _setchecked(boolean _b_checked) throws Exception{
 //BA.debugLineNum = 232;BA.debugLine="Public Sub setChecked(b_checked As Boolean)";
 //BA.debugLineNum = 233;BA.debugLine="m_isChecked = b_checked";
_m_ischecked = _b_checked;
 //BA.debugLineNum = 234;BA.debugLine="Check(m_isCheckedAnimated,True)";
_check(_m_ischeckedanimated,__c.True);
 //BA.debugLineNum = 235;BA.debugLine="End Sub";
return "";
}
public String  _setcheckedanimated(boolean _animated) throws Exception{
 //BA.debugLineNum = 378;BA.debugLine="Public Sub setCheckedAnimated(animated As Boolean)";
 //BA.debugLineNum = 379;BA.debugLine="m_isCheckedAnimated = animated";
_m_ischeckedanimated = _animated;
 //BA.debugLineNum = 380;BA.debugLine="End Sub";
return "";
}
public String  _setcheckedbackgroundcolor(int _crl) throws Exception{
 //BA.debugLineNum = 373;BA.debugLine="Public Sub setCheckedBackgroundColor(crl As Int)";
 //BA.debugLineNum = 374;BA.debugLine="m_CheckedBackgroundColor = crl";
_m_checkedbackgroundcolor = _crl;
 //BA.debugLineNum = 375;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 376;BA.debugLine="End Sub";
return "";
}
public String  _setdisabledbackgroundcolor(int _crl) throws Exception{
 //BA.debugLineNum = 397;BA.debugLine="Public Sub setDisabledBackgroundColor(crl As Int)";
 //BA.debugLineNum = 398;BA.debugLine="m_DisabledColor = crl";
_m_disabledcolor = _crl;
 //BA.debugLineNum = 399;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 400;BA.debugLine="End Sub";
return "";
}
public String  _setdisablediconcolor(int _crl) throws Exception{
 //BA.debugLineNum = 406;BA.debugLine="Public Sub setDisabledIconColor(crl As Int)";
 //BA.debugLineNum = 407;BA.debugLine="m_DisabledIconColor = crl";
_m_disablediconcolor = _crl;
 //BA.debugLineNum = 408;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 409;BA.debugLine="End Sub";
return "";
}
public String  _setenabled(boolean _enable) throws Exception{
 //BA.debugLineNum = 382;BA.debugLine="Public Sub setEnabled(enable As Boolean)";
 //BA.debugLineNum = 383;BA.debugLine="m_isEnabled = enable";
_m_isenabled = _enable;
 //BA.debugLineNum = 384;BA.debugLine="mBase.Enabled = enable";
_mbase.setEnabled(_enable);
 //BA.debugLineNum = 385;BA.debugLine="xlbl_CheckBox.Enabled = enable";
_xlbl_checkbox.setEnabled(_enable);
 //BA.debugLineNum = 386;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 387;BA.debugLine="End Sub";
return "";
}
public String  _seticon(String _icon,boolean _isfontawesome) throws Exception{
 //BA.debugLineNum = 348;BA.debugLine="Public Sub SetIcon(icon As String,isfontawesome As";
 //BA.debugLineNum = 349;BA.debugLine="m_Icon = icon";
_m_icon = _icon;
 //BA.debugLineNum = 350;BA.debugLine="m_isFontAswesome = isfontawesome";
_m_isfontaswesome = _isfontawesome;
 //BA.debugLineNum = 351;BA.debugLine="If m_isChecked = True Then Check(False,False)";
if (_m_ischecked==__c.True) { 
_check(__c.False,__c.False);};
 //BA.debugLineNum = 352;BA.debugLine="End Sub";
return "";
}
public String  _seticoncolor(int _color) throws Exception{
 //BA.debugLineNum = 368;BA.debugLine="Public Sub setIconColor(Color As Int)";
 //BA.debugLineNum = 369;BA.debugLine="m_IconColor = Color";
_m_iconcolor = _color;
 //BA.debugLineNum = 370;BA.debugLine="UpdateStyle";
_updatestyle();
 //BA.debugLineNum = 371;BA.debugLine="End Sub";
return "";
}
public String  _setisevent(boolean _enabled) throws Exception{
 //BA.debugLineNum = 423;BA.debugLine="Public Sub setisEvent(Enabled As Boolean)";
 //BA.debugLineNum = 424;BA.debugLine="m_isEvent = Enabled";
_m_isevent = _enabled;
 //BA.debugLineNum = 425;BA.debugLine="End Sub";
return "";
}
public String  _setisfilluncheckedbackgroundcolor(boolean _filluncheckedbackgroundcolor) throws Exception{
 //BA.debugLineNum = 315;BA.debugLine="Public Sub setisFillUncheckedBackgroundColor(FillU";
 //BA.debugLineNum = 316;BA.debugLine="m_isFillUncheckedBackgroundColor = FillUncheckedB";
_m_isfilluncheckedbackgroundcolor = _filluncheckedbackgroundcolor;
 //BA.debugLineNum = 317;BA.debugLine="End Sub";
return "";
}
public String  _setisfontaswesome(boolean _fontawesome) throws Exception{
 //BA.debugLineNum = 431;BA.debugLine="Public Sub setisFontAswesome(FontAwesome As Boolea";
 //BA.debugLineNum = 432;BA.debugLine="m_isFontAswesome = FontAwesome";
_m_isfontaswesome = _fontawesome;
 //BA.debugLineNum = 433;BA.debugLine="End Sub";
return "";
}
public String  _setishaptic(boolean _enabled) throws Exception{
 //BA.debugLineNum = 415;BA.debugLine="Public Sub setisHaptic(Enabled As Boolean)";
 //BA.debugLineNum = 416;BA.debugLine="m_isHaptic = Enabled";
_m_ishaptic = _enabled;
 //BA.debugLineNum = 417;BA.debugLine="End Sub";
return "";
}
public String  _setisround(boolean _isround) throws Exception{
 //BA.debugLineNum = 291;BA.debugLine="Public Sub setisround(isRound As Boolean)";
 //BA.debugLineNum = 292;BA.debugLine="m_isRound = isRound";
_m_isround = _isround;
 //BA.debugLineNum = 293;BA.debugLine="End Sub";
return "";
}
public String  _settext(String _text) throws Exception{
 //BA.debugLineNum = 336;BA.debugLine="Public Sub setText(Text As String)";
 //BA.debugLineNum = 337;BA.debugLine="xlbl_Text.Text = Text";
_xlbl_text.setText(BA.ObjectToCharSequence(_text));
 //BA.debugLineNum = 338;BA.debugLine="End Sub";
return "";
}
public void  _settheme(b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme _theme) throws Exception{
ResumableSub_setTheme rsub = new ResumableSub_setTheme(this,_theme);
rsub.resume(ba, null);
}
public static class ResumableSub_setTheme extends BA.ResumableSub {
public ResumableSub_setTheme(b4a.ldm.as_checkboxadvanced parent,b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme _theme) {
this.parent = parent;
this._theme = _theme;
}
b4a.ldm.as_checkboxadvanced parent;
b4a.ldm.as_checkboxadvanced._as_checkboxadvanced_theme _theme;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 88;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 89;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 91;BA.debugLine="m_CheckedBackgroundColor = Theme.CheckedBackgroun";
parent._m_checkedbackgroundcolor = _theme.CheckedBackgroundColor /*int*/ ;
 //BA.debugLineNum = 92;BA.debugLine="m_IconColor = Theme.IconColor";
parent._m_iconcolor = _theme.IconColor /*int*/ ;
 //BA.debugLineNum = 93;BA.debugLine="m_UncheckedBackgroundColor = Theme.UncheckedBackg";
parent._m_uncheckedbackgroundcolor = _theme.UncheckedBackgroundColor /*int*/ ;
 //BA.debugLineNum = 94;BA.debugLine="m_UncheckedIconColor = Theme.UncheckedIconColor";
parent._m_uncheckediconcolor = _theme.UncheckedIconColor /*int*/ ;
 //BA.debugLineNum = 95;BA.debugLine="m_DisabledColor = Theme.DisabledBackgroundColor";
parent._m_disabledcolor = _theme.DisabledBackgroundColor /*int*/ ;
 //BA.debugLineNum = 96;BA.debugLine="m_DisabledIconColor = Theme.DisabledIconColor";
parent._m_disablediconcolor = _theme.DisabledIconColor /*int*/ ;
 //BA.debugLineNum = 97;BA.debugLine="xlbl_Text.TextColor = Theme.TextColor";
parent._xlbl_text.setTextColor(_theme.TextColor /*int*/ );
 //BA.debugLineNum = 100;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 7;
return;
case 7:
//C
this.state = 1;
;
 //BA.debugLineNum = 102;BA.debugLine="UpdateStyle";
parent._updatestyle();
 //BA.debugLineNum = 104;BA.debugLine="Select m_ThemeChangeTransition";
if (true) break;

case 1:
//select
this.state = 6;
switch (BA.switchObjectToInt(parent._m_themechangetransition,"None","Fade")) {
case 0: {
this.state = 3;
if (true) break;
}
case 1: {
this.state = 5;
if (true) break;
}
}
if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 106;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 108;BA.debugLine="Sleep(250)";
parent.__c.Sleep(ba,this,(int) (250));
this.state = 8;
return;
case 8:
//C
this.state = 6;
;
 //BA.debugLineNum = 109;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(250,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (250),parent.__c.False);
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 112;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _setuncheckedbackgroundcolor(int _uncheckedbackgroundcolor) throws Exception{
 //BA.debugLineNum = 307;BA.debugLine="Public Sub setUncheckedBackgroundColor(UncheckedBa";
 //BA.debugLineNum = 308;BA.debugLine="m_UncheckedBackgroundColor = UncheckedBackgroundC";
_m_uncheckedbackgroundcolor = _uncheckedbackgroundcolor;
 //BA.debugLineNum = 309;BA.debugLine="End Sub";
return "";
}
public String  _setuncheckediconcolor(int _uncheckediconcolor) throws Exception{
 //BA.debugLineNum = 299;BA.debugLine="Public Sub setUncheckedIconColor(UncheckedIconColo";
 //BA.debugLineNum = 300;BA.debugLine="m_UncheckedIconColor = UncheckedIconColor";
_m_uncheckediconcolor = _uncheckediconcolor;
 //BA.debugLineNum = 301;BA.debugLine="End Sub";
return "";
}
public String  _updatestyle() throws Exception{
int _backgroundcolor = 0;
int _iconcolor = 0;
 //BA.debugLineNum = 215;BA.debugLine="Private Sub UpdateStyle";
 //BA.debugLineNum = 216;BA.debugLine="Dim BackgroundColor As Int = m_CheckedBackgroundC";
_backgroundcolor = _m_checkedbackgroundcolor;
 //BA.debugLineNum = 217;BA.debugLine="Dim IconColor As Int = m_IconColor";
_iconcolor = _m_iconcolor;
 //BA.debugLineNum = 218;BA.debugLine="If m_isEnabled = False Then";
if (_m_isenabled==__c.False) { 
 //BA.debugLineNum = 219;BA.debugLine="BackgroundColor = m_DisabledColor";
_backgroundcolor = _m_disabledcolor;
 //BA.debugLineNum = 220;BA.debugLine="IconColor = m_DisabledIconColor";
_iconcolor = _m_disablediconcolor;
 }else if(_m_ischecked==__c.False) { 
 //BA.debugLineNum = 222;BA.debugLine="BackgroundColor = m_UncheckedBackgroundColor";
_backgroundcolor = _m_uncheckedbackgroundcolor;
 //BA.debugLineNum = 223;BA.debugLine="IconColor = m_UncheckedIconColor";
_iconcolor = _m_uncheckediconcolor;
 };
 //BA.debugLineNum = 226;BA.debugLine="xlbl_CheckBox.SetColorAndBorder(IIf(m_isFillUnche";
_xlbl_checkbox.SetColorAndBorder((int)(BA.ObjectToNumber(((_m_isfilluncheckedbackgroundcolor || _m_ischecked) ? ((Object)(_backgroundcolor)) : ((Object)(_xui.Color_Transparent))))),_m_borderwidth,_backgroundcolor,(int)(BA.ObjectToNumber(((_m_isround) ? ((Object)(_xlbl_checkbox.getHeight()/(double)2)) : ((Object)(_m_cornerradius))))));
 //BA.debugLineNum = 227;BA.debugLine="xlbl_CheckBox.TextColor = IconColor";
_xlbl_checkbox.setTextColor(_iconcolor);
 //BA.debugLineNum = 229;BA.debugLine="End Sub";
return "";
}
public String  _xlbl_checkbox_click() throws Exception{
 //BA.debugLineNum = 459;BA.debugLine="Private Sub xlbl_CheckBox_Click";
 //BA.debugLineNum = 460;BA.debugLine="If m_isEnabled = False Then Return";
if (_m_isenabled==__c.False) { 
if (true) return "";};
 //BA.debugLineNum = 461;BA.debugLine="If m_isHaptic Then XUIViewsUtils.PerformHapticFee";
if (_m_ishaptic) { 
_xuiviewsutils._performhapticfeedback /*String*/ (ba,_mbase);};
 //BA.debugLineNum = 462;BA.debugLine="If m_isChecked = True Then";
if (_m_ischecked==__c.True) { 
 //BA.debugLineNum = 463;BA.debugLine="m_isChecked = False";
_m_ischecked = __c.False;
 //BA.debugLineNum = 464;BA.debugLine="Check(m_isCheckedAnimated,True)";
_check(_m_ischeckedanimated,__c.True);
 }else {
 //BA.debugLineNum = 466;BA.debugLine="m_isChecked = True";
_m_ischecked = __c.True;
 //BA.debugLineNum = 467;BA.debugLine="Check(m_isCheckedAnimated,True)";
_check(_m_ischeckedanimated,__c.True);
 };
 //BA.debugLineNum = 469;BA.debugLine="End Sub";
return "";
}
public String  _xpnl_clickpanel_click() throws Exception{
 //BA.debugLineNum = 443;BA.debugLine="Private Sub xpnl_ClickPanel_Click";
 //BA.debugLineNum = 444;BA.debugLine="If m_isEnabled = False Then Return";
if (_m_isenabled==__c.False) { 
if (true) return "";};
 //BA.debugLineNum = 445;BA.debugLine="xlbl_CheckBox_Click";
_xlbl_checkbox_click();
 //BA.debugLineNum = 446;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
