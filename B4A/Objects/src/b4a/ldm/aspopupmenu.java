package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class aspopupmenu extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.aspopupmenu");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.aspopupmenu.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public Object _mcallback = null;
public String _meventname = "";
public b4a.ldm.aspopupmenu._aspm_itemlabelproperties _g_itemlabelproperties = null;
public b4a.ldm.aspopupmenu._aspm_titlelabelproperties _g_titlelabelproperties = null;
public b4a.ldm.aspopupmenu._aspm_triangleproperties _g_triangleproperties = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_background = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _background = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_triangle = null;
public float _item_height = 0f;
public float _max_x = 0f;
public float _max_y = 0f;
public int _max_endlessloop = 0;
public int[] _lefttop_root = null;
public int _autohidems = 0;
public int _closedurationms = 0;
public int _opendurationms = 0;
public String _g_orientationvertical = "";
public String _g_orientationhorizontal = "";
public boolean _g_isinspecialcontainer = false;
public boolean _acthasactionbar = false;
public boolean _hastitle = false;
public boolean _hasdividers = false;
public int _g_item_count = 0;
public int _g_dividerheight = 0;
public boolean _g_dividerenabled = false;
public int _g_dividercolor = 0;
public boolean _g_isopen = false;
public boolean _g_closeafteritemclick = false;
public float _m_menuviewgap = 0f;
public boolean _m_showtriangle = false;
public int _m_clickcolor = 0;
public int _m_backgroundpanelcolor = 0;
public float _m_cornerradius = 0f;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public static class _aspm_itemlabelproperties{
public boolean IsInitialized;
public int TextColor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public String TextAlignment_Vertical;
public String TextAlignment_Horizontal;
public int BackgroundColor;
public int ItemBackgroundColor;
public float LeftRightPadding;
public void Initialize() {
IsInitialized = true;
TextColor = 0;
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
TextAlignment_Vertical = "";
TextAlignment_Horizontal = "";
BackgroundColor = 0;
ItemBackgroundColor = 0;
LeftRightPadding = 0f;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _aspm_titlelabelproperties{
public boolean IsInitialized;
public int TextColor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public String TextAlignment_Vertical;
public String TextAlignment_Horizontal;
public int BackgroundColor;
public int ItemBackgroundColor;
public float LeftRightPadding;
public float Height;
public void Initialize() {
IsInitialized = true;
TextColor = 0;
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
TextAlignment_Vertical = "";
TextAlignment_Horizontal = "";
BackgroundColor = 0;
ItemBackgroundColor = 0;
LeftRightPadding = 0f;
Height = 0f;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _aspm_triangleproperties{
public boolean IsInitialized;
public int Color;
public float Width;
public float Height;
public float Left;
public float Top;
public void Initialize() {
IsInitialized = true;
Color = 0;
Width = 0f;
Height = 0f;
Left = 0f;
Top = 0f;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _adddivider() throws Exception{
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_divider = null;
 //BA.debugLineNum = 192;BA.debugLine="Private Sub AddDivider";
 //BA.debugLineNum = 194;BA.debugLine="RemoveDividers";
_removedividers();
 //BA.debugLineNum = 196;BA.debugLine="If g_DividerEnabled = True Then";
if (_g_dividerenabled==__c.True) { 
 //BA.debugLineNum = 198;BA.debugLine="For i = 1 To xpnl_background.NumberOfViews -1";
{
final int step3 = 1;
final int limit3 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (1) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 199;BA.debugLine="Dim xpnl_divider As B4XView = xui.CreatePanel(\"";
_xpnl_divider = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_divider = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 200;BA.debugLine="xpnl_divider.Tag = \"divider\"";
_xpnl_divider.setTag((Object)("divider"));
 //BA.debugLineNum = 201;BA.debugLine="xpnl_divider.Color = g_DividerColor";
_xpnl_divider.setColor(_g_dividercolor);
 //BA.debugLineNum = 202;BA.debugLine="xpnl_background.AddView(xpnl_divider,0,0,xpnl_b";
_xpnl_background.AddView((android.view.View)(_xpnl_divider.getObject()),(int) (0),(int) (0),_xpnl_background.getWidth(),_g_dividerheight);
 }
};
 //BA.debugLineNum = 204;BA.debugLine="HasDividers = True";
_hasdividers = __c.True;
 };
 //BA.debugLineNum = 207;BA.debugLine="End Sub";
return "";
}
public String  _addmenuitem(String _text,Object _tag) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_item_background = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_text = null;
 //BA.debugLineNum = 146;BA.debugLine="Public Sub AddMenuItem(text As String,tag As Objec";
 //BA.debugLineNum = 148;BA.debugLine="Dim xpnl_item_background As B4XView = xui.CreateP";
_xpnl_item_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_item_background = _xui.CreatePanel(ba,"item");
 //BA.debugLineNum = 149;BA.debugLine="xpnl_item_background.Tag = \"item\"";
_xpnl_item_background.setTag((Object)("item"));
 //BA.debugLineNum = 150;BA.debugLine="xpnl_item_background.Color = g_ItemLabelPropertie";
_xpnl_item_background.setColor(_g_itemlabelproperties.ItemBackgroundColor /*int*/ );
 //BA.debugLineNum = 151;BA.debugLine="Dim xlbl_text As B4XView = CreateLabel(\"\")";
_xlbl_text = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_text = _createlabel("");
 //BA.debugLineNum = 152;BA.debugLine="xlbl_text.Tag = tag";
_xlbl_text.setTag(_tag);
 //BA.debugLineNum = 153;BA.debugLine="xlbl_text.TextColor = g_ItemLabelProperties.TextC";
_xlbl_text.setTextColor(_g_itemlabelproperties.TextColor /*int*/ );
 //BA.debugLineNum = 154;BA.debugLine="xlbl_text.Font = g_ItemLabelProperties.xFont";
_xlbl_text.setFont(_g_itemlabelproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ );
 //BA.debugLineNum = 155;BA.debugLine="xlbl_text.Text = text";
_xlbl_text.setText(BA.ObjectToCharSequence(_text));
 //BA.debugLineNum = 156;BA.debugLine="xlbl_text.SetTextAlignment(g_ItemLabelProperties.";
_xlbl_text.SetTextAlignment(_g_itemlabelproperties.TextAlignment_Vertical /*String*/ ,_g_itemlabelproperties.TextAlignment_Horizontal /*String*/ );
 //BA.debugLineNum = 157;BA.debugLine="xpnl_item_background.AddView(xlbl_text,0,0,0,0)";
_xpnl_item_background.AddView((android.view.View)(_xlbl_text.getObject()),(int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 159;BA.debugLine="xpnl_background.AddView(xpnl_item_background,0,0,";
_xpnl_background.AddView((android.view.View)(_xpnl_item_background.getObject()),(int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 160;BA.debugLine="g_item_count = g_item_count +1";
_g_item_count = (int) (_g_item_count+1);
 //BA.debugLineNum = 161;BA.debugLine="End Sub";
return "";
}
public String  _addtitle(String _text,float _height) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_item_background = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_text = null;
 //BA.debugLineNum = 163;BA.debugLine="Public Sub AddTitle(Text As String, height As Floa";
 //BA.debugLineNum = 165;BA.debugLine="Dim xpnl_item_background As B4XView = xui.CreateP";
_xpnl_item_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_item_background = _xui.CreatePanel(ba,"item");
 //BA.debugLineNum = 166;BA.debugLine="xpnl_item_background.Tag = \"title\"";
_xpnl_item_background.setTag((Object)("title"));
 //BA.debugLineNum = 167;BA.debugLine="xpnl_item_background.Color = g_TitleLabelProperti";
_xpnl_item_background.setColor(_g_titlelabelproperties.ItemBackgroundColor /*int*/ );
 //BA.debugLineNum = 168;BA.debugLine="Dim xlbl_text As B4XView = CreateLabel(\"\")";
_xlbl_text = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_text = _createlabel("");
 //BA.debugLineNum = 169;BA.debugLine="xlbl_text.TextColor = g_TitleLabelProperties.Text";
_xlbl_text.setTextColor(_g_titlelabelproperties.TextColor /*int*/ );
 //BA.debugLineNum = 170;BA.debugLine="xlbl_text.Font = g_TitleLabelProperties.xFont";
_xlbl_text.setFont(_g_titlelabelproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ );
 //BA.debugLineNum = 171;BA.debugLine="xlbl_text.Text = Text";
_xlbl_text.setText(BA.ObjectToCharSequence(_text));
 //BA.debugLineNum = 172;BA.debugLine="xlbl_text.SetTextAlignment(g_TitleLabelProperties";
_xlbl_text.SetTextAlignment(_g_titlelabelproperties.TextAlignment_Vertical /*String*/ ,_g_titlelabelproperties.TextAlignment_Horizontal /*String*/ );
 //BA.debugLineNum = 173;BA.debugLine="xlbl_text.Color = g_TitleLabelProperties.Backgrou";
_xlbl_text.setColor(_g_titlelabelproperties.BackgroundColor /*int*/ );
 //BA.debugLineNum = 174;BA.debugLine="xpnl_item_background.Color = g_TitleLabelProperti";
_xpnl_item_background.setColor(_g_titlelabelproperties.BackgroundColor /*int*/ );
 //BA.debugLineNum = 175;BA.debugLine="xpnl_item_background.AddView(xlbl_text,0,0,0,0)";
_xpnl_item_background.AddView((android.view.View)(_xlbl_text.getObject()),(int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 176;BA.debugLine="g_TitleLabelProperties.Height = height";
_g_titlelabelproperties.Height /*float*/  = _height;
 //BA.debugLineNum = 177;BA.debugLine="xpnl_background.AddView(xpnl_item_background,0,0,";
_xpnl_background.AddView((android.view.View)(_xpnl_item_background.getObject()),(int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 178;BA.debugLine="HasTitle = True";
_hastitle = __c.True;
 //BA.debugLineNum = 179;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 69;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 70;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 71;BA.debugLine="Private mCallBack As Object";
_mcallback = new Object();
 //BA.debugLineNum = 72;BA.debugLine="Private mEventName As String";
_meventname = "";
 //BA.debugLineNum = 74;BA.debugLine="Type ASPM_ItemLabelProperties(TextColor As Int,xF";
;
 //BA.debugLineNum = 75;BA.debugLine="Type ASPM_TitleLabelProperties(TextColor As Int,x";
;
 //BA.debugLineNum = 76;BA.debugLine="Type ASPM_TriangleProperties(Color As Int,Width A";
;
 //BA.debugLineNum = 77;BA.debugLine="Private g_ItemLabelProperties As ASPM_ItemLabelPr";
_g_itemlabelproperties = new b4a.ldm.aspopupmenu._aspm_itemlabelproperties();
 //BA.debugLineNum = 78;BA.debugLine="Private g_TitleLabelProperties As ASPM_TitleLabel";
_g_titlelabelproperties = new b4a.ldm.aspopupmenu._aspm_titlelabelproperties();
 //BA.debugLineNum = 79;BA.debugLine="Private g_TriangleProperties As ASPM_TriangleProp";
_g_triangleproperties = new b4a.ldm.aspopupmenu._aspm_triangleproperties();
 //BA.debugLineNum = 81;BA.debugLine="Private xpnl_background As B4XView";
_xpnl_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 82;BA.debugLine="Private background As B4XView";
_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 83;BA.debugLine="Private xpnl_Triangle As B4XView";
_xpnl_triangle = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 85;BA.debugLine="Private item_height As Float = 40dip";
_item_height = (float) (__c.DipToCurrent((int) (40)));
 //BA.debugLineNum = 86;BA.debugLine="Private max_x,max_y As Float";
_max_x = 0f;
_max_y = 0f;
 //BA.debugLineNum = 87;BA.debugLine="Private max_endlessloop As Int = 0";
_max_endlessloop = (int) (0);
 //BA.debugLineNum = 89;BA.debugLine="Private LeftTop_Root() As Int";
_lefttop_root = new int[(int) (0)];
;
 //BA.debugLineNum = 91;BA.debugLine="Public AutoHideMs As Int";
_autohidems = 0;
 //BA.debugLineNum = 92;BA.debugLine="Public CloseDurationMs As Int = 500";
_closedurationms = (int) (500);
 //BA.debugLineNum = 93;BA.debugLine="Public OpenDurationMs As Int = 250";
_opendurationms = (int) (250);
 //BA.debugLineNum = 95;BA.debugLine="Private g_OrientationVertical As String";
_g_orientationvertical = "";
 //BA.debugLineNum = 96;BA.debugLine="Private g_OrientationHorizontal As String";
_g_orientationhorizontal = "";
 //BA.debugLineNum = 97;BA.debugLine="Private g_IsInSpecialContainer As Boolean = False";
_g_isinspecialcontainer = __c.False;
 //BA.debugLineNum = 98;BA.debugLine="Private actHasActionBar As Boolean = False";
_acthasactionbar = __c.False;
 //BA.debugLineNum = 99;BA.debugLine="Private HasTitle As Boolean = False";
_hastitle = __c.False;
 //BA.debugLineNum = 100;BA.debugLine="Private HasDividers As Boolean = False";
_hasdividers = __c.False;
 //BA.debugLineNum = 101;BA.debugLine="Private g_item_count As Int = 0";
_g_item_count = (int) (0);
 //BA.debugLineNum = 102;BA.debugLine="Private g_DividerHeight As Int";
_g_dividerheight = 0;
 //BA.debugLineNum = 103;BA.debugLine="Private g_DividerEnabled As Boolean = False";
_g_dividerenabled = __c.False;
 //BA.debugLineNum = 104;BA.debugLine="Private g_DividerColor As Int";
_g_dividercolor = 0;
 //BA.debugLineNum = 105;BA.debugLine="Private g_isOpen As Boolean = False";
_g_isopen = __c.False;
 //BA.debugLineNum = 106;BA.debugLine="Private g_CloseAfterItemClick As Boolean = True";
_g_closeafteritemclick = __c.True;
 //BA.debugLineNum = 107;BA.debugLine="Private m_MenuViewGap As Float = 0";
_m_menuviewgap = (float) (0);
 //BA.debugLineNum = 108;BA.debugLine="Private m_ShowTriangle As Boolean = False";
_m_showtriangle = __c.False;
 //BA.debugLineNum = 109;BA.debugLine="Private m_ClickColor As Int";
_m_clickcolor = 0;
 //BA.debugLineNum = 110;BA.debugLine="Private m_BackgroundPanelColor As Int";
_m_backgroundpanelcolor = 0;
 //BA.debugLineNum = 111;BA.debugLine="Private m_CornerRadius As Float";
_m_cornerradius = 0f;
 //BA.debugLineNum = 112;BA.debugLine="End Sub";
return "";
}
public String  _clear() throws Exception{
 //BA.debugLineNum = 603;BA.debugLine="Public Sub Clear";
 //BA.debugLineNum = 604;BA.debugLine="xpnl_background.RemoveAllViews";
_xpnl_background.RemoveAllViews();
 //BA.debugLineNum = 605;BA.debugLine="g_item_count = 0";
_g_item_count = (int) (0);
 //BA.debugLineNum = 606;BA.debugLine="End Sub";
return "";
}
public String  _clickitem(anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_item_background) throws Exception{
int _i = 0;
 //BA.debugLineNum = 679;BA.debugLine="Private Sub ClickItem(xpnl_item_background As B4XV";
 //BA.debugLineNum = 681;BA.debugLine="If xpnl_item_background.Tag = \"item\" Then";
if ((_xpnl_item_background.getTag()).equals((Object)("item"))) { 
 //BA.debugLineNum = 682;BA.debugLine="CreateHaloEffect(xpnl_item_background,m_ClickCol";
_createhaloeffect(_xpnl_item_background,_m_clickcolor);
 //BA.debugLineNum = 684;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step3 = 1;
final int limit3 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 685;BA.debugLine="If xpnl_background.GetView(i) = xpnl_item_backg";
if ((_xpnl_background.GetView(_i)).equals(_xpnl_item_background)) { 
 //BA.debugLineNum = 687;BA.debugLine="If HasTitle Then";
if (_hastitle) { 
 //BA.debugLineNum = 688;BA.debugLine="ItemClicked(i -1,xpnl_item_background.GetView";
_itemclicked((int) (_i-1),_xpnl_item_background.GetView((int) (0)).getTag());
 }else {
 //BA.debugLineNum = 690;BA.debugLine="ItemClicked(i,xpnl_item_background.GetView(0)";
_itemclicked(_i,_xpnl_item_background.GetView((int) (0)).getTag());
 };
 //BA.debugLineNum = 692;BA.debugLine="If g_CloseAfterItemClick = True Then CloseMenu";
if (_g_closeafteritemclick==__c.True) { 
_closemenu();};
 };
 }
};
 };
 //BA.debugLineNum = 698;BA.debugLine="End Sub";
return "";
}
public String  _closemenu() throws Exception{
 //BA.debugLineNum = 641;BA.debugLine="Public Sub CloseMenu";
 //BA.debugLineNum = 642;BA.debugLine="xpnl_background.SetVisibleAnimated(CloseDurationM";
_xpnl_background.SetVisibleAnimated(_closedurationms,__c.False);
 //BA.debugLineNum = 643;BA.debugLine="If xpnl_Triangle.IsInitialized = True Then xpnl_T";
if (_xpnl_triangle.IsInitialized()==__c.True) { 
_xpnl_triangle.setVisible(__c.False);};
 //BA.debugLineNum = 644;BA.debugLine="background.RemoveViewFromParent";
_background.RemoveViewFromParent();
 //BA.debugLineNum = 645;BA.debugLine="g_isOpen = False";
_g_isopen = __c.False;
 //BA.debugLineNum = 646;BA.debugLine="End Sub";
return "";
}
public b4a.ldm.aspopupmenu._aspm_itemlabelproperties  _createaspm_itemlabelproperties(int _textcolor,anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _xfont,String _textalignment_vertical,String _textalignment_horizontal,int _backgroundcolor,int _itembackgroundcolor,float _leftrightpadding) throws Exception{
b4a.ldm.aspopupmenu._aspm_itemlabelproperties _t1 = null;
 //BA.debugLineNum = 848;BA.debugLine="Public Sub CreateASPM_ItemLabelProperties (TextCol";
 //BA.debugLineNum = 849;BA.debugLine="Dim t1 As ASPM_ItemLabelProperties";
_t1 = new b4a.ldm.aspopupmenu._aspm_itemlabelproperties();
 //BA.debugLineNum = 850;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 851;BA.debugLine="t1.TextColor = TextColor";
_t1.TextColor /*int*/  = _textcolor;
 //BA.debugLineNum = 852;BA.debugLine="t1.xFont = xFont";
_t1.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xfont;
 //BA.debugLineNum = 853;BA.debugLine="t1.TextAlignment_Vertical = TextAlignment_Vertica";
_t1.TextAlignment_Vertical /*String*/  = _textalignment_vertical;
 //BA.debugLineNum = 854;BA.debugLine="t1.TextAlignment_Horizontal = TextAlignment_Horiz";
_t1.TextAlignment_Horizontal /*String*/  = _textalignment_horizontal;
 //BA.debugLineNum = 855;BA.debugLine="t1.BackgroundColor = BackgroundColor";
_t1.BackgroundColor /*int*/  = _backgroundcolor;
 //BA.debugLineNum = 856;BA.debugLine="t1.ItemBackgroundColor = ItemBackgroundColor";
_t1.ItemBackgroundColor /*int*/  = _itembackgroundcolor;
 //BA.debugLineNum = 857;BA.debugLine="t1.LeftRightPadding = LeftRightPadding";
_t1.LeftRightPadding /*float*/  = _leftrightpadding;
 //BA.debugLineNum = 858;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 859;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.aspopupmenu._aspm_titlelabelproperties  _createaspm_titlelabelproperties(int _textcolor,anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _xfont,String _textalignment_vertical,String _textalignment_horizontal,int _backgroundcolor,int _itembackgroundcolor,float _leftrightpadding,float _height) throws Exception{
b4a.ldm.aspopupmenu._aspm_titlelabelproperties _t1 = null;
 //BA.debugLineNum = 861;BA.debugLine="Public Sub CreateASPM_TitleLabelProperties (TextCo";
 //BA.debugLineNum = 862;BA.debugLine="Dim t1 As ASPM_TitleLabelProperties";
_t1 = new b4a.ldm.aspopupmenu._aspm_titlelabelproperties();
 //BA.debugLineNum = 863;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 864;BA.debugLine="t1.TextColor = TextColor";
_t1.TextColor /*int*/  = _textcolor;
 //BA.debugLineNum = 865;BA.debugLine="t1.xFont = xFont";
_t1.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xfont;
 //BA.debugLineNum = 866;BA.debugLine="t1.TextAlignment_Vertical = TextAlignment_Vertica";
_t1.TextAlignment_Vertical /*String*/  = _textalignment_vertical;
 //BA.debugLineNum = 867;BA.debugLine="t1.TextAlignment_Horizontal = TextAlignment_Horiz";
_t1.TextAlignment_Horizontal /*String*/  = _textalignment_horizontal;
 //BA.debugLineNum = 868;BA.debugLine="t1.BackgroundColor = BackgroundColor";
_t1.BackgroundColor /*int*/  = _backgroundcolor;
 //BA.debugLineNum = 869;BA.debugLine="t1.ItemBackgroundColor = ItemBackgroundColor";
_t1.ItemBackgroundColor /*int*/  = _itembackgroundcolor;
 //BA.debugLineNum = 870;BA.debugLine="t1.LeftRightPadding = LeftRightPadding";
_t1.LeftRightPadding /*float*/  = _leftrightpadding;
 //BA.debugLineNum = 871;BA.debugLine="t1.Height = Height";
_t1.Height /*float*/  = _height;
 //BA.debugLineNum = 872;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 873;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.aspopupmenu._aspm_triangleproperties  _createaspm_triangleproperties(int _color,float _width,float _height,float _left,float _top) throws Exception{
b4a.ldm.aspopupmenu._aspm_triangleproperties _t1 = null;
 //BA.debugLineNum = 879;BA.debugLine="Public Sub CreateASPM_TriangleProperties (Color As";
 //BA.debugLineNum = 880;BA.debugLine="Dim t1 As ASPM_TriangleProperties";
_t1 = new b4a.ldm.aspopupmenu._aspm_triangleproperties();
 //BA.debugLineNum = 881;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 882;BA.debugLine="t1.Color = Color";
_t1.Color /*int*/  = _color;
 //BA.debugLineNum = 883;BA.debugLine="t1.Width = Width";
_t1.Width /*float*/  = _width;
 //BA.debugLineNum = 884;BA.debugLine="t1.Height = Height";
_t1.Height /*float*/  = _height;
 //BA.debugLineNum = 885;BA.debugLine="t1.Left = Left";
_t1.Left /*float*/  = _left;
 //BA.debugLineNum = 886;BA.debugLine="t1.Top = Top";
_t1.Top /*float*/  = _top;
 //BA.debugLineNum = 887;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 888;BA.debugLine="End Sub";
return null;
}
public String  _createhaloeffect(anywheresoftware.b4a.objects.B4XViewWrapper _parent,int _clr) throws Exception{
anywheresoftware.b4a.objects.B4XCanvas _cvs = null;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _radius = 0;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;
 //BA.debugLineNum = 785;BA.debugLine="Private Sub CreateHaloEffect (Parent As B4XView,cl";
 //BA.debugLineNum = 786;BA.debugLine="Dim cvs As B4XCanvas";
_cvs = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 787;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 788;BA.debugLine="Dim radius As Int = 150dip";
_radius = __c.DipToCurrent((int) (150));
 //BA.debugLineNum = 789;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, radius * 2, radius *";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_radius*2),(int) (_radius*2));
 //BA.debugLineNum = 790;BA.debugLine="cvs.Initialize(p)";
_cvs.Initialize(_p);
 //BA.debugLineNum = 791;BA.debugLine="cvs.DrawCircle(cvs.TargetRect.CenterX, cvs.Target";
_cvs.DrawCircle(_cvs.getTargetRect().getCenterX(),_cvs.getTargetRect().getCenterY(),(float) (_cvs.getTargetRect().getWidth()/(double)2),_clr,__c.True,(float) (0));
 //BA.debugLineNum = 792;BA.debugLine="Dim bmp As B4XBitmap = cvs.CreateBitmap";
_bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_bmp = _cvs.CreateBitmap();
 //BA.debugLineNum = 794;BA.debugLine="CreateHaloEffectHelper(Parent,bmp, radius)";
_createhaloeffecthelper(_parent,_bmp,_radius);
 //BA.debugLineNum = 796;BA.debugLine="End Sub";
return "";
}
public void  _createhaloeffecthelper(anywheresoftware.b4a.objects.B4XViewWrapper _parent,anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp,int _radius) throws Exception{
ResumableSub_CreateHaloEffectHelper rsub = new ResumableSub_CreateHaloEffectHelper(this,_parent,_bmp,_radius);
rsub.resume(ba, null);
}
public static class ResumableSub_CreateHaloEffectHelper extends BA.ResumableSub {
public ResumableSub_CreateHaloEffectHelper(b4a.ldm.aspopupmenu parent,anywheresoftware.b4a.objects.B4XViewWrapper _parent,anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp,int _radius) {
this.parent = parent;
this._parent = _parent;
this._bmp = _bmp;
this._radius = _radius;
}
b4a.ldm.aspopupmenu parent;
anywheresoftware.b4a.objects.B4XViewWrapper _parent;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp;
int _radius;
float _x = 0f;
float _y = 0f;
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _duration = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = -1;
 //BA.debugLineNum = 799;BA.debugLine="Dim x As Float = Parent.Width/2";
_x = (float) (_parent.getWidth()/(double)2);
 //BA.debugLineNum = 800;BA.debugLine="Dim y As Float = Parent.Height/2";
_y = (float) (_parent.getHeight()/(double)2);
 //BA.debugLineNum = 801;BA.debugLine="Dim iv As ImageView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 802;BA.debugLine="iv.Initialize(\"\")";
_iv.Initialize(ba,"");
 //BA.debugLineNum = 803;BA.debugLine="Dim p As B4XView = iv";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iv.getObject()));
 //BA.debugLineNum = 804;BA.debugLine="p.SetBitmap(bmp)";
_p.SetBitmap((android.graphics.Bitmap)(_bmp.getObject()));
 //BA.debugLineNum = 805;BA.debugLine="Parent.AddView(p, x, y, 0, 0)";
_parent.AddView((android.view.View)(_p.getObject()),(int) (_x),(int) (_y),(int) (0),(int) (0));
 //BA.debugLineNum = 806;BA.debugLine="Dim duration As Int = 500";
_duration = (int) (500);
 //BA.debugLineNum = 807;BA.debugLine="p.SetLayoutAnimated(duration, x - radius, y - rad";
_p.SetLayoutAnimated(_duration,(int) (_x-_radius),(int) (_y-_radius),(int) (2*_radius),(int) (2*_radius));
 //BA.debugLineNum = 808;BA.debugLine="p.SetVisibleAnimated(duration, False)";
_p.SetVisibleAnimated(_duration,parent.__c.False);
 //BA.debugLineNum = 809;BA.debugLine="Sleep(duration)";
parent.__c.Sleep(ba,this,_duration);
this.state = 1;
return;
case 1:
//C
this.state = -1;
;
 //BA.debugLineNum = 810;BA.debugLine="p.RemoveViewFromParent";
_p.RemoveViewFromParent();
 //BA.debugLineNum = 811;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createlabel(String _eventname) throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _tmp_lbl = null;
 //BA.debugLineNum = 648;BA.debugLine="Private Sub CreateLabel(EventName As String) As B4";
 //BA.debugLineNum = 649;BA.debugLine="Dim tmp_lbl As Label";
_tmp_lbl = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 650;BA.debugLine="tmp_lbl.Initialize(EventName)";
_tmp_lbl.Initialize(ba,_eventname);
 //BA.debugLineNum = 654;BA.debugLine="Return tmp_lbl";
if (true) return (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_tmp_lbl.getObject()));
 //BA.debugLineNum = 655;BA.debugLine="End Sub";
return null;
}
public int[]  _getargb(int _color) throws Exception{
int[] _res = null;
 //BA.debugLineNum = 757;BA.debugLine="Private Sub GetARGB(Color As Int) As Int()";
 //BA.debugLineNum = 758;BA.debugLine="Dim res(4) As Int";
_res = new int[(int) (4)];
;
 //BA.debugLineNum = 759;BA.debugLine="res(0) = Bit.UnsignedShiftRight(Bit.And(Color, 0x";
_res[(int) (0)] = __c.Bit.UnsignedShiftRight(__c.Bit.And(_color,((int)0xff000000)),(int) (24));
 //BA.debugLineNum = 760;BA.debugLine="res(1) = Bit.UnsignedShiftRight(Bit.And(Color, 0x";
_res[(int) (1)] = __c.Bit.UnsignedShiftRight(__c.Bit.And(_color,((int)0xff0000)),(int) (16));
 //BA.debugLineNum = 761;BA.debugLine="res(2) = Bit.UnsignedShiftRight(Bit.And(Color, 0x";
_res[(int) (2)] = __c.Bit.UnsignedShiftRight(__c.Bit.And(_color,((int)0xff00)),(int) (8));
 //BA.debugLineNum = 762;BA.debugLine="res(3) = Bit.And(Color, 0xff)";
_res[(int) (3)] = __c.Bit.And(_color,((int)0xff));
 //BA.debugLineNum = 763;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 764;BA.debugLine="End Sub";
return null;
}
public int  _getbackgroundpanelcolor() throws Exception{
 //BA.debugLineNum = 569;BA.debugLine="Public Sub getBackgroundPanelColor As Int";
 //BA.debugLineNum = 570;BA.debugLine="Return m_BackgroundPanelColor";
if (true) return _m_backgroundpanelcolor;
 //BA.debugLineNum = 571;BA.debugLine="End Sub";
return 0;
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getbase() throws Exception{
 //BA.debugLineNum = 623;BA.debugLine="Public Sub getBase As B4XView";
 //BA.debugLineNum = 624;BA.debugLine="Return xpnl_background";
if (true) return _xpnl_background;
 //BA.debugLineNum = 625;BA.debugLine="End Sub";
return null;
}
public int  _getclickcolor() throws Exception{
 //BA.debugLineNum = 561;BA.debugLine="Public Sub getClickColor As Int";
 //BA.debugLineNum = 562;BA.debugLine="Return m_ClickColor";
if (true) return _m_clickcolor;
 //BA.debugLineNum = 563;BA.debugLine="End Sub";
return 0;
}
public boolean  _getisopen() throws Exception{
 //BA.debugLineNum = 233;BA.debugLine="Public Sub getisOpen As Boolean";
 //BA.debugLineNum = 234;BA.debugLine="Return g_isOpen";
if (true) return _g_isopen;
 //BA.debugLineNum = 235;BA.debugLine="End Sub";
return false;
}
public b4a.ldm.aspopupmenu._aspm_itemlabelproperties  _getitemlabelproperties() throws Exception{
 //BA.debugLineNum = 610;BA.debugLine="Public Sub getItemLabelProperties As ASPM_ItemLabe";
 //BA.debugLineNum = 611;BA.debugLine="Return g_ItemLabelProperties";
if (true) return _g_itemlabelproperties;
 //BA.debugLineNum = 612;BA.debugLine="End Sub";
return null;
}
public float  _getmenuheight() throws Exception{
float _total_height = 0f;
int _i = 0;
 //BA.debugLineNum = 537;BA.debugLine="Public Sub getMenuHeight As Float";
 //BA.debugLineNum = 539;BA.debugLine="If g_isOpen = False Then";
if (_g_isopen==__c.False) { 
 //BA.debugLineNum = 540;BA.debugLine="AddDivider";
_adddivider();
 //BA.debugLineNum = 541;BA.debugLine="UpdateViews(150dip)";
_updateviews((float) (__c.DipToCurrent((int) (150))));
 };
 //BA.debugLineNum = 544;BA.debugLine="Dim total_height As Float = 0";
_total_height = (float) (0);
 //BA.debugLineNum = 545;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step6 = 1;
final int limit6 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 546;BA.debugLine="total_height = total_height + xpnl_background.Ge";
_total_height = (float) (_total_height+_xpnl_background.GetView(_i).getHeight());
 }
};
 //BA.debugLineNum = 548;BA.debugLine="Return total_height";
if (true) return _total_height;
 //BA.debugLineNum = 549;BA.debugLine="End Sub";
return 0f;
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getmenuitemat_background(int _index) throws Exception{
 //BA.debugLineNum = 583;BA.debugLine="Public Sub GetMenuItemAt_Background(index As Int)";
 //BA.debugLineNum = 584;BA.debugLine="If HasTitle Then";
if (_hastitle) { 
 //BA.debugLineNum = 585;BA.debugLine="Return xpnl_background.GetView(index +1)";
if (true) return _xpnl_background.GetView((int) (_index+1));
 }else {
 //BA.debugLineNum = 587;BA.debugLine="Return xpnl_background.GetView(index)";
if (true) return _xpnl_background.GetView(_index);
 };
 //BA.debugLineNum = 589;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getmenuitemat_label(int _index) throws Exception{
 //BA.debugLineNum = 591;BA.debugLine="Public Sub GetMenuItemAt_Label(index As Int) As B4";
 //BA.debugLineNum = 592;BA.debugLine="If HasTitle Then";
if (_hastitle) { 
 //BA.debugLineNum = 593;BA.debugLine="Return xpnl_background.GetView(index +1).GetView";
if (true) return _xpnl_background.GetView((int) (_index+1)).GetView((int) (0));
 }else {
 //BA.debugLineNum = 595;BA.debugLine="Return xpnl_background.GetView(index).GetView(0)";
if (true) return _xpnl_background.GetView(_index).GetView((int) (0));
 };
 //BA.debugLineNum = 597;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getmenupanel() throws Exception{
 //BA.debugLineNum = 228;BA.debugLine="Public Sub getMenuPanel As B4XView";
 //BA.debugLineNum = 229;BA.debugLine="Return xpnl_background";
if (true) return _xpnl_background;
 //BA.debugLineNum = 230;BA.debugLine="End Sub";
return null;
}
public String  _getorientationhorizontal_left() throws Exception{
 //BA.debugLineNum = 741;BA.debugLine="Public Sub getOrientationHorizontal_LEFT As String";
 //BA.debugLineNum = 742;BA.debugLine="Return \"LEFT\"";
if (true) return "LEFT";
 //BA.debugLineNum = 743;BA.debugLine="End Sub";
return "";
}
public String  _getorientationhorizontal_middle() throws Exception{
 //BA.debugLineNum = 745;BA.debugLine="Public Sub getOrientationHorizontal_MIDDLE As Stri";
 //BA.debugLineNum = 746;BA.debugLine="Return \"MIDDLE\"";
if (true) return "MIDDLE";
 //BA.debugLineNum = 747;BA.debugLine="End Sub";
return "";
}
public String  _getorientationhorizontal_right() throws Exception{
 //BA.debugLineNum = 749;BA.debugLine="Public Sub getOrientationHorizontal_RIGHT As Strin";
 //BA.debugLineNum = 750;BA.debugLine="Return \"RIGHT\"";
if (true) return "RIGHT";
 //BA.debugLineNum = 751;BA.debugLine="End Sub";
return "";
}
public String  _getorientationvertical_bottom() throws Exception{
 //BA.debugLineNum = 737;BA.debugLine="Public Sub getOrientationVertical_BOTTOM As String";
 //BA.debugLineNum = 738;BA.debugLine="Return \"BOTTOM\"";
if (true) return "BOTTOM";
 //BA.debugLineNum = 739;BA.debugLine="End Sub";
return "";
}
public String  _getorientationvertical_top() throws Exception{
 //BA.debugLineNum = 733;BA.debugLine="Public Sub getOrientationVertical_TOP As String";
 //BA.debugLineNum = 734;BA.debugLine="Return \"TOP\"";
if (true) return "TOP";
 //BA.debugLineNum = 735;BA.debugLine="End Sub";
return "";
}
public int  _getsize() throws Exception{
 //BA.debugLineNum = 599;BA.debugLine="Public Sub getSize As Int";
 //BA.debugLineNum = 600;BA.debugLine="Return xpnl_background.NumberOfViews";
if (true) return _xpnl_background.getNumberOfViews();
 //BA.debugLineNum = 601;BA.debugLine="End Sub";
return 0;
}
public b4a.ldm.aspopupmenu._aspm_titlelabelproperties  _gettitlelabelproperties() throws Exception{
 //BA.debugLineNum = 615;BA.debugLine="Public Sub getTitleLabelProperties As ASPM_TitleLa";
 //BA.debugLineNum = 616;BA.debugLine="Return g_TitleLabelProperties";
if (true) return _g_titlelabelproperties;
 //BA.debugLineNum = 617;BA.debugLine="End Sub";
return null;
}
public String  _gettopleft(float _top,float _left,float _width,anywheresoftware.b4a.objects.B4XViewWrapper _view) throws Exception{
 //BA.debugLineNum = 311;BA.debugLine="Private Sub GetTopLeft(top As Float,left As Float,";
 //BA.debugLineNum = 313;BA.debugLine="If top < 0 Then";
if (_top<0) { 
 //BA.debugLineNum = 314;BA.debugLine="top = view.Top + view.Height";
_top = (float) (_view.getTop()+_view.getHeight());
 }else if((_top+_xpnl_background.getHeight())>_max_y) { 
 //BA.debugLineNum = 316;BA.debugLine="top = view.Top - xpnl_background.Height";
_top = (float) (_view.getTop()-_xpnl_background.getHeight());
 }else if(_left<0) { 
 //BA.debugLineNum = 318;BA.debugLine="left = 0";
_left = (float) (0);
 }else if((_left+_width)>_max_x) { 
 //BA.debugLineNum = 320;BA.debugLine="left = max_x - width";
_left = (float) (_max_x-_width);
 }else {
 //BA.debugLineNum = 322;BA.debugLine="CallSubDelayed3(Me,\"lol\",left,top)";
__c.CallSubDelayed3(ba,this,"lol",(Object)(_left),(Object)(_top));
 //BA.debugLineNum = 323;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 325;BA.debugLine="If max_endlessloop = 10 Then";
if (_max_endlessloop==10) { 
 //BA.debugLineNum = 326;BA.debugLine="CallSubDelayed3(Me,\"lol\",left,top)";
__c.CallSubDelayed3(ba,this,"lol",(Object)(_left),(Object)(_top));
 //BA.debugLineNum = 327;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 329;BA.debugLine="max_endlessloop = max_endlessloop +1";
_max_endlessloop = (int) (_max_endlessloop+1);
 //BA.debugLineNum = 330;BA.debugLine="GetTopLeft(top,left,width,view)";
_gettopleft(_top,_left,_width,_view);
 //BA.debugLineNum = 331;BA.debugLine="End Sub";
return "";
}
public b4a.ldm.aspopupmenu._aspm_triangleproperties  _gettriangleproperties() throws Exception{
 //BA.debugLineNum = 620;BA.debugLine="Public Sub getTriangleProperties As ASPM_TriangleP";
 //BA.debugLineNum = 621;BA.debugLine="Return g_TriangleProperties";
if (true) return _g_triangleproperties;
 //BA.debugLineNum = 622;BA.debugLine="End Sub";
return null;
}
public Object  _iif2(boolean _c,Object _trueres,Object _falseres) throws Exception{
 //BA.debugLineNum = 875;BA.debugLine="Private Sub IIF2(c As Boolean, TrueRes As Object,";
 //BA.debugLineNum = 876;BA.debugLine="If c Then Return TrueRes Else Return FalseRes";
if (_c) { 
if (true) return _trueres;}
else {
if (true) return _falseres;};
 //BA.debugLineNum = 877;BA.debugLine="End Sub";
return null;
}
public String  _initialize(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.B4XViewWrapper _parent,Object _callback,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 115;BA.debugLine="Public Sub Initialize(Parent As B4XView,CallBack A";
 //BA.debugLineNum = 116;BA.debugLine="mCallBack = CallBack";
_mcallback = _callback;
 //BA.debugLineNum = 117;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 119;BA.debugLine="g_OrientationVertical = getOrientationVertical_TO";
_g_orientationvertical = _getorientationvertical_top();
 //BA.debugLineNum = 120;BA.debugLine="g_OrientationHorizontal = getOrientationHorizonta";
_g_orientationhorizontal = _getorientationhorizontal_middle();
 //BA.debugLineNum = 122;BA.debugLine="max_x = Parent.Width";
_max_x = (float) (_parent.getWidth());
 //BA.debugLineNum = 123;BA.debugLine="max_y = Parent.Height";
_max_y = (float) (_parent.getHeight());
 //BA.debugLineNum = 124;BA.debugLine="LeftTop_Root = ViewScreenPosition(Parent)";
_lefttop_root = _viewscreenposition(_parent);
 //BA.debugLineNum = 126;BA.debugLine="m_ClickColor = xui.Color_ARGB(152,255,255,255)";
_m_clickcolor = _xui.Color_ARGB((int) (152),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 127;BA.debugLine="m_BackgroundPanelColor = xui.Color_ARGB(152,0,0,0";
_m_backgroundpanelcolor = _xui.Color_ARGB((int) (152),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 128;BA.debugLine="xpnl_background = xui.CreatePanel(\"\")";
_xpnl_background = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 129;BA.debugLine="Parent.AddView(xpnl_background,0,0,0,0)";
_parent.AddView((android.view.View)(_xpnl_background.getObject()),(int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 130;BA.debugLine="xpnl_background.Visible = False";
_xpnl_background.setVisible(__c.False);
 //BA.debugLineNum = 133;BA.debugLine="g_ItemLabelProperties = CreateASPM_ItemLabelPrope";
_g_itemlabelproperties = _createaspm_itemlabelproperties(_xui.Color_White,_xui.CreateDefaultFont((float) (16)),"CENTER","CENTER",_xui.Color_ARGB((int) (152),(int) (255),(int) (255),(int) (255)),_xui.Color_ARGB((int) (255),(int) (32),(int) (33),(int) (37)),(float)(BA.ObjectToNumber(((_xui.getIsB4J()) ? ((Object)(__c.DipToCurrent((int) (1)))) : ((Object)(__c.DipToCurrent((int) (5))))))));
 //BA.debugLineNum = 134;BA.debugLine="g_TitleLabelProperties = CreateASPM_TitleLabelPro";
_g_titlelabelproperties = _createaspm_titlelabelproperties(_xui.Color_White,_xui.CreateDefaultBoldFont((float) (18)),"CENTER","CENTER",_xui.Color_ARGB((int) (152),(int) (255),(int) (255),(int) (255)),_xui.Color_ARGB((int) (255),(int) (32),(int) (33),(int) (37)),(float) (__c.DipToCurrent((int) (5))),(float) (__c.DipToCurrent((int) (60))));
 //BA.debugLineNum = 135;BA.debugLine="g_TriangleProperties = CreateASPM_TrianglePropert";
_g_triangleproperties = _createaspm_triangleproperties(_xui.Color_White,(float) (__c.DipToCurrent((int) (20))),(float) (__c.DipToCurrent((int) (10))),(float) (-1),(float) (-1));
 //BA.debugLineNum = 137;BA.debugLine="xpnl_background.Color = g_ItemLabelProperties.Ite";
_xpnl_background.setColor(_g_itemlabelproperties.ItemBackgroundColor /*int*/ );
 //BA.debugLineNum = 139;BA.debugLine="End Sub";
return "";
}
public String  _item_click() throws Exception{
 //BA.debugLineNum = 674;BA.debugLine="Private Sub item_Click";
 //BA.debugLineNum = 675;BA.debugLine="ClickItem(Sender)";
_clickitem((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(__c.Sender(ba))));
 //BA.debugLineNum = 676;BA.debugLine="End Sub";
return "";
}
public String  _itemclicked(int _index,Object _tag) throws Exception{
 //BA.debugLineNum = 842;BA.debugLine="Private Sub ItemClicked(index As Int,tag As Object";
 //BA.debugLineNum = 843;BA.debugLine="If xui.SubExists(mCallBack,mEventName & \"_ItemCli";
if (_xui.SubExists(ba,_mcallback,_meventname+"_ItemClicked",(int) (2))) { 
 //BA.debugLineNum = 844;BA.debugLine="CallSub3(mCallBack,mEventName & \"_ItemClicked\",i";
__c.CallSubNew3(ba,_mcallback,_meventname+"_ItemClicked",(Object)(_index),_tag);
 };
 //BA.debugLineNum = 846;BA.debugLine="End Sub";
return "";
}
public void  _openmenu(anywheresoftware.b4a.objects.B4XViewWrapper _view,float _width) throws Exception{
ResumableSub_OpenMenu rsub = new ResumableSub_OpenMenu(this,_view,_width);
rsub.resume(ba, null);
}
public static class ResumableSub_OpenMenu extends BA.ResumableSub {
public ResumableSub_OpenMenu(b4a.ldm.aspopupmenu parent,anywheresoftware.b4a.objects.B4XViewWrapper _view,float _width) {
this.parent = parent;
this._view = _view;
this._width = _width;
}
b4a.ldm.aspopupmenu parent;
anywheresoftware.b4a.objects.B4XViewWrapper _view;
float _width;
float _total_height = 0f;
int _i = 0;
int[] _ff = null;
float _top = 0f;
float _left = 0f;
anywheresoftware.b4j.object.JavaObject _j = null;
anywheresoftware.b4a.objects.B4XCanvas _xcv = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XPath _p = null;
int step6;
int limit6;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 335;BA.debugLine="If g_isOpen = False Then";
if (true) break;

case 1:
//if
this.state = 51;
if (parent._g_isopen==parent.__c.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 336;BA.debugLine="g_isOpen = True";
parent._g_isopen = parent.__c.True;
 //BA.debugLineNum = 337;BA.debugLine="AddDivider";
parent._adddivider();
 //BA.debugLineNum = 338;BA.debugLine="UpdateViews(width)";
parent._updateviews(_width);
 //BA.debugLineNum = 340;BA.debugLine="Dim total_height As Float = 0";
_total_height = (float) (0);
 //BA.debugLineNum = 341;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
if (true) break;

case 4:
//for
this.state = 7;
step6 = 1;
limit6 = (int) (parent._xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
this.state = 52;
if (true) break;

case 52:
//C
this.state = 7;
if ((step6 > 0 && _i <= limit6) || (step6 < 0 && _i >= limit6)) this.state = 6;
if (true) break;

case 53:
//C
this.state = 52;
_i = ((int)(0 + _i + step6)) ;
if (true) break;

case 6:
//C
this.state = 53;
 //BA.debugLineNum = 342;BA.debugLine="total_height = total_height + xpnl_background.G";
_total_height = (float) (_total_height+parent._xpnl_background.GetView(_i).getHeight());
 if (true) break;
if (true) break;

case 7:
//C
this.state = 8;
;
 //BA.debugLineNum = 347;BA.debugLine="xpnl_background.SetLayoutAnimated(0,0,view.Top -";
parent._xpnl_background.SetLayoutAnimated((int) (0),(int) (0),(int) (_view.getTop()-parent.__c.DipToCurrent((int) (50))),(int) (_width),(int) (_total_height));
 //BA.debugLineNum = 349;BA.debugLine="Dim ff() As Int = ViewScreenPosition(view)";
_ff = parent._viewscreenposition(_view);
 //BA.debugLineNum = 351;BA.debugLine="If g_IsInSpecialContainer = True Then";
if (true) break;

case 8:
//if
this.state = 13;
if (parent._g_isinspecialcontainer==parent.__c.True) { 
this.state = 10;
}else {
this.state = 12;
}if (true) break;

case 10:
//C
this.state = 13;
 //BA.debugLineNum = 352;BA.debugLine="Dim top As Float = ff(1) - LeftTop_Root(1)'+ vi";
_top = (float) (_ff[(int) (1)]-parent._lefttop_root[(int) (1)]);
 //BA.debugLineNum = 353;BA.debugLine="Dim left As Float = ff(0) - LeftTop_Root(0)'+ v";
_left = (float) (_ff[(int) (0)]-parent._lefttop_root[(int) (0)]);
 if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 355;BA.debugLine="Dim top As Float = view.top";
_top = (float) (_view.getTop());
 //BA.debugLineNum = 356;BA.debugLine="Dim left As Float = view.Left";
_left = (float) (_view.getLeft());
 if (true) break;
;
 //BA.debugLineNum = 358;BA.debugLine="If actHasActionBar = True And g_IsInSpecialConta";

case 13:
//if
this.state = 16;
if (parent._acthasactionbar==parent.__c.True && parent._g_isinspecialcontainer==parent.__c.True) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 360;BA.debugLine="Dim j As JavaObject : j.InitializeContext";
_j = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 360;BA.debugLine="Dim j As JavaObject : j.InitializeContext";
_j.InitializeContext(ba);
 //BA.debugLineNum = 361;BA.debugLine="top = top - j.RunMethodJO(\"getActionBar\",Null).";
_top = (float) (_top-(double)(BA.ObjectToNumber(_j.RunMethodJO("getActionBar",(Object[])(parent.__c.Null)).RunMethod("getHeight",(Object[])(parent.__c.Null)))));
 if (true) break;
;
 //BA.debugLineNum = 368;BA.debugLine="If g_OrientationVertical = getOrientationVertica";

case 16:
//if
this.state = 21;
if ((parent._g_orientationvertical).equals(parent._getorientationvertical_top())) { 
this.state = 18;
}else {
this.state = 20;
}if (true) break;

case 18:
//C
this.state = 21;
 //BA.debugLineNum = 369;BA.debugLine="top = top - m_MenuViewGap";
_top = (float) (_top-parent._m_menuviewgap);
 if (true) break;

case 20:
//C
this.state = 21;
 //BA.debugLineNum = 371;BA.debugLine="top = top + view.Height + m_MenuViewGap";
_top = (float) (_top+_view.getHeight()+parent._m_menuviewgap);
 if (true) break;
;
 //BA.debugLineNum = 376;BA.debugLine="If g_OrientationVertical = getOrientationVertica";

case 21:
//if
this.state = 26;
if ((parent._g_orientationvertical).equals(parent._getorientationvertical_top())) { 
this.state = 23;
}else {
this.state = 25;
}if (true) break;

case 23:
//C
this.state = 26;
 //BA.debugLineNum = 377;BA.debugLine="top = top '- xpnl_background.Height";
_top = _top;
 if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 379;BA.debugLine="top = top + view.Height";
_top = (float) (_top+_view.getHeight());
 if (true) break;
;
 //BA.debugLineNum = 382;BA.debugLine="If g_OrientationHorizontal = getOrientationHoriz";

case 26:
//if
this.state = 33;
if ((parent._g_orientationhorizontal).equals(parent._getorientationhorizontal_left())) { 
this.state = 28;
}else if((parent._g_orientationhorizontal).equals(parent._getorientationhorizontal_middle())) { 
this.state = 30;
}else {
this.state = 32;
}if (true) break;

case 28:
//C
this.state = 33;
 if (true) break;

case 30:
//C
this.state = 33;
 //BA.debugLineNum = 385;BA.debugLine="left = left + view.Width/2 - width/2";
_left = (float) (_left+_view.getWidth()/(double)2-_width/(double)2);
 if (true) break;

case 32:
//C
this.state = 33;
 //BA.debugLineNum = 387;BA.debugLine="left = left + view.Width - width";
_left = (float) (_left+_view.getWidth()-_width);
 if (true) break;

case 33:
//C
this.state = 34;
;
 //BA.debugLineNum = 390;BA.debugLine="max_endlessloop = 0";
parent._max_endlessloop = (int) (0);
 //BA.debugLineNum = 391;BA.debugLine="GetTopLeft(top,left,width,view)";
parent._gettopleft(_top,_left,_width,_view);
 //BA.debugLineNum = 392;BA.debugLine="Wait For lol (left As Float,top As Float)";
parent.__c.WaitFor("lol", ba, this, null);
this.state = 54;
return;
case 54:
//C
this.state = 34;
_left = (Float) result[0];
_top = (Float) result[1];
;
 //BA.debugLineNum = 394;BA.debugLine="xpnl_background.Left = left";
parent._xpnl_background.setLeft((int) (_left));
 //BA.debugLineNum = 395;BA.debugLine="xpnl_background.Top = top";
parent._xpnl_background.setTop((int) (_top));
 //BA.debugLineNum = 397;BA.debugLine="background = xui.CreatePanel(\"xpnl_touch\")";
parent._background = parent._xui.CreatePanel(ba,"xpnl_touch");
 //BA.debugLineNum = 398;BA.debugLine="background.SetColorAnimated(OpenDurationMs,xui.C";
parent._background.SetColorAnimated(parent._opendurationms,parent._xui.Color_Transparent,parent._m_backgroundpanelcolor);
 //BA.debugLineNum = 400;BA.debugLine="xpnl_background.Parent.AddView(background,0,0,xp";
parent._xpnl_background.getParent().AddView((android.view.View)(parent._background.getObject()),(int) (0),(int) (0),parent._xpnl_background.getParent().getWidth(),parent._xpnl_background.getParent().getHeight());
 //BA.debugLineNum = 401;BA.debugLine="xpnl_background.BringToFront";
parent._xpnl_background.BringToFront();
 //BA.debugLineNum = 402;BA.debugLine="xpnl_background.SetVisibleAnimated(OpenDurationM";
parent._xpnl_background.SetVisibleAnimated(parent._opendurationms,parent.__c.True);
 //BA.debugLineNum = 404;BA.debugLine="If m_ShowTriangle = True Then";
if (true) break;

case 34:
//if
this.state = 47;
if (parent._m_showtriangle==parent.__c.True) { 
this.state = 36;
}if (true) break;

case 36:
//C
this.state = 37;
 //BA.debugLineNum = 405;BA.debugLine="xpnl_Triangle = xui.CreatePanel(\"\")";
parent._xpnl_triangle = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 406;BA.debugLine="xpnl_Triangle.Color = xui.Color_Transparent";
parent._xpnl_triangle.setColor(parent._xui.Color_Transparent);
 //BA.debugLineNum = 407;BA.debugLine="background.AddView(xpnl_Triangle,xpnl_backgroun";
parent._background.AddView((android.view.View)(parent._xpnl_triangle.getObject()),(int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Width /*float*/ ),(int) (parent._xpnl_background.getTop()-parent._g_triangleproperties.Height /*float*/ ),(int) (parent._g_triangleproperties.Width /*float*/ ),(int) (parent._g_triangleproperties.Height /*float*/ ));
 //BA.debugLineNum = 409;BA.debugLine="Dim xCV As B4XCanvas";
_xcv = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 410;BA.debugLine="xCV.Initialize(xpnl_Triangle)";
_xcv.Initialize(parent._xpnl_triangle);
 //BA.debugLineNum = 412;BA.debugLine="xCV.ClearRect(xCV.TargetRect)";
_xcv.ClearRect(_xcv.getTargetRect());
 //BA.debugLineNum = 413;BA.debugLine="Dim p As B4XPath";
_p = new anywheresoftware.b4a.objects.B4XCanvas.B4XPath();
 //BA.debugLineNum = 414;BA.debugLine="Select g_OrientationVertical";
if (true) break;

case 37:
//select
this.state = 46;
switch (BA.switchObjectToInt(parent._g_orientationvertical,parent._getorientationvertical_top(),parent._getorientationvertical_bottom(),parent._getorientationhorizontal_right(),parent._getorientationhorizontal_left())) {
case 0: {
this.state = 39;
if (true) break;
}
case 1: {
this.state = 41;
if (true) break;
}
case 2: {
this.state = 43;
if (true) break;
}
case 3: {
this.state = 45;
if (true) break;
}
}
if (true) break;

case 39:
//C
this.state = 46;
 //BA.debugLineNum = 416;BA.debugLine="p.Initialize(0, 0).LineTo(xpnl_Triangle.Width";
_p.Initialize((float) (0),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()/(double)2),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (0));
 //BA.debugLineNum = 417;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Left /*float*/ ));
 if (true) break;

case 41:
//C
this.state = 46;
 //BA.debugLineNum = 419;BA.debugLine="p.Initialize(xpnl_Triangle.Width / 2, 0).Line";
_p.Initialize((float) (parent._xpnl_triangle.getWidth()/(double)2),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (parent._xpnl_triangle.getWidth()/(double)2),(float) (0));
 //BA.debugLineNum = 420;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Left /*float*/ ));
 if (true) break;

case 43:
//C
this.state = 46;
 //BA.debugLineNum = 422;BA.debugLine="p.Initialize(xpnl_Triangle.Width, 0).LineTo(x";
_p.Initialize((float) (parent._xpnl_triangle.getWidth()),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (parent._xpnl_triangle.getHeight()/(double)2)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (0));
 //BA.debugLineNum = 423;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Top /*float*/ ));
 if (true) break;

case 45:
//C
this.state = 46;
 //BA.debugLineNum = 425;BA.debugLine="p.Initialize(0, 0).LineTo(xpnl_Triangle.Width";
_p.Initialize((float) (0),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (parent._xpnl_triangle.getHeight()/(double)2)).LineTo((float) (0),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (0));
 //BA.debugLineNum = 426;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Top /*float*/ ));
 if (true) break;

case 46:
//C
this.state = 47;
;
 //BA.debugLineNum = 429;BA.debugLine="xCV.DrawPath(p, g_TriangleProperties.Color, Tru";
_xcv.DrawPath(_p,parent._g_triangleproperties.Color /*int*/ ,parent.__c.True,(float) (0));
 //BA.debugLineNum = 430;BA.debugLine="xCV.Invalidate";
_xcv.Invalidate();
 if (true) break;
;
 //BA.debugLineNum = 437;BA.debugLine="If AutoHideMs > 0 Then";

case 47:
//if
this.state = 50;
if (parent._autohidems>0) { 
this.state = 49;
}if (true) break;

case 49:
//C
this.state = 50;
 //BA.debugLineNum = 438;BA.debugLine="Sleep(AutoHideMs)";
parent.__c.Sleep(ba,this,parent._autohidems);
this.state = 55;
return;
case 55:
//C
this.state = 50;
;
 //BA.debugLineNum = 439;BA.debugLine="CloseMenu";
parent._closemenu();
 if (true) break;

case 50:
//C
this.state = 51;
;
 if (true) break;

case 51:
//C
this.state = -1;
;
 //BA.debugLineNum = 442;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _lol(float _left,float _top) throws Exception{
}
public void  _openmenu2(anywheresoftware.b4a.objects.B4XViewWrapper _parent,float _width) throws Exception{
ResumableSub_OpenMenu2 rsub = new ResumableSub_OpenMenu2(this,_parent,_width);
rsub.resume(ba, null);
}
public static class ResumableSub_OpenMenu2 extends BA.ResumableSub {
public ResumableSub_OpenMenu2(b4a.ldm.aspopupmenu parent,anywheresoftware.b4a.objects.B4XViewWrapper _parent,float _width) {
this.parent = parent;
this._parent = _parent;
this._width = _width;
}
b4a.ldm.aspopupmenu parent;
anywheresoftware.b4a.objects.B4XViewWrapper _parent;
float _width;
float _total_height = 0f;
int _i = 0;
int step6;
int limit6;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 446;BA.debugLine="If g_isOpen = False Then";
if (true) break;

case 1:
//if
this.state = 12;
if (parent._g_isopen==parent.__c.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 447;BA.debugLine="g_isOpen = True";
parent._g_isopen = parent.__c.True;
 //BA.debugLineNum = 448;BA.debugLine="AddDivider";
parent._adddivider();
 //BA.debugLineNum = 449;BA.debugLine="UpdateViews(width)";
parent._updateviews(_width);
 //BA.debugLineNum = 451;BA.debugLine="Dim total_height As Float = 0";
_total_height = (float) (0);
 //BA.debugLineNum = 452;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
if (true) break;

case 4:
//for
this.state = 7;
step6 = 1;
limit6 = (int) (parent._xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
this.state = 13;
if (true) break;

case 13:
//C
this.state = 7;
if ((step6 > 0 && _i <= limit6) || (step6 < 0 && _i >= limit6)) this.state = 6;
if (true) break;

case 14:
//C
this.state = 13;
_i = ((int)(0 + _i + step6)) ;
if (true) break;

case 6:
//C
this.state = 14;
 //BA.debugLineNum = 453;BA.debugLine="total_height = total_height + xpnl_background.G";
_total_height = (float) (_total_height+parent._xpnl_background.GetView(_i).getHeight());
 if (true) break;
if (true) break;

case 7:
//C
this.state = 8;
;
 //BA.debugLineNum = 455;BA.debugLine="xpnl_background.SetLayoutAnimated(0,parent.Left";
parent._xpnl_background.SetLayoutAnimated((int) (0),(int) (_parent.getLeft()+_parent.getWidth()/(double)2-_width/(double)2),(int) (_parent.getTop()+_parent.getHeight()/(double)2-_total_height),(int) (_width),(int) (_total_height));
 //BA.debugLineNum = 457;BA.debugLine="background = xui.CreatePanel(\"xpnl_touch\")";
parent._background = parent._xui.CreatePanel(ba,"xpnl_touch");
 //BA.debugLineNum = 458;BA.debugLine="background.SetColorAnimated(OpenDurationMs,xui.C";
parent._background.SetColorAnimated(parent._opendurationms,parent._xui.Color_Transparent,parent._m_backgroundpanelcolor);
 //BA.debugLineNum = 460;BA.debugLine="xpnl_background.Parent.AddView(background,0,0,xp";
parent._xpnl_background.getParent().AddView((android.view.View)(parent._background.getObject()),(int) (0),(int) (0),parent._xpnl_background.getParent().getWidth(),parent._xpnl_background.getParent().getHeight());
 //BA.debugLineNum = 461;BA.debugLine="xpnl_background.BringToFront";
parent._xpnl_background.BringToFront();
 //BA.debugLineNum = 462;BA.debugLine="xpnl_background.SetVisibleAnimated(OpenDurationM";
parent._xpnl_background.SetVisibleAnimated(parent._opendurationms,parent.__c.True);
 //BA.debugLineNum = 468;BA.debugLine="If AutoHideMs > 0 Then";
if (true) break;

case 8:
//if
this.state = 11;
if (parent._autohidems>0) { 
this.state = 10;
}if (true) break;

case 10:
//C
this.state = 11;
 //BA.debugLineNum = 469;BA.debugLine="Sleep(AutoHideMs)";
parent.__c.Sleep(ba,this,parent._autohidems);
this.state = 15;
return;
case 15:
//C
this.state = 11;
;
 //BA.debugLineNum = 470;BA.debugLine="CloseMenu";
parent._closemenu();
 if (true) break;

case 11:
//C
this.state = 12;
;
 if (true) break;

case 12:
//C
this.state = -1;
;
 //BA.debugLineNum = 473;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _openmenuadvanced(float _left,float _top,float _width) throws Exception{
ResumableSub_OpenMenuAdvanced rsub = new ResumableSub_OpenMenuAdvanced(this,_left,_top,_width);
rsub.resume(ba, null);
}
public static class ResumableSub_OpenMenuAdvanced extends BA.ResumableSub {
public ResumableSub_OpenMenuAdvanced(b4a.ldm.aspopupmenu parent,float _left,float _top,float _width) {
this.parent = parent;
this._left = _left;
this._top = _top;
this._width = _width;
}
b4a.ldm.aspopupmenu parent;
float _left;
float _top;
float _width;
float _total_height = 0f;
int _i = 0;
anywheresoftware.b4a.objects.B4XCanvas _xcv = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XPath _p = null;
int step6;
int limit6;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 477;BA.debugLine="If g_isOpen = False Then";
if (true) break;

case 1:
//if
this.state = 25;
if (parent._g_isopen==parent.__c.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 478;BA.debugLine="g_isOpen = True";
parent._g_isopen = parent.__c.True;
 //BA.debugLineNum = 479;BA.debugLine="AddDivider";
parent._adddivider();
 //BA.debugLineNum = 480;BA.debugLine="UpdateViews(Width)";
parent._updateviews(_width);
 //BA.debugLineNum = 482;BA.debugLine="Dim total_height As Float = 0";
_total_height = (float) (0);
 //BA.debugLineNum = 483;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
if (true) break;

case 4:
//for
this.state = 7;
step6 = 1;
limit6 = (int) (parent._xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
this.state = 26;
if (true) break;

case 26:
//C
this.state = 7;
if ((step6 > 0 && _i <= limit6) || (step6 < 0 && _i >= limit6)) this.state = 6;
if (true) break;

case 27:
//C
this.state = 26;
_i = ((int)(0 + _i + step6)) ;
if (true) break;

case 6:
//C
this.state = 27;
 //BA.debugLineNum = 484;BA.debugLine="total_height = total_height + xpnl_background.G";
_total_height = (float) (_total_height+parent._xpnl_background.GetView(_i).getHeight());
 if (true) break;
if (true) break;

case 7:
//C
this.state = 8;
;
 //BA.debugLineNum = 486;BA.debugLine="xpnl_background.SetLayoutAnimated(0,Left,Top,Wid";
parent._xpnl_background.SetLayoutAnimated((int) (0),(int) (_left),(int) (_top),(int) (_width),(int) (_total_height));
 //BA.debugLineNum = 488;BA.debugLine="background = xui.CreatePanel(\"xpnl_touch\")";
parent._background = parent._xui.CreatePanel(ba,"xpnl_touch");
 //BA.debugLineNum = 489;BA.debugLine="background.SetColorAnimated(OpenDurationMs,xui.C";
parent._background.SetColorAnimated(parent._opendurationms,parent._xui.Color_Transparent,parent._m_backgroundpanelcolor);
 //BA.debugLineNum = 491;BA.debugLine="xpnl_background.Parent.AddView(background,0,0,xp";
parent._xpnl_background.getParent().AddView((android.view.View)(parent._background.getObject()),(int) (0),(int) (0),parent._xpnl_background.getParent().getWidth(),parent._xpnl_background.getParent().getHeight());
 //BA.debugLineNum = 492;BA.debugLine="xpnl_background.BringToFront";
parent._xpnl_background.BringToFront();
 //BA.debugLineNum = 493;BA.debugLine="xpnl_background.SetVisibleAnimated(OpenDurationM";
parent._xpnl_background.SetVisibleAnimated(parent._opendurationms,parent.__c.True);
 //BA.debugLineNum = 495;BA.debugLine="If m_ShowTriangle = True Then";
if (true) break;

case 8:
//if
this.state = 21;
if (parent._m_showtriangle==parent.__c.True) { 
this.state = 10;
}if (true) break;

case 10:
//C
this.state = 11;
 //BA.debugLineNum = 496;BA.debugLine="xpnl_Triangle = xui.CreatePanel(\"\")";
parent._xpnl_triangle = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 497;BA.debugLine="xpnl_Triangle.Color = xui.Color_Transparent";
parent._xpnl_triangle.setColor(parent._xui.Color_Transparent);
 //BA.debugLineNum = 498;BA.debugLine="background.AddView(xpnl_Triangle,xpnl_backgroun";
parent._background.AddView((android.view.View)(parent._xpnl_triangle.getObject()),(int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Width /*float*/ ),(int) ((double)(BA.ObjectToNumber(((parent._g_triangleproperties.Top /*float*/ ==-1) ? ((Object)(parent._xpnl_background.getTop())) : ((Object)(parent._g_triangleproperties.Top /*float*/ )))))-parent._g_triangleproperties.Height /*float*/ ),(int) (parent._g_triangleproperties.Width /*float*/ ),(int) (parent._g_triangleproperties.Height /*float*/ ));
 //BA.debugLineNum = 500;BA.debugLine="Dim xCV As B4XCanvas";
_xcv = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 501;BA.debugLine="xCV.Initialize(xpnl_Triangle)";
_xcv.Initialize(parent._xpnl_triangle);
 //BA.debugLineNum = 503;BA.debugLine="xCV.ClearRect(xCV.TargetRect)";
_xcv.ClearRect(_xcv.getTargetRect());
 //BA.debugLineNum = 504;BA.debugLine="Dim p As B4XPath";
_p = new anywheresoftware.b4a.objects.B4XCanvas.B4XPath();
 //BA.debugLineNum = 505;BA.debugLine="Select g_OrientationVertical";
if (true) break;

case 11:
//select
this.state = 20;
switch (BA.switchObjectToInt(parent._g_orientationvertical,parent._getorientationvertical_top(),parent._getorientationvertical_bottom(),parent._getorientationhorizontal_right(),parent._getorientationhorizontal_left())) {
case 0: {
this.state = 13;
if (true) break;
}
case 1: {
this.state = 15;
if (true) break;
}
case 2: {
this.state = 17;
if (true) break;
}
case 3: {
this.state = 19;
if (true) break;
}
}
if (true) break;

case 13:
//C
this.state = 20;
 //BA.debugLineNum = 507;BA.debugLine="p.Initialize(0, 0).LineTo(xpnl_Triangle.Width";
_p.Initialize((float) (0),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()/(double)2),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (0));
 //BA.debugLineNum = 508;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Left /*float*/ ));
 if (true) break;

case 15:
//C
this.state = 20;
 //BA.debugLineNum = 510;BA.debugLine="p.Initialize(xpnl_Triangle.Width / 2, 0).Line";
_p.Initialize((float) (parent._xpnl_triangle.getWidth()/(double)2),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (parent._xpnl_triangle.getWidth()/(double)2),(float) (0));
 //BA.debugLineNum = 511;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Left /*float*/ ));
 if (true) break;

case 17:
//C
this.state = 20;
 //BA.debugLineNum = 513;BA.debugLine="p.Initialize(xpnl_Triangle.Width, 0).LineTo(x";
_p.Initialize((float) (parent._xpnl_triangle.getWidth()),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (parent._xpnl_triangle.getHeight()/(double)2)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (0));
 //BA.debugLineNum = 514;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Top /*float*/ ));
 if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 516;BA.debugLine="p.Initialize(0, 0).LineTo(xpnl_Triangle.Width";
_p.Initialize((float) (0),(float) (0)).LineTo((float) (parent._xpnl_triangle.getWidth()),(float) (parent._xpnl_triangle.getHeight()/(double)2)).LineTo((float) (0),(float) (parent._xpnl_triangle.getHeight())).LineTo((float) (0),(float) (0));
 //BA.debugLineNum = 517;BA.debugLine="xpnl_Triangle.Left = xpnl_background.Left + g";
parent._xpnl_triangle.setLeft((int) (parent._xpnl_background.getLeft()+parent._g_triangleproperties.Top /*float*/ ));
 if (true) break;

case 20:
//C
this.state = 21;
;
 //BA.debugLineNum = 520;BA.debugLine="xCV.DrawPath(p, g_TriangleProperties.Color, Tru";
_xcv.DrawPath(_p,parent._g_triangleproperties.Color /*int*/ ,parent.__c.True,(float) (0));
 //BA.debugLineNum = 521;BA.debugLine="xCV.Invalidate";
_xcv.Invalidate();
 if (true) break;
;
 //BA.debugLineNum = 529;BA.debugLine="If AutoHideMs > 0 Then";

case 21:
//if
this.state = 24;
if (parent._autohidems>0) { 
this.state = 23;
}if (true) break;

case 23:
//C
this.state = 24;
 //BA.debugLineNum = 530;BA.debugLine="Sleep(AutoHideMs)";
parent.__c.Sleep(ba,this,parent._autohidems);
this.state = 28;
return;
case 28:
//C
this.state = 24;
;
 //BA.debugLineNum = 531;BA.debugLine="CloseMenu";
parent._closemenu();
 if (true) break;

case 24:
//C
this.state = 25;
;
 if (true) break;

case 25:
//C
this.state = -1;
;
 //BA.debugLineNum = 535;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public boolean  _removealldividers() throws Exception{
int _i = 0;
 //BA.debugLineNum = 209;BA.debugLine="Private Sub RemoveAllDividers As Boolean";
 //BA.debugLineNum = 210;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step1 = 1;
final int limit1 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit1 ;_i = _i + step1 ) {
 //BA.debugLineNum = 211;BA.debugLine="If xpnl_background.GetView(i).Tag = \"divider\" Th";
if ((_xpnl_background.GetView(_i).getTag()).equals((Object)("divider"))) { 
 //BA.debugLineNum = 212;BA.debugLine="xpnl_background.GetView(i).RemoveViewFromParent";
_xpnl_background.GetView(_i).RemoveViewFromParent();
 //BA.debugLineNum = 213;BA.debugLine="Return True";
if (true) return __c.True;
 };
 }
};
 //BA.debugLineNum = 216;BA.debugLine="Return False";
if (true) return __c.False;
 //BA.debugLineNum = 217;BA.debugLine="End Sub";
return false;
}
public String  _removedividers() throws Exception{
boolean _all_removed = false;
 //BA.debugLineNum = 219;BA.debugLine="Private Sub RemoveDividers";
 //BA.debugLineNum = 220;BA.debugLine="Dim all_removed As Boolean = True";
_all_removed = __c.True;
 //BA.debugLineNum = 221;BA.debugLine="Do While all_removed = True";
while (_all_removed==__c.True) {
 //BA.debugLineNum = 222;BA.debugLine="all_removed = RemoveAllDividers";
_all_removed = _removealldividers();
 }
;
 //BA.debugLineNum = 225;BA.debugLine="HasDividers = False";
_hasdividers = __c.False;
 //BA.debugLineNum = 226;BA.debugLine="End Sub";
return "";
}
public String  _removetitle() throws Exception{
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_item_background = null;
 //BA.debugLineNum = 181;BA.debugLine="Public Sub RemoveTitle";
 //BA.debugLineNum = 182;BA.debugLine="HasTitle = False";
_hastitle = __c.False;
 //BA.debugLineNum = 183;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step2 = 1;
final int limit2 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 184;BA.debugLine="Dim xpnl_item_background As B4XView = xpnl_backg";
_xpnl_item_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_item_background = _xpnl_background.GetView(_i);
 //BA.debugLineNum = 185;BA.debugLine="If xpnl_item_background.Tag = \"title\" Then";
if ((_xpnl_item_background.getTag()).equals((Object)("title"))) { 
 //BA.debugLineNum = 186;BA.debugLine="xpnl_item_background.RemoveViewFromParent";
_xpnl_item_background.RemoveViewFromParent();
 //BA.debugLineNum = 187;BA.debugLine="Return";
if (true) return "";
 };
 }
};
 //BA.debugLineNum = 190;BA.debugLine="End Sub";
return "";
}
public String  _resize(float _parent_width,float _parent_height) throws Exception{
 //BA.debugLineNum = 141;BA.debugLine="Public Sub Resize(parent_width As Float,parent_hei";
 //BA.debugLineNum = 142;BA.debugLine="max_x = parent_width";
_max_x = _parent_width;
 //BA.debugLineNum = 143;BA.debugLine="max_y = parent_height";
_max_y = _parent_height;
 //BA.debugLineNum = 144;BA.debugLine="End Sub";
return "";
}
public String  _setactivityhasactionbar(boolean _value) throws Exception{
 //BA.debugLineNum = 726;BA.debugLine="Public Sub setActivityHasActionBar(value As Boolea";
 //BA.debugLineNum = 727;BA.debugLine="actHasActionBar = value";
_acthasactionbar = _value;
 //BA.debugLineNum = 728;BA.debugLine="End Sub";
return "";
}
public String  _setbackgroundpanelcolor(int _color) throws Exception{
 //BA.debugLineNum = 573;BA.debugLine="Public Sub setBackgroundPanelColor(Color As Int)";
 //BA.debugLineNum = 574;BA.debugLine="m_BackgroundPanelColor = Color";
_m_backgroundpanelcolor = _color;
 //BA.debugLineNum = 575;BA.debugLine="End Sub";
return "";
}
public String  _setcircleclip(anywheresoftware.b4a.objects.B4XViewWrapper _pnl,int _radius) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 766;BA.debugLine="Private Sub SetCircleClip (pnl As B4XView,radius A";
 //BA.debugLineNum = 780;BA.debugLine="Dim jo As JavaObject = pnl";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_pnl.getObject()));
 //BA.debugLineNum = 781;BA.debugLine="jo.RunMethod(\"setClipToOutline\", Array(True))";
_jo.RunMethod("setClipToOutline",new Object[]{(Object)(__c.True)});
 //BA.debugLineNum = 783;BA.debugLine="End Sub";
return "";
}
public String  _setclickcolor(int _color) throws Exception{
 //BA.debugLineNum = 565;BA.debugLine="Public Sub setClickColor(Color As Int)";
 //BA.debugLineNum = 566;BA.debugLine="m_ClickColor = Color";
_m_clickcolor = _color;
 //BA.debugLineNum = 567;BA.debugLine="End Sub";
return "";
}
public String  _setcloseafteritemclick(boolean _enabled) throws Exception{
 //BA.debugLineNum = 238;BA.debugLine="Public Sub setCloseAfterItemClick(enabled As Boole";
 //BA.debugLineNum = 239;BA.debugLine="g_CloseAfterItemClick = enabled";
_g_closeafteritemclick = _enabled;
 //BA.debugLineNum = 240;BA.debugLine="End Sub";
return "";
}
public String  _setdividercolor(int _color) throws Exception{
 //BA.debugLineNum = 253;BA.debugLine="Public Sub setDividerColor(color As Int)";
 //BA.debugLineNum = 254;BA.debugLine="g_DividerColor = color";
_g_dividercolor = _color;
 //BA.debugLineNum = 255;BA.debugLine="End Sub";
return "";
}
public String  _setdividerenabled(boolean _enable) throws Exception{
 //BA.debugLineNum = 242;BA.debugLine="Public Sub setDividerEnabled(enable As Boolean)";
 //BA.debugLineNum = 243;BA.debugLine="g_DividerEnabled = enable";
_g_dividerenabled = _enable;
 //BA.debugLineNum = 244;BA.debugLine="If enable = False Then";
if (_enable==__c.False) { 
 //BA.debugLineNum = 245;BA.debugLine="RemoveDividers";
_removedividers();
 };
 //BA.debugLineNum = 247;BA.debugLine="End Sub";
return "";
}
public String  _setdividerheight(float _height) throws Exception{
 //BA.debugLineNum = 249;BA.debugLine="Public Sub setDividerHeight(height As Float)";
 //BA.debugLineNum = 250;BA.debugLine="g_DividerHeight = height";
_g_dividerheight = (int) (_height);
 //BA.debugLineNum = 251;BA.debugLine="End Sub";
return "";
}
public String  _setisinspecialcontainer(boolean _value) throws Exception{
 //BA.debugLineNum = 637;BA.debugLine="Public Sub setIsInSpecialContainer(value As Boolea";
 //BA.debugLineNum = 638;BA.debugLine="g_IsInSpecialContainer = value";
_g_isinspecialcontainer = _value;
 //BA.debugLineNum = 639;BA.debugLine="End Sub";
return "";
}
public String  _setitembackgroundcolor(int _crl) throws Exception{
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_item_background = null;
 //BA.debugLineNum = 701;BA.debugLine="Public Sub setItemBackgroundColor(crl As Int)";
 //BA.debugLineNum = 702;BA.debugLine="g_ItemLabelProperties.ItemBackgroundColor = crl";
_g_itemlabelproperties.ItemBackgroundColor /*int*/  = _crl;
 //BA.debugLineNum = 703;BA.debugLine="xpnl_background.Color = g_ItemLabelProperties.Ite";
_xpnl_background.setColor(_g_itemlabelproperties.ItemBackgroundColor /*int*/ );
 //BA.debugLineNum = 704;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step3 = 1;
final int limit3 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 705;BA.debugLine="Dim xpnl_item_background As B4XView = xpnl_backgr";
_xpnl_item_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_item_background = _xpnl_background.GetView(_i);
 //BA.debugLineNum = 706;BA.debugLine="xpnl_item_background.Color = crl";
_xpnl_item_background.setColor(_crl);
 }
};
 //BA.debugLineNum = 708;BA.debugLine="End Sub";
return "";
}
public String  _setmenucornerradius(int _radius) throws Exception{
 //BA.debugLineNum = 577;BA.debugLine="Public Sub setMenuCornerRadius(radius As Int)";
 //BA.debugLineNum = 578;BA.debugLine="m_CornerRadius = radius";
_m_cornerradius = (float) (_radius);
 //BA.debugLineNum = 579;BA.debugLine="xpnl_background.SetColorAndBorder(xpnl_background";
_xpnl_background.SetColorAndBorder(_xpnl_background.getColor(),(int) (0),(int) (0),(int) (_m_cornerradius));
 //BA.debugLineNum = 580;BA.debugLine="SetCircleClip(xpnl_background,radius)";
_setcircleclip(_xpnl_background,_radius);
 //BA.debugLineNum = 581;BA.debugLine="End Sub";
return "";
}
public String  _setmenuviewgap(float _gap) throws Exception{
 //BA.debugLineNum = 629;BA.debugLine="Public Sub setMenuViewGap(Gap As Float)";
 //BA.debugLineNum = 630;BA.debugLine="m_MenuViewGap = Gap";
_m_menuviewgap = _gap;
 //BA.debugLineNum = 631;BA.debugLine="End Sub";
return "";
}
public String  _setorientationhorizontal(String _orientation) throws Exception{
 //BA.debugLineNum = 718;BA.debugLine="Public Sub setOrientationHorizontal(orientation As";
 //BA.debugLineNum = 719;BA.debugLine="If orientation = getOrientationHorizontal_LEFT Or";
if ((_orientation).equals(_getorientationhorizontal_left()) || (_orientation).equals(_getorientationhorizontal_right())) { 
 //BA.debugLineNum = 720;BA.debugLine="g_OrientationHorizontal = orientation";
_g_orientationhorizontal = _orientation;
 }else {
 //BA.debugLineNum = 722;BA.debugLine="g_OrientationHorizontal = getOrientationHorizont";
_g_orientationhorizontal = _getorientationhorizontal_middle();
 };
 //BA.debugLineNum = 724;BA.debugLine="End Sub";
return "";
}
public String  _setorientationvertical(String _orientation) throws Exception{
 //BA.debugLineNum = 710;BA.debugLine="Public Sub setOrientationVertical(orientation As S";
 //BA.debugLineNum = 711;BA.debugLine="If orientation = getOrientationVertical_BOTTOM Th";
if ((_orientation).equals(_getorientationvertical_bottom())) { 
 //BA.debugLineNum = 712;BA.debugLine="g_OrientationVertical = orientation";
_g_orientationvertical = _orientation;
 }else {
 //BA.debugLineNum = 714;BA.debugLine="g_OrientationVertical = getOrientationVertical_T";
_g_orientationvertical = _getorientationvertical_top();
 };
 //BA.debugLineNum = 716;BA.debugLine="End Sub";
return "";
}
public String  _setshowtriangle(boolean _show) throws Exception{
 //BA.debugLineNum = 633;BA.debugLine="Public Sub setShowTriangle(Show As Boolean)";
 //BA.debugLineNum = 634;BA.debugLine="m_ShowTriangle = Show";
_m_showtriangle = _show;
 //BA.debugLineNum = 635;BA.debugLine="End Sub";
return "";
}
public String  _updateviews(float _width) throws Exception{
float _tmp_divider_padding = 0f;
float _tmp_item_padding = 0f;
int _tmp_index_padding = 0;
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_item_background = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_text = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_divider = null;
 //BA.debugLineNum = 257;BA.debugLine="Private Sub UpdateViews(width As Float)";
 //BA.debugLineNum = 259;BA.debugLine="Dim tmp_divider_padding As Float = 0";
_tmp_divider_padding = (float) (0);
 //BA.debugLineNum = 260;BA.debugLine="If g_DividerEnabled Then";
if (_g_dividerenabled) { 
 //BA.debugLineNum = 261;BA.debugLine="tmp_divider_padding = g_DividerHeight";
_tmp_divider_padding = (float) (_g_dividerheight);
 };
 //BA.debugLineNum = 264;BA.debugLine="Dim tmp_item_padding As Float = 0";
_tmp_item_padding = (float) (0);
 //BA.debugLineNum = 265;BA.debugLine="Dim tmp_index_padding As Int = 0";
_tmp_index_padding = (int) (0);
 //BA.debugLineNum = 266;BA.debugLine="If HasTitle Then";
if (_hastitle) { 
 //BA.debugLineNum = 267;BA.debugLine="tmp_item_padding = g_TitleLabelProperties.Height";
_tmp_item_padding = _g_titlelabelproperties.Height /*float*/ ;
 //BA.debugLineNum = 268;BA.debugLine="tmp_index_padding = 1";
_tmp_index_padding = (int) (1);
 };
 //BA.debugLineNum = 271;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step11 = 1;
final int limit11 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 272;BA.debugLine="Dim xpnl_item_background As B4XView = xpnl_backg";
_xpnl_item_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_item_background = _xpnl_background.GetView(_i);
 //BA.debugLineNum = 273;BA.debugLine="If xpnl_item_background.Tag = \"item\" Then";
if ((_xpnl_item_background.getTag()).equals((Object)("item"))) { 
 //BA.debugLineNum = 274;BA.debugLine="Dim xlbl_text As B4XView = xpnl_item_background";
_xlbl_text = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_text = _xpnl_item_background.GetView((int) (0));
 //BA.debugLineNum = 276;BA.debugLine="xpnl_item_background.SetLayoutAnimated(0,0,tmp_";
_xpnl_item_background.SetLayoutAnimated((int) (0),(int) (0),(int) (_tmp_item_padding+(double)(BA.ObjectToNumber(_iif2(_hastitle==__c.False,(Object)(0),(Object)(_tmp_divider_padding))))+(_i-_tmp_index_padding)*(_item_height+_tmp_divider_padding)),(int) (_width),(int) (_item_height));
 //BA.debugLineNum = 280;BA.debugLine="xlbl_text.SetLayoutAnimated(0,0 + g_ItemLabelPr";
_xlbl_text.SetLayoutAnimated((int) (0),(int) (0+_g_itemlabelproperties.LeftRightPadding /*float*/ ),(int) (0),(int) (_xpnl_item_background.getWidth()-(_g_itemlabelproperties.LeftRightPadding /*float*/ *2)),_xpnl_item_background.getHeight());
 }else if((_xpnl_item_background.getTag()).equals((Object)("title"))) { 
 //BA.debugLineNum = 282;BA.debugLine="Dim xlbl_text As B4XView = xpnl_item_background";
_xlbl_text = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_text = _xpnl_item_background.GetView((int) (0));
 //BA.debugLineNum = 283;BA.debugLine="xpnl_item_background.SetLayoutAnimated(0,0,0,wi";
_xpnl_item_background.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_g_titlelabelproperties.Height /*float*/ ));
 //BA.debugLineNum = 284;BA.debugLine="xlbl_text.SetLayoutAnimated(0,0 + g_ItemLabelPr";
_xlbl_text.SetLayoutAnimated((int) (0),(int) (0+_g_itemlabelproperties.LeftRightPadding /*float*/ ),(int) (0),(int) (_xpnl_item_background.getWidth()-(_g_itemlabelproperties.LeftRightPadding /*float*/ *2)),_xpnl_item_background.getHeight());
 }else if((_xpnl_item_background.getTag()).equals((Object)("divider"))) { 
 //BA.debugLineNum = 286;BA.debugLine="xpnl_item_background.SetLayoutAnimated(0,0,0,wi";
_xpnl_item_background.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),_g_dividerheight);
 };
 }
};
 //BA.debugLineNum = 291;BA.debugLine="For i = 0 To xpnl_background.NumberOfViews -1";
{
final int step25 = 1;
final int limit25 = (int) (_xpnl_background.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit25 ;_i = _i + step25 ) {
 //BA.debugLineNum = 293;BA.debugLine="Dim xpnl_item_background As B4XView = xpnl_backg";
_xpnl_item_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_item_background = _xpnl_background.GetView(_i);
 //BA.debugLineNum = 295;BA.debugLine="If (xpnl_item_background.Tag = \"item\" Or xpnl_it";
if (((_xpnl_item_background.getTag()).equals((Object)("item")) || (_xpnl_item_background.getTag()).equals((Object)("title"))) && _hasdividers) { 
 //BA.debugLineNum = 299;BA.debugLine="If (g_item_count + tmp_index_padding + i) <> xp";
if ((_g_item_count+_tmp_index_padding+_i)!=_xpnl_background.getNumberOfViews()) { 
 //BA.debugLineNum = 300;BA.debugLine="Dim xpnl_divider As B4XView = xpnl_background.";
_xpnl_divider = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_divider = _xpnl_background.GetView((int) (_g_item_count+_tmp_index_padding+_i));
 //BA.debugLineNum = 301;BA.debugLine="If xpnl_divider.Tag = \"divider\" Then";
if ((_xpnl_divider.getTag()).equals((Object)("divider"))) { 
 //BA.debugLineNum = 303;BA.debugLine="xpnl_divider.SetLayoutAnimated(0,0,xpnl_item_";
_xpnl_divider.SetLayoutAnimated((int) (0),(int) (0),(int) (_xpnl_item_background.getTop()+_xpnl_item_background.getHeight()),(int) (_width),_g_dividerheight);
 };
 };
 };
 }
};
 //BA.debugLineNum = 309;BA.debugLine="End Sub";
return "";
}
public int[]  _viewscreenposition(anywheresoftware.b4a.objects.B4XViewWrapper _view) throws Exception{
int[] _lefttop = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 813;BA.debugLine="Sub ViewScreenPosition (view As B4XView) As Int()";
 //BA.debugLineNum = 815;BA.debugLine="Dim leftTop(2) As Int";
_lefttop = new int[(int) (2)];
;
 //BA.debugLineNum = 817;BA.debugLine="Dim JO As JavaObject = view";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_view.getObject()));
 //BA.debugLineNum = 818;BA.debugLine="JO.RunMethod(\"getLocationOnScreen\", Array As Obje";
_jo.RunMethod("getLocationOnScreen",new Object[]{(Object)(_lefttop)});
 //BA.debugLineNum = 837;BA.debugLine="Return Array As Int(leftTop(0), leftTop(1))";
if (true) return new int[]{_lefttop[(int) (0)],_lefttop[(int) (1)]};
 //BA.debugLineNum = 838;BA.debugLine="End Sub";
return null;
}
public String  _xpnl_touch_click() throws Exception{
 //BA.debugLineNum = 556;BA.debugLine="Private Sub xpnl_touch_Click";
 //BA.debugLineNum = 557;BA.debugLine="CloseMenu";
_closemenu();
 //BA.debugLineNum = 558;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
