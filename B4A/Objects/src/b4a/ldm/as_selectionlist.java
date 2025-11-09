package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class as_selectionlist extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.as_selectionlist");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.as_selectionlist.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public String _meventname = "";
public Object _mcallback = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _mbase = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public Object _tag = null;
public b4a.ldm.b4xorderedmap _m_datamap = null;
public b4a.ldm.b4xorderedmap _m_subdatamap = null;
public double _m_oldwidth = 0;
public b4a.ldm.as_selectionlist._as_selectionlist_itemproperties _g_itemproperties = null;
public b4a.ldm.as_selectionlist._as_selectionlist_subitemproperties _g_subitemproperties = null;
public b4a.ldm.as_selectionlist._as_selectionlist_selecteditemproperties _g_selecteditemproperties = null;
public b4a.ldm.as_selectionlist._as_selectionlist_selectedsubitemproperties _g_selectedsubitempropertiess = null;
public b4a.ldm.as_selectionlist._as_selectionlist_checkitemproperties _g_checkitemproperties = null;
public b4a.example3.customlistview _xclv_main = null;
public anywheresoftware.b4a.objects.collections.Map _m_selectionmap = null;
public float _m_cornerradius = 0f;
public float _m_sidegap = 0f;
public String _m_selectionmode = "";
public String _m_rootitemclickbehavior = "";
public boolean _m_candeselect = false;
public int _m_backgroundcolor = 0;
public String _m_themechangetransition = "";
public boolean _m_showseperators = false;
public String _m_seperatorwidth = "";
public int _m_maxselectioncount = 0;
public boolean _m_hapticfeedback = false;
public boolean _m_issubmenuopen = false;
public boolean _m_isinsearchmode = false;
public String _m_searchbytext = "";
public Object _m_searchbyobject = null;
public String _m_selectioniconalignment = "";
public float _m_textgap = 0f;
public int _m_searchtexthighlightedcolor = 0;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_subitembackground = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_subitemlistbase = null;
public b4a.example3.customlistview _xclv_subitems = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_rootcollapsbutton = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_rootclvpanelbackground = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_rootitembackground = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_rootcheckitem = null;
public boolean _m_emptylisttextvisibility = false;
public anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_emptylisttext = null;
public String _m_emptylisttext = "";
public String _m_emptysearchlisttext = "";
public b4a.ldm.bctextengine _m_textengine = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xiv_refreshimage = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public static class _as_selectionlist_item{
public boolean IsInitialized;
public String Text;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper Icon;
public Object Value;
public void Initialize() {
IsInitialized = true;
Text = "";
Icon = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
Value = new Object();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_itemproperties{
public boolean IsInitialized;
public int BackgroundColor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public int TextColor;
public int SeperatorColor;
public float Height;
public void Initialize() {
IsInitialized = true;
BackgroundColor = 0;
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
TextColor = 0;
SeperatorColor = 0;
Height = 0f;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_selecteditemproperties{
public boolean IsInitialized;
public int BackgroundColor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public int TextColor;
public void Initialize() {
IsInitialized = true;
BackgroundColor = 0;
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
TextColor = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_subitem{
public boolean IsInitialized;
public b4a.ldm.as_selectionlist._as_selectionlist_item RootItem;
public String Text;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper Icon;
public Object Value;
public void Initialize() {
IsInitialized = true;
RootItem = new b4a.ldm.as_selectionlist._as_selectionlist_item();
Text = "";
Icon = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
Value = new Object();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_subitemproperties{
public boolean IsInitialized;
public int BackgroundColor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public int TextColor;
public int SeperatorColor;
public float Height;
public void Initialize() {
IsInitialized = true;
BackgroundColor = 0;
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
TextColor = 0;
SeperatorColor = 0;
Height = 0f;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_selectedsubitemproperties{
public boolean IsInitialized;
public int BackgroundColor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public int TextColor;
public void Initialize() {
IsInitialized = true;
BackgroundColor = 0;
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
TextColor = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_checkitemproperties{
public boolean IsInitialized;
public String UncheckIcon;
public String CheckedIcon;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont xFont;
public int SelectedTextColor;
public int UnselectedTextColor;
public void Initialize() {
IsInitialized = true;
UncheckIcon = "";
CheckedIcon = "";
xFont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
SelectedTextColor = 0;
UnselectedTextColor = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_customdrawitemviews{
public boolean IsInitialized;
public anywheresoftware.b4a.objects.B4XViewWrapper BackgroundPanel;
public anywheresoftware.b4a.objects.B4XViewWrapper ItemBackgroundPanel;
public b4a.ldm.bblabel ItemTextLabel;
public anywheresoftware.b4a.objects.B4XViewWrapper CheckIconLabel;
public anywheresoftware.b4a.objects.B4XViewWrapper SeperatorPanel;
public anywheresoftware.b4a.objects.B4XViewWrapper IconImageView;
public anywheresoftware.b4a.objects.B4XViewWrapper CollapsIconLabel;
public void Initialize() {
IsInitialized = true;
BackgroundPanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
ItemBackgroundPanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
ItemTextLabel = new b4a.ldm.bblabel();
CheckIconLabel = new anywheresoftware.b4a.objects.B4XViewWrapper();
SeperatorPanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
IconImageView = new anywheresoftware.b4a.objects.B4XViewWrapper();
CollapsIconLabel = new anywheresoftware.b4a.objects.B4XViewWrapper();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _as_selectionlist_theme{
public boolean IsInitialized;
public int BackgroundColor;
public int Item_BackgroundColor;
public int Item_TextColor;
public int Item_SeperatorColor;
public int SubItem_BackgroundColor;
public int SubItem_TextColor;
public int SubItem_SeperatorColor;
public int SearchTextHighlightedColor;
public int EmptyListTextColor;
public int CheckItem_SelectedTextColor;
public int CheckItem_UnselectedTextColor;
public void Initialize() {
IsInitialized = true;
BackgroundColor = 0;
Item_BackgroundColor = 0;
Item_TextColor = 0;
Item_SeperatorColor = 0;
SubItem_BackgroundColor = 0;
SubItem_TextColor = 0;
SubItem_SeperatorColor = 0;
SearchTextHighlightedColor = 0;
EmptyListTextColor = 0;
CheckItem_SelectedTextColor = 0;
CheckItem_UnselectedTextColor = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public b4a.ldm.as_selectionlist._as_selectionlist_item  _additem(String _text,anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _icon,Object _value) throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
 //BA.debugLineNum = 416;BA.debugLine="Public Sub AddItem(Text As String,Icon As B4XBitma";
 //BA.debugLineNum = 418;BA.debugLine="Dim Item As AS_SelectionList_Item";
_item = new b4a.ldm.as_selectionlist._as_selectionlist_item();
 //BA.debugLineNum = 419;BA.debugLine="Item.Initialize";
_item.Initialize();
 //BA.debugLineNum = 420;BA.debugLine="Item.Text = Text";
_item.Text /*String*/  = _text;
 //BA.debugLineNum = 421;BA.debugLine="Item.Icon = Icon";
_item.Icon /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/  = _icon;
 //BA.debugLineNum = 422;BA.debugLine="Item.Value = Value";
_item.Value /*Object*/  = _value;
 //BA.debugLineNum = 424;BA.debugLine="AddItemIntern(Item,True)";
_additemintern(_item,__c.True);
 //BA.debugLineNum = 425;BA.debugLine="Return Item";
if (true) return _item;
 //BA.debugLineNum = 426;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.as_selectionlist._as_selectionlist_item  _additem2(b4a.ldm.as_selectionlist._as_selectionlist_item _item) throws Exception{
 //BA.debugLineNum = 428;BA.debugLine="Public Sub AddItem2(Item As AS_SelectionList_Item)";
 //BA.debugLineNum = 429;BA.debugLine="AddItemIntern(Item,True)";
_additemintern(_item,__c.True);
 //BA.debugLineNum = 430;BA.debugLine="Return Item";
if (true) return _item;
 //BA.debugLineNum = 431;BA.debugLine="End Sub";
return null;
}
public String  _additemintern(b4a.ldm.as_selectionlist._as_selectionlist_item _item,boolean _add2datamap) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_background = null;
 //BA.debugLineNum = 983;BA.debugLine="Private Sub AddItemIntern(Item As AS_SelectionList";
 //BA.debugLineNum = 985;BA.debugLine="Dim xpnl_Background As B4XView = xui.CreatePanel(";
_xpnl_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_background = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 986;BA.debugLine="xpnl_Background.SetLayoutAnimated(0,0,0,mBase.Wid";
_xpnl_background.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_mbase.getWidth(),(int) (_g_itemproperties.Height /*float*/ ));
 //BA.debugLineNum = 987;BA.debugLine="xpnl_Background.Color = m_BackgroundColor";
_xpnl_background.setColor(_m_backgroundcolor);
 //BA.debugLineNum = 989;BA.debugLine="If Add2DataMap Then m_DataMap.Put(Item,xclv_Main.";
if (_add2datamap) { 
_m_datamap._put /*String*/ ((Object)(_item),(Object)(_xclv_main._getsize()));};
 //BA.debugLineNum = 990;BA.debugLine="xclv_Main.Add(xpnl_Background,Item)";
_xclv_main._add(_xpnl_background,(Object)(_item));
 //BA.debugLineNum = 991;BA.debugLine="xlbl_EmptyListText.Visible = False";
_xlbl_emptylisttext.setVisible(__c.False);
 //BA.debugLineNum = 992;BA.debugLine="End Sub";
return "";
}
public b4a.ldm.as_selectionlist._as_selectionlist_subitem  _addsubitem(b4a.ldm.as_selectionlist._as_selectionlist_item _rootitem,String _text,anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _icon,Object _value) throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
 //BA.debugLineNum = 433;BA.debugLine="Public Sub AddSubItem(RootItem As AS_SelectionList";
 //BA.debugLineNum = 435;BA.debugLine="Dim SubItem As AS_SelectionList_SubItem";
_subitem = new b4a.ldm.as_selectionlist._as_selectionlist_subitem();
 //BA.debugLineNum = 436;BA.debugLine="SubItem.Initialize";
_subitem.Initialize();
 //BA.debugLineNum = 437;BA.debugLine="SubItem.RootItem = RootItem";
_subitem.RootItem /*b4a.ldm.as_selectionlist._as_selectionlist_item*/  = _rootitem;
 //BA.debugLineNum = 438;BA.debugLine="SubItem.Text = Text";
_subitem.Text /*String*/  = _text;
 //BA.debugLineNum = 439;BA.debugLine="SubItem.Icon = Icon";
_subitem.Icon /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/  = _icon;
 //BA.debugLineNum = 440;BA.debugLine="SubItem.Value = Value";
_subitem.Value /*Object*/  = _value;
 //BA.debugLineNum = 442;BA.debugLine="Dim lstSubItems As List";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 443;BA.debugLine="If m_SubDataMap.ContainsKey(RootItem) Then";
if (_m_subdatamap._containskey /*boolean*/ ((Object)(_rootitem))) { 
 //BA.debugLineNum = 444;BA.debugLine="lstSubItems = m_SubDataMap.Get(RootItem)";
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ ((Object)(_rootitem))));
 }else {
 //BA.debugLineNum = 446;BA.debugLine="lstSubItems.Initialize";
_lstsubitems.Initialize();
 };
 //BA.debugLineNum = 449;BA.debugLine="lstSubItems.Add(SubItem)";
_lstsubitems.Add((Object)(_subitem));
 //BA.debugLineNum = 451;BA.debugLine="m_SubDataMap.Put(RootItem,lstSubItems)";
_m_subdatamap._put /*String*/ ((Object)(_rootitem),(Object)(_lstsubitems.getObject()));
 //BA.debugLineNum = 452;BA.debugLine="Return SubItem";
if (true) return _subitem;
 //BA.debugLineNum = 454;BA.debugLine="End Sub";
return null;
}
public void  _base_resize(double _width,double _height) throws Exception{
ResumableSub_Base_Resize rsub = new ResumableSub_Base_Resize(this,_width,_height);
rsub.resume(ba, null);
}
public static class ResumableSub_Base_Resize extends BA.ResumableSub {
public ResumableSub_Base_Resize(b4a.ldm.as_selectionlist parent,double _width,double _height) {
this.parent = parent;
this._width = _width;
this._height = _height;
}
b4a.ldm.as_selectionlist parent;
double _width;
double _height;
int _oldoffsety = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 384;BA.debugLine="mBase.SetLayoutAnimated(0,mBase.Left,mBase.Top,Wi";
parent._mbase.SetLayoutAnimated((int) (0),parent._mbase.getLeft(),parent._mbase.getTop(),(int) (_width),(int) (_height));
 //BA.debugLineNum = 385;BA.debugLine="xpnl_SubItemBackground.SetLayoutAnimated(0,0,0,Wi";
parent._xpnl_subitembackground.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 //BA.debugLineNum = 387;BA.debugLine="Dim OldOffsetY As Int = xclv_Main.sv.ScrollViewOf";
_oldoffsety = parent._xclv_main._sv.getScrollViewOffsetY();
 //BA.debugLineNum = 389;BA.debugLine="xclv_Main.AsView.SetLayoutAnimated(0,0,0,Width,He";
parent._xclv_main._asview().SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 //BA.debugLineNum = 390;BA.debugLine="xclv_Main.Base_Resize(Width,Height)";
parent._xclv_main._base_resize(_width,_height);
 //BA.debugLineNum = 391;BA.debugLine="xiv_RefreshImage.SetLayoutAnimated(0,0,0,Width,He";
parent._xiv_refreshimage.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 //BA.debugLineNum = 392;BA.debugLine="xlbl_EmptyListText.SetLayoutAnimated(0,mBase.Widt";
parent._xlbl_emptylisttext.SetLayoutAnimated((int) (0),(int) (parent._mbase.getWidth()/(double)2-(double)(BA.ObjectToNumber(((_width<parent.__c.DipToCurrent((int) (200))) ? ((Object)(_width)) : ((Object)(parent.__c.DipToCurrent((int) (200)))))))/(double)2),(int) (parent._mbase.getHeight()/(double)2-parent.__c.DipToCurrent((int) (100))/(double)2),(int)(BA.ObjectToNumber(((_width<parent.__c.DipToCurrent((int) (200))) ? ((Object)(_width)) : ((Object)(parent.__c.DipToCurrent((int) (200))))))),parent.__c.DipToCurrent((int) (100)));
 //BA.debugLineNum = 394;BA.debugLine="xclv_Main.sv.ScrollViewOffsetY = Max(0,OldOffsetY";
parent._xclv_main._sv.setScrollViewOffsetY((int) (parent.__c.Max(0,_oldoffsety)));
 //BA.debugLineNum = 396;BA.debugLine="If m_OldWidth <> Width Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._m_oldwidth!=_width) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 397;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 5;
return;
case 5:
//C
this.state = 4;
;
 //BA.debugLineNum = 398;BA.debugLine="RefreshList";
parent._refreshlist();
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 400;BA.debugLine="m_OldWidth = mBase.Width";
parent._m_oldwidth = parent._mbase.getWidth();
 //BA.debugLineNum = 402;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _builditem(anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_background,Object _item,b4a.example3.customlistview _xclv) throws Exception{
int _currentindex = 0;
float _sidegap = 0f;
float _itemwidth = 0f;
float _checkitemwidth = 0f;
String _text = "";
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _icon = null;
int _backgroundcolor = 0;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _xfont = null;
int _textcolor = 0;
int _seperatorcolor = 0;
int _selectedbackgroundcolor = 0;
int _selectedtextcolor = 0;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _selectedfont = null;
boolean _isselected = false;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_itembackground = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_itemtext = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_itemtext = null;
b4a.ldm.bblabel _xbblbl_itemtext = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_checkitem = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_seperator = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xiv_icon = null;
anywheresoftware.b4a.objects.B4XViewWrapper _xlbl_collapsbutton = null;
boolean _searchvaluefound = false;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
b4a.ldm.as_selectionlist._as_selectionlist_customdrawitemviews _views = null;
 //BA.debugLineNum = 1053;BA.debugLine="Private Sub BuildItem(xpnl_Background As B4XView,I";
 //BA.debugLineNum = 1055;BA.debugLine="Dim CurrentIndex As Int = xclv.GetItemFromView(xp";
_currentindex = _xclv._getitemfromview(_xpnl_background);
 //BA.debugLineNum = 1056;BA.debugLine="Dim SideGap As Float = IIf(xclv = xclv_Main,m_Sid";
_sidegap = (float)(BA.ObjectToNumber((((_xclv).equals(_xclv_main)) ? ((Object)(_m_sidegap)) : ((Object)(0)))));
 //BA.debugLineNum = 1057;BA.debugLine="Dim ItemWidth As Float = IIf(xclv = xclv_Main,mBa";
_itemwidth = (float)(BA.ObjectToNumber((((_xclv).equals(_xclv_main)) ? ((Object)(_mbase.getWidth()-_sidegap*2)) : ((Object)(_mbase.getWidth()-_m_sidegap*2+(double)(BA.ObjectToNumber(((_currentindex>0) ? ((Object)(_m_textgap)) : ((Object)(0))))))))));
 //BA.debugLineNum = 1058;BA.debugLine="Dim CheckItemWidth As Float = 20dip";
_checkitemwidth = (float) (__c.DipToCurrent((int) (20)));
 //BA.debugLineNum = 1060;BA.debugLine="Dim Text As String";
_text = "";
 //BA.debugLineNum = 1061;BA.debugLine="Dim Icon As B4XBitmap";
_icon = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
 //BA.debugLineNum = 1063;BA.debugLine="Dim BackgroundColor As Int";
_backgroundcolor = 0;
 //BA.debugLineNum = 1064;BA.debugLine="Dim xFont As B4XFont";
_xfont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
 //BA.debugLineNum = 1065;BA.debugLine="Dim TextColor As Int";
_textcolor = 0;
 //BA.debugLineNum = 1066;BA.debugLine="Dim SeperatorColor As Int";
_seperatorcolor = 0;
 //BA.debugLineNum = 1069;BA.debugLine="Dim SelectedBackgroundColor As Int";
_selectedbackgroundcolor = 0;
 //BA.debugLineNum = 1070;BA.debugLine="Dim SelectedTextColor As Int";
_selectedtextcolor = 0;
 //BA.debugLineNum = 1071;BA.debugLine="Dim SelectedFont As B4XFont";
_selectedfont = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
 //BA.debugLineNum = 1073;BA.debugLine="If Item Is AS_SelectionList_Item Then";
if (_item instanceof b4a.ldm.as_selectionlist._as_selectionlist_item) { 
 //BA.debugLineNum = 1074;BA.debugLine="Text = Item.As(AS_SelectionList_Item).Text";
_text = ((b4a.ldm.as_selectionlist._as_selectionlist_item)(_item)).Text /*String*/ ;
 //BA.debugLineNum = 1075;BA.debugLine="Icon = Item.As(AS_SelectionList_Item).Icon";
_icon = ((b4a.ldm.as_selectionlist._as_selectionlist_item)(_item)).Icon /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ ;
 //BA.debugLineNum = 1076;BA.debugLine="BackgroundColor = g_ItemProperties.BackgroundCol";
_backgroundcolor = _g_itemproperties.BackgroundColor /*int*/ ;
 //BA.debugLineNum = 1077;BA.debugLine="xFont = g_ItemProperties.xFont";
_xfont = _g_itemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ ;
 //BA.debugLineNum = 1078;BA.debugLine="TextColor = g_ItemProperties.TextColor";
_textcolor = _g_itemproperties.TextColor /*int*/ ;
 //BA.debugLineNum = 1079;BA.debugLine="SeperatorColor = g_ItemProperties.SeperatorColor";
_seperatorcolor = _g_itemproperties.SeperatorColor /*int*/ ;
 //BA.debugLineNum = 1081;BA.debugLine="SelectedBackgroundColor = g_SelectedItemProperti";
_selectedbackgroundcolor = _g_selecteditemproperties.BackgroundColor /*int*/ ;
 //BA.debugLineNum = 1082;BA.debugLine="SelectedFont = g_SelectedItemProperties.xFont";
_selectedfont = _g_selecteditemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ ;
 //BA.debugLineNum = 1083;BA.debugLine="SelectedTextColor = g_SelectedItemProperties.Tex";
_selectedtextcolor = _g_selecteditemproperties.TextColor /*int*/ ;
 }else {
 //BA.debugLineNum = 1085;BA.debugLine="Text = Item.As(AS_SelectionList_SubItem).Text";
_text = ((b4a.ldm.as_selectionlist._as_selectionlist_subitem)(_item)).Text /*String*/ ;
 //BA.debugLineNum = 1086;BA.debugLine="Icon = Item.As(AS_SelectionList_SubItem).Icon";
_icon = ((b4a.ldm.as_selectionlist._as_selectionlist_subitem)(_item)).Icon /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ ;
 //BA.debugLineNum = 1087;BA.debugLine="BackgroundColor = g_SubItemProperties.Background";
_backgroundcolor = _g_subitemproperties.BackgroundColor /*int*/ ;
 //BA.debugLineNum = 1088;BA.debugLine="xFont = g_SubItemProperties.xFont";
_xfont = _g_subitemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ ;
 //BA.debugLineNum = 1089;BA.debugLine="TextColor = g_SubItemProperties.TextColor";
_textcolor = _g_subitemproperties.TextColor /*int*/ ;
 //BA.debugLineNum = 1090;BA.debugLine="SeperatorColor = g_SubItemProperties.SeperatorCo";
_seperatorcolor = _g_subitemproperties.SeperatorColor /*int*/ ;
 //BA.debugLineNum = 1091;BA.debugLine="SelectedBackgroundColor = g_SelectedSubItemPrope";
_selectedbackgroundcolor = _g_selectedsubitempropertiess.BackgroundColor /*int*/ ;
 //BA.debugLineNum = 1092;BA.debugLine="SelectedFont = g_SelectedSubItemPropertiess.xFon";
_selectedfont = _g_selectedsubitempropertiess.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ ;
 //BA.debugLineNum = 1093;BA.debugLine="SelectedTextColor = g_SelectedSubItemPropertiess";
_selectedtextcolor = _g_selectedsubitempropertiess.TextColor /*int*/ ;
 };
 //BA.debugLineNum = 1097;BA.debugLine="Dim isSelected As Boolean = m_SelectionMap.Contai";
_isselected = _m_selectionmap.ContainsKey(_item);
 //BA.debugLineNum = 1099;BA.debugLine="Dim xpnl_ItemBackground As B4XView = xui.CreatePa";
_xpnl_itembackground = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_itembackground = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1100;BA.debugLine="xpnl_ItemBackground.Tag = \"xpnl_ItemBackground\"";
_xpnl_itembackground.setTag((Object)("xpnl_ItemBackground"));
 //BA.debugLineNum = 1101;BA.debugLine="xpnl_Background.AddView(xpnl_ItemBackground,SideG";
_xpnl_background.AddView((android.view.View)(_xpnl_itembackground.getObject()),(int) (_sidegap),(int) (0),(int) (_itemwidth),_xpnl_background.getHeight());
 //BA.debugLineNum = 1102;BA.debugLine="xpnl_Background.Color = m_BackgroundColor";
_xpnl_background.setColor(_m_backgroundcolor);
 //BA.debugLineNum = 1103;BA.debugLine="xpnl_ItemBackground.Color = IIf(isSelected,Select";
_xpnl_itembackground.setColor((int)(BA.ObjectToNumber(((_isselected) ? ((Object)(_selectedbackgroundcolor)) : ((Object)(_backgroundcolor))))));
 //BA.debugLineNum = 1120;BA.debugLine="Dim xpnl_ItemText As B4XView = xui.CreatePanel(\"\"";
_xpnl_itemtext = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_itemtext = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1121;BA.debugLine="xpnl_ItemText.SetLayoutAnimated(0,0,0,1dip,1dip)";
_xpnl_itemtext.SetLayoutAnimated((int) (0),(int) (0),(int) (0),__c.DipToCurrent((int) (1)),__c.DipToCurrent((int) (1)));
 //BA.debugLineNum = 1123;BA.debugLine="Dim xlbl_ItemText As B4XView = CreateLabel(\"\")";
_xlbl_itemtext = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_itemtext = _createlabel("");
 //BA.debugLineNum = 1124;BA.debugLine="xlbl_ItemText.Text = \"\"";
_xlbl_itemtext.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 1125;BA.debugLine="xlbl_ItemText.Font = IIf(isSelected,SelectedFont,";
_xlbl_itemtext.setFont((anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont)(((_isselected) ? ((Object)(_selectedfont)) : ((Object)(_xfont)))));
 //BA.debugLineNum = 1126;BA.debugLine="xlbl_ItemText.TextColor = IIf(isSelected,Selected";
_xlbl_itemtext.setTextColor((int)(BA.ObjectToNumber(((_isselected) ? ((Object)(_selectedtextcolor)) : ((Object)(_textcolor))))));
 //BA.debugLineNum = 1127;BA.debugLine="xlbl_ItemText.SetTextAlignment(\"CENTER\",\"LEFT\")";
_xlbl_itemtext.SetTextAlignment("CENTER","LEFT");
 //BA.debugLineNum = 1129;BA.debugLine="Dim xbblbl_ItemText As BBLabel";
_xbblbl_itemtext = new b4a.ldm.bblabel();
 //BA.debugLineNum = 1130;BA.debugLine="xbblbl_ItemText.Initialize(Me,\"xbblbl_ItemText\")";
_xbblbl_itemtext._initialize /*String*/ (ba,this,"xbblbl_ItemText");
 //BA.debugLineNum = 1131;BA.debugLine="xbblbl_ItemText.DesignerCreateView(xpnl_ItemText,";
_xbblbl_itemtext._designercreateview /*String*/ ((Object)(_xpnl_itemtext.getObject()),(anywheresoftware.b4a.objects.LabelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.LabelWrapper(), (android.widget.TextView)(_xlbl_itemtext.getObject())),__c.createMap(new Object[] {}));
 //BA.debugLineNum = 1132;BA.debugLine="xbblbl_ItemText.TextEngine = m_TextEngine";
_xbblbl_itemtext._settextengine /*b4a.ldm.bctextengine*/ (_m_textengine);
 //BA.debugLineNum = 1133;BA.debugLine="xbblbl_ItemText.Tag = \"xbblbl_ItemText\"";
_xbblbl_itemtext._tag /*Object*/  = (Object)("xbblbl_ItemText");
 //BA.debugLineNum = 1136;BA.debugLine="Dim xlbl_CheckItem As B4XView = CreateLabel(\"\")";
_xlbl_checkitem = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_checkitem = _createlabel("");
 //BA.debugLineNum = 1137;BA.debugLine="xlbl_CheckItem.Tag = \"xlbl_CheckItem\"";
_xlbl_checkitem.setTag((Object)("xlbl_CheckItem"));
 //BA.debugLineNum = 1138;BA.debugLine="xlbl_CheckItem.TextColor = IIf(isSelected,g_Check";
_xlbl_checkitem.setTextColor((int)(BA.ObjectToNumber(((_isselected) ? ((Object)(_g_checkitemproperties.SelectedTextColor /*int*/ )) : ((Object)(_g_checkitemproperties.UnselectedTextColor /*int*/ ))))));
 //BA.debugLineNum = 1139;BA.debugLine="xlbl_CheckItem.SetTextAlignment(\"CENTER\",\"CENTER\"";
_xlbl_checkitem.SetTextAlignment("CENTER","CENTER");
 //BA.debugLineNum = 1140;BA.debugLine="xlbl_CheckItem.Font = g_CheckItemProperties.xFont";
_xlbl_checkitem.setFont(_g_checkitemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ );
 //BA.debugLineNum = 1142;BA.debugLine="If m_SelectionMap.ContainsKey(Item) Then";
if (_m_selectionmap.ContainsKey(_item)) { 
 //BA.debugLineNum = 1143;BA.debugLine="xlbl_CheckItem.Text = g_CheckItemProperties.Chec";
_xlbl_checkitem.setText(BA.ObjectToCharSequence(_g_checkitemproperties.CheckedIcon /*String*/ ));
 }else {
 //BA.debugLineNum = 1145;BA.debugLine="xlbl_CheckItem.Text = g_CheckItemProperties.Unch";
_xlbl_checkitem.setText(BA.ObjectToCharSequence(_g_checkitemproperties.UncheckIcon /*String*/ ));
 };
 //BA.debugLineNum = 1148;BA.debugLine="Dim xpnl_Seperator As B4XView = xui.CreatePanel(\"";
_xpnl_seperator = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_seperator = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1149;BA.debugLine="xpnl_Seperator.Tag = \"xpnl_Seperator\"";
_xpnl_seperator.setTag((Object)("xpnl_Seperator"));
 //BA.debugLineNum = 1150;BA.debugLine="xpnl_Seperator.Color = SeperatorColor";
_xpnl_seperator.setColor(_seperatorcolor);
 //BA.debugLineNum = 1152;BA.debugLine="xpnl_ItemBackground.AddView(xpnl_ItemText,m_TextG";
_xpnl_itembackground.AddView((android.view.View)(_xpnl_itemtext.getObject()),(int) (_m_textgap),(int) (0),(int) (_xpnl_itembackground.getWidth()-_checkitemwidth-_m_textgap*3),_xpnl_itembackground.getHeight());
 //BA.debugLineNum = 1153;BA.debugLine="xpnl_ItemBackground.AddView(xlbl_CheckItem,xpnl_I";
_xpnl_itembackground.AddView((android.view.View)(_xlbl_checkitem.getObject()),(int) (_xpnl_itembackground.getWidth()-_checkitemwidth-_m_textgap),(int) (0),(int) (_checkitemwidth),_xpnl_itembackground.getHeight());
 //BA.debugLineNum = 1155;BA.debugLine="Dim xiv_Icon As B4XView = CreateImageView(\"\")";
_xiv_icon = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xiv_icon = _createimageview("");
 //BA.debugLineNum = 1156;BA.debugLine="If Icon.IsInitialized Then";
if (_icon.IsInitialized()) { 
 //BA.debugLineNum = 1157;BA.debugLine="xpnl_ItemBackground.AddView(xiv_Icon,m_TextGap +";
_xpnl_itembackground.AddView((android.view.View)(_xiv_icon.getObject()),(int) (_m_textgap+(double)(BA.ObjectToNumber((((_m_selectioniconalignment).equals(_getselectioniconalignment_left())) ? ((Object)(_checkitemwidth+_m_textgap)) : ((Object)(0)))))),(int) ((_xpnl_background.getHeight())/(double)2-((_xpnl_background.getHeight())/(double)2)/(double)2),(int) ((_xpnl_background.getHeight())/(double)2),(int) ((_xpnl_background.getHeight())/(double)2));
 //BA.debugLineNum = 1158;BA.debugLine="xpnl_ItemText.Left = xiv_Icon.Left + xiv_Icon.Wi";
_xpnl_itemtext.setLeft((int) (_xiv_icon.getLeft()+_xiv_icon.getWidth()+_m_textgap));
 //BA.debugLineNum = 1159;BA.debugLine="xpnl_ItemText.Width = xpnl_ItemBackground.Width";
_xpnl_itemtext.setWidth((int) (_xpnl_itembackground.getWidth()-_xiv_icon.getLeft()-_xiv_icon.getWidth()-(double)(BA.ObjectToNumber((((_m_selectioniconalignment).equals(_getselectioniconalignment_right())) ? ((Object)(_xpnl_itembackground.getWidth()-_xlbl_checkitem.getLeft())) : ((Object)(0)))))-_m_textgap*2));
 //BA.debugLineNum = 1160;BA.debugLine="xiv_Icon.SetBitmap(Icon)";
_xiv_icon.SetBitmap((android.graphics.Bitmap)(_icon.getObject()));
 };
 //BA.debugLineNum = 1163;BA.debugLine="xpnl_Seperator.Visible = m_ShowSeperators And Cur";
_xpnl_seperator.setVisible(_m_showseperators && _currentindex>0);
 //BA.debugLineNum = 1165;BA.debugLine="If CurrentIndex = 0 Or CurrentIndex = (xclv.Size";
if (_currentindex==0 || _currentindex==(_xclv._getsize()-1)) { 
 //BA.debugLineNum = 1166;BA.debugLine="xpnl_ItemBackground.SetColorAndBorder(xpnl_ItemB";
_xpnl_itembackground.SetColorAndBorder(_xpnl_itembackground.getColor(),(int) (0),(int) (0),(int) (_m_cornerradius));
 //BA.debugLineNum = 1167;BA.debugLine="SetPanelCornerRadius(xpnl_ItemBackground,m_Corne";
_setpanelcornerradius(_xpnl_itembackground,_m_cornerradius,BA.ObjectToBoolean(((_currentindex==0) ? ((Object)(__c.True)) : ((Object)(__c.False)))),BA.ObjectToBoolean(((_currentindex==0) ? ((Object)(__c.True)) : ((Object)(__c.False)))),BA.ObjectToBoolean(((_currentindex==(_xclv._getsize()-1)) ? ((Object)(__c.True)) : ((Object)(__c.False)))),BA.ObjectToBoolean(((_currentindex==(_xclv._getsize()-1)) ? ((Object)(__c.True)) : ((Object)(__c.False)))));
 };
 //BA.debugLineNum = 1172;BA.debugLine="Dim xlbl_CollapsButton As B4XView = CreateLabel(\"";
_xlbl_collapsbutton = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xlbl_collapsbutton = _createlabel("xlbl_CollapsButton");
 //BA.debugLineNum = 1173;BA.debugLine="xlbl_CollapsButton.Tag = \"xlbl_CollapsButton\"";
_xlbl_collapsbutton.setTag((Object)("xlbl_CollapsButton"));
 //BA.debugLineNum = 1174;BA.debugLine="xlbl_CollapsButton.Text = Chr(0xF105)";
_xlbl_collapsbutton.setText(BA.ObjectToCharSequence(__c.Chr(((int)0xf105))));
 //BA.debugLineNum = 1175;BA.debugLine="xlbl_CollapsButton.Font = xui.CreateFontAwesome(2";
_xlbl_collapsbutton.setFont(_xui.CreateFontAwesome((float) (22)));
 //BA.debugLineNum = 1176;BA.debugLine="xlbl_CollapsButton.TextColor = IIf(isSelected,Sel";
_xlbl_collapsbutton.setTextColor((int)(BA.ObjectToNumber(((_isselected) ? ((Object)(_selectedtextcolor)) : ((Object)(_textcolor))))));
 //BA.debugLineNum = 1177;BA.debugLine="xlbl_CollapsButton.SetTextAlignment(\"CENTER\",\"CEN";
_xlbl_collapsbutton.SetTextAlignment("CENTER","CENTER");
 //BA.debugLineNum = 1178;BA.debugLine="xpnl_ItemBackground.AddView(xlbl_CollapsButton,m_";
_xpnl_itembackground.AddView((android.view.View)(_xlbl_collapsbutton.getObject()),(int) (_m_textgap),__c.DipToCurrent((int) (0)),(int) (_checkitemwidth),_xpnl_itembackground.getHeight());
 //BA.debugLineNum = 1180;BA.debugLine="If m_SubDataMap.Size > 0 Then";
if (_m_subdatamap._getsize /*int*/ ()>0) { 
 //BA.debugLineNum = 1181;BA.debugLine="xiv_Icon.Left = xlbl_CollapsButton.Left + xlbl_C";
_xiv_icon.setLeft((int) (_xlbl_collapsbutton.getLeft()+_xlbl_collapsbutton.getWidth()+_m_textgap));
 //BA.debugLineNum = 1182;BA.debugLine="xpnl_ItemText.Left = xlbl_CollapsButton.Left + x";
_xpnl_itemtext.setLeft((int) (_xlbl_collapsbutton.getLeft()+_xlbl_collapsbutton.getWidth()+_m_textgap+(double)(BA.ObjectToNumber(((_icon.IsInitialized()) ? ((Object)(_xiv_icon.getWidth()+_m_textgap)) : ((Object)(0)))))));
 //BA.debugLineNum = 1183;BA.debugLine="xpnl_ItemText.Width = xpnl_ItemBackground.Width";
_xpnl_itemtext.setWidth((int) (_xpnl_itembackground.getWidth()-_xpnl_itemtext.getLeft()-_xlbl_checkitem.getWidth()-_m_textgap*2));
 };
 //BA.debugLineNum = 1186;BA.debugLine="If m_isInSearchMode And Item Is AS_SelectionList_";
if (_m_isinsearchmode && _item instanceof b4a.ldm.as_selectionlist._as_selectionlist_item) { 
 //BA.debugLineNum = 1188;BA.debugLine="Dim SearchValueFound As Boolean = False";
_searchvaluefound = __c.False;
 //BA.debugLineNum = 1190;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Item)";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ (_item)));
 //BA.debugLineNum = 1191;BA.debugLine="If lstSubItems.IsInitialized Then";
if (_lstsubitems.IsInitialized()) { 
 //BA.debugLineNum = 1192;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
{
final anywheresoftware.b4a.BA.IterableList group96 = _lstsubitems;
final int groupLen96 = group96.getSize()
;int index96 = 0;
;
for (; index96 < groupLen96;index96++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group96.Get(index96));
 //BA.debugLineNum = 1193;BA.debugLine="If (m_SearchByText <> \"\" And SubItem.Text.ToLo";
if (((_m_searchbytext).equals("") == false && _subitem.Text /*String*/ .toLowerCase().contains(_m_searchbytext.toLowerCase())) || (_m_searchbyobject!= null && (_m_searchbyobject).equals(_subitem.Value /*Object*/ ))) { 
 //BA.debugLineNum = 1194;BA.debugLine="SearchValueFound = True";
_searchvaluefound = __c.True;
 //BA.debugLineNum = 1195;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 };
 //BA.debugLineNum = 1200;BA.debugLine="xlbl_CollapsButton.Visible = SearchValueFound";
_xlbl_collapsbutton.setVisible(_searchvaluefound);
 }else {
 //BA.debugLineNum = 1202;BA.debugLine="xlbl_CollapsButton.Visible = m_SubDataMap.Contai";
_xlbl_collapsbutton.setVisible(_m_subdatamap._containskey /*boolean*/ (_item));
 };
 //BA.debugLineNum = 1205;BA.debugLine="If xclv = xclv_SubItems And m_isSubMenuOpen And x";
if ((_xclv).equals(_xclv_subitems) && _m_issubmenuopen && (_xpnl_rootclvpanelbackground.getTag()).equals(_item)) { 
 //BA.debugLineNum = 1206;BA.debugLine="xlbl_CollapsButton.SetRotationAnimated(0,90)";
_xlbl_collapsbutton.SetRotationAnimated((int) (0),(float) (90));
 };
 //BA.debugLineNum = 1211;BA.debugLine="If Item Is AS_SelectionList_Item And m_SubDataMap";
if (_item instanceof b4a.ldm.as_selectionlist._as_selectionlist_item && _m_subdatamap._containskey /*boolean*/ (_item)) { 
 //BA.debugLineNum = 1213;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Item)";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ (_item)));
 //BA.debugLineNum = 1214;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
{
final anywheresoftware.b4a.BA.IterableList group112 = _lstsubitems;
final int groupLen112 = group112.getSize()
;int index112 = 0;
;
for (; index112 < groupLen112;index112++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group112.Get(index112));
 //BA.debugLineNum = 1216;BA.debugLine="If m_SelectionMap.ContainsKey(SubItem) Then";
if (_m_selectionmap.ContainsKey((Object)(_subitem))) { 
 //BA.debugLineNum = 1217;BA.debugLine="xlbl_CheckItem.TextColor = IIf(isSelected,Sele";
_xlbl_checkitem.setTextColor((int)(BA.ObjectToNumber(((_isselected) ? ((Object)(_selectedtextcolor)) : ((Object)(_textcolor))))));
 //BA.debugLineNum = 1218;BA.debugLine="xlbl_CheckItem.Text = Chr(0xE15B)";
_xlbl_checkitem.setText(BA.ObjectToCharSequence(__c.Chr(((int)0xe15b))));
 };
 }
};
 };
 //BA.debugLineNum = 1225;BA.debugLine="If m_SelectionIconAlignment = getSelectionIconAli";
if ((_m_selectioniconalignment).equals(_getselectioniconalignment_left())) { 
 //BA.debugLineNum = 1227;BA.debugLine="xlbl_CheckItem.Left = m_TextGap";
_xlbl_checkitem.setLeft((int) (_m_textgap));
 //BA.debugLineNum = 1228;BA.debugLine="If Icon.IsInitialized = False Then";
if (_icon.IsInitialized()==__c.False) { 
 //BA.debugLineNum = 1229;BA.debugLine="xpnl_ItemText.Left = xlbl_CheckItem.Left + xlbl";
_xpnl_itemtext.setLeft((int) (_xlbl_checkitem.getLeft()+_xlbl_checkitem.getWidth()+_m_textgap));
 };
 //BA.debugLineNum = 1232;BA.debugLine="If m_SelectionIconAlignment = getSelectionIconAl";
if ((_m_selectioniconalignment).equals(_getselectioniconalignment_left()) && _xlbl_collapsbutton.getVisible()) { 
 //BA.debugLineNum = 1233;BA.debugLine="xlbl_CheckItem.Top = xlbl_CheckItem.Top + IIf(x";
_xlbl_checkitem.setTop((int) (_xlbl_checkitem.getTop()+(double)(BA.ObjectToNumber(((_xui.getIsB4J()) ? ((Object)(__c.DipToCurrent((int) (2)))) : ((Object)(__c.DipToCurrent((int) (1)))))))));
 //BA.debugLineNum = 1235;BA.debugLine="xlbl_CollapsButton.Left = xlbl_CheckItem.Left +";
_xlbl_collapsbutton.setLeft((int) (_xlbl_checkitem.getLeft()+_xlbl_checkitem.getWidth()+_m_textgap));
 //BA.debugLineNum = 1236;BA.debugLine="If Icon.IsInitialized Then xiv_Icon.Left = xlbl";
if (_icon.IsInitialized()) { 
_xiv_icon.setLeft((int) (_xlbl_collapsbutton.getLeft()+_xlbl_collapsbutton.getWidth()+_m_textgap));};
 //BA.debugLineNum = 1237;BA.debugLine="xpnl_ItemText.Left = IIf(Icon.IsInitialized,xiv";
_xpnl_itemtext.setLeft((int)(BA.ObjectToNumber(((_icon.IsInitialized()) ? ((Object)(_xiv_icon.getLeft()+_xiv_icon.getWidth()+_m_textgap)) : ((Object)(_xlbl_collapsbutton.getLeft()+_xlbl_collapsbutton.getWidth()+_m_textgap))))));
 };
 //BA.debugLineNum = 1240;BA.debugLine="xpnl_ItemText.Width = xpnl_ItemBackground.Width";
_xpnl_itemtext.setWidth((int) (_xpnl_itembackground.getWidth()-_xpnl_itemtext.getLeft()-_m_textgap));
 };
 //BA.debugLineNum = 1244;BA.debugLine="If m_SeperatorWidth = getSeperatorWidth_BeginWith";
if ((_m_seperatorwidth).equals(_getseperatorwidth_beginwithtext()) || ((_m_seperatorwidth).equals(_getseperatorwidth_beginwithicon()) && _icon.IsInitialized()==__c.False)) { 
 //BA.debugLineNum = 1245;BA.debugLine="xpnl_Background.AddView(xpnl_Seperator,xpnl_Item";
_xpnl_background.AddView((android.view.View)(_xpnl_seperator.getObject()),(int) (_xpnl_itembackground.getLeft()+_xpnl_itemtext.getLeft()),(int) (0),(int) (_xpnl_itembackground.getWidth()-_xpnl_itemtext.getLeft()),__c.DipToCurrent((int) (1)));
 }else if((_m_seperatorwidth).equals(_getseperatorwidth_beginwithicon()) && _icon.IsInitialized()) { 
 //BA.debugLineNum = 1247;BA.debugLine="xpnl_Background.AddView(xpnl_Seperator,xpnl_Item";
_xpnl_background.AddView((android.view.View)(_xpnl_seperator.getObject()),(int) (_xpnl_itembackground.getLeft()+_xiv_icon.getLeft()),(int) (0),(int) (_xpnl_itembackground.getWidth()-_xiv_icon.getLeft()),__c.DipToCurrent((int) (1)));
 }else if((_m_seperatorwidth).equals(_getseperatorwidth_fullwidth())) { 
 //BA.debugLineNum = 1249;BA.debugLine="xpnl_Background.AddView(xpnl_Seperator,xpnl_Item";
_xpnl_background.AddView((android.view.View)(_xpnl_seperator.getObject()),_xpnl_itembackground.getLeft(),(int) (0),_xpnl_itembackground.getWidth(),__c.DipToCurrent((int) (1)));
 };
 //BA.debugLineNum = 1252;BA.debugLine="xbblbl_ItemText.Text = GenerateText(Text,IIf(isSe";
_xbblbl_itemtext._settext /*String*/ (_generatetext(_text,(int)(BA.ObjectToNumber(((_isselected) ? ((Object)(_selectedtextcolor)) : ((Object)(_textcolor)))))));
 //BA.debugLineNum = 1253;BA.debugLine="UpdateBBLabelHeight(xbblbl_ItemText)";
_updatebblabelheight(_xbblbl_itemtext);
 //BA.debugLineNum = 1254;BA.debugLine="xbblbl_ItemText.DisableResizeEvent = True";
_xbblbl_itemtext._disableresizeevent /*boolean*/  = __c.True;
 //BA.debugLineNum = 1255;BA.debugLine="xbblbl_ItemText.ForegroundImageView.Left = 0dip '";
_xbblbl_itemtext._foregroundimageview /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setLeft(__c.DipToCurrent((int) (0)));
 //BA.debugLineNum = 1264;BA.debugLine="Dim Views As AS_SelectionList_CustomDrawItemViews";
_views = new b4a.ldm.as_selectionlist._as_selectionlist_customdrawitemviews();
 //BA.debugLineNum = 1265;BA.debugLine="Views.Initialize";
_views.Initialize();
 //BA.debugLineNum = 1266;BA.debugLine="Views.BackgroundPanel = xpnl_Background";
_views.BackgroundPanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/  = _xpnl_background;
 //BA.debugLineNum = 1267;BA.debugLine="Views.ItemBackgroundPanel = xpnl_ItemBackground";
_views.ItemBackgroundPanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/  = _xpnl_itembackground;
 //BA.debugLineNum = 1268;BA.debugLine="Views.ItemTextLabel = xbblbl_ItemText";
_views.ItemTextLabel /*b4a.ldm.bblabel*/  = _xbblbl_itemtext;
 //BA.debugLineNum = 1269;BA.debugLine="Views.CheckIconLabel = xlbl_CheckItem";
_views.CheckIconLabel /*anywheresoftware.b4a.objects.B4XViewWrapper*/  = _xlbl_checkitem;
 //BA.debugLineNum = 1270;BA.debugLine="Views.SeperatorPanel = xpnl_Seperator";
_views.SeperatorPanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/  = _xpnl_seperator;
 //BA.debugLineNum = 1271;BA.debugLine="Views.IconImageView = xiv_Icon";
_views.IconImageView /*anywheresoftware.b4a.objects.B4XViewWrapper*/  = _xiv_icon;
 //BA.debugLineNum = 1272;BA.debugLine="Views.CollapsIconLabel = xlbl_CollapsButton";
_views.CollapsIconLabel /*anywheresoftware.b4a.objects.B4XViewWrapper*/  = _xlbl_collapsbutton;
 //BA.debugLineNum = 1274;BA.debugLine="CustomDrawItem(Item,Views)";
_customdrawitem(_item,_views);
 //BA.debugLineNum = 1276;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 104;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 106;BA.debugLine="Type AS_SelectionList_Item(Text As String,Icon As";
;
 //BA.debugLineNum = 107;BA.debugLine="Type AS_SelectionList_ItemProperties(BackgroundCo";
;
 //BA.debugLineNum = 108;BA.debugLine="Type AS_SelectionList_SelectedItemProperties(Back";
;
 //BA.debugLineNum = 110;BA.debugLine="Type AS_SelectionList_SubItem(RootItem As AS_Sele";
;
 //BA.debugLineNum = 111;BA.debugLine="Type AS_SelectionList_SubItemProperties(Backgroun";
;
 //BA.debugLineNum = 112;BA.debugLine="Type AS_SelectionList_SelectedSubItemProperties(B";
;
 //BA.debugLineNum = 114;BA.debugLine="Type AS_SelectionList_CheckItemProperties(Uncheck";
;
 //BA.debugLineNum = 115;BA.debugLine="Type AS_SelectionList_CustomDrawItemViews(Backgro";
;
 //BA.debugLineNum = 117;BA.debugLine="Private mEventName As String 'ignore";
_meventname = "";
 //BA.debugLineNum = 118;BA.debugLine="Private mCallBack As Object 'ignore";
_mcallback = new Object();
 //BA.debugLineNum = 119;BA.debugLine="Public mBase As B4XView";
_mbase = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 120;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 121;BA.debugLine="Public Tag As Object";
_tag = new Object();
 //BA.debugLineNum = 122;BA.debugLine="Private m_DataMap As B4XOrderedMap";
_m_datamap = new b4a.ldm.b4xorderedmap();
 //BA.debugLineNum = 123;BA.debugLine="Private m_SubDataMap As B4XOrderedMap";
_m_subdatamap = new b4a.ldm.b4xorderedmap();
 //BA.debugLineNum = 124;BA.debugLine="Private m_OldWidth As Double";
_m_oldwidth = 0;
 //BA.debugLineNum = 126;BA.debugLine="Private g_ItemProperties As AS_SelectionList_Item";
_g_itemproperties = new b4a.ldm.as_selectionlist._as_selectionlist_itemproperties();
 //BA.debugLineNum = 127;BA.debugLine="Private g_SubItemProperties As AS_SelectionList_S";
_g_subitemproperties = new b4a.ldm.as_selectionlist._as_selectionlist_subitemproperties();
 //BA.debugLineNum = 128;BA.debugLine="Private g_SelectedItemProperties As AS_SelectionL";
_g_selecteditemproperties = new b4a.ldm.as_selectionlist._as_selectionlist_selecteditemproperties();
 //BA.debugLineNum = 129;BA.debugLine="Private g_SelectedSubItemPropertiess As AS_Select";
_g_selectedsubitempropertiess = new b4a.ldm.as_selectionlist._as_selectionlist_selectedsubitemproperties();
 //BA.debugLineNum = 130;BA.debugLine="Private g_CheckItemProperties As AS_SelectionList";
_g_checkitemproperties = new b4a.ldm.as_selectionlist._as_selectionlist_checkitemproperties();
 //BA.debugLineNum = 132;BA.debugLine="Private xclv_Main As CustomListView";
_xclv_main = new b4a.example3.customlistview();
 //BA.debugLineNum = 133;BA.debugLine="Private m_SelectionMap As Map";
_m_selectionmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 135;BA.debugLine="Private m_CornerRadius As Float = 10dip";
_m_cornerradius = (float) (__c.DipToCurrent((int) (10)));
 //BA.debugLineNum = 136;BA.debugLine="Private m_SideGap As Float = 10dip";
_m_sidegap = (float) (__c.DipToCurrent((int) (10)));
 //BA.debugLineNum = 137;BA.debugLine="Private m_SelectionMode As String";
_m_selectionmode = "";
 //BA.debugLineNum = 138;BA.debugLine="Private m_RootItemClickBehavior As String";
_m_rootitemclickbehavior = "";
 //BA.debugLineNum = 139;BA.debugLine="Private m_CanDeselect As Boolean";
_m_candeselect = false;
 //BA.debugLineNum = 140;BA.debugLine="Private m_BackgroundColor As Int";
_m_backgroundcolor = 0;
 //BA.debugLineNum = 141;BA.debugLine="Private m_ThemeChangeTransition As String";
_m_themechangetransition = "";
 //BA.debugLineNum = 142;BA.debugLine="Private m_ShowSeperators As Boolean";
_m_showseperators = false;
 //BA.debugLineNum = 143;BA.debugLine="Private m_SeperatorWidth As String";
_m_seperatorwidth = "";
 //BA.debugLineNum = 144;BA.debugLine="Private m_MaxSelectionCount As Int = 0";
_m_maxselectioncount = (int) (0);
 //BA.debugLineNum = 145;BA.debugLine="Private m_HapticFeedback As Boolean";
_m_hapticfeedback = false;
 //BA.debugLineNum = 146;BA.debugLine="Private m_isSubMenuOpen As Boolean = False";
_m_issubmenuopen = __c.False;
 //BA.debugLineNum = 147;BA.debugLine="Private m_isInSearchMode As Boolean = False";
_m_isinsearchmode = __c.False;
 //BA.debugLineNum = 148;BA.debugLine="Private m_SearchByText As String = \"\"";
_m_searchbytext = "";
 //BA.debugLineNum = 149;BA.debugLine="Private m_SearchByObject As Object = Null";
_m_searchbyobject = __c.Null;
 //BA.debugLineNum = 150;BA.debugLine="Private m_SelectionIconAlignment As String";
_m_selectioniconalignment = "";
 //BA.debugLineNum = 151;BA.debugLine="Private m_TextGap As Float = 5dip";
_m_textgap = (float) (__c.DipToCurrent((int) (5)));
 //BA.debugLineNum = 152;BA.debugLine="Private m_SearchTextHighlightedColor As Int";
_m_searchtexthighlightedcolor = 0;
 //BA.debugLineNum = 155;BA.debugLine="Private xpnl_SubItemBackground As B4XView";
_xpnl_subitembackground = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 156;BA.debugLine="Private xpnl_SubItemListBase As B4XView";
_xpnl_subitemlistbase = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 157;BA.debugLine="Private xclv_SubItems As CustomListView";
_xclv_subitems = new b4a.example3.customlistview();
 //BA.debugLineNum = 158;BA.debugLine="Private xlbl_RootCollapsButton As B4XView";
_xlbl_rootcollapsbutton = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 159;BA.debugLine="Private xpnl_RootClvPanelBackground As B4XView";
_xpnl_rootclvpanelbackground = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 160;BA.debugLine="Private xpnl_RootItemBackground As B4XView";
_xpnl_rootitembackground = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 161;BA.debugLine="Private xlbl_RootCheckItem As B4XView";
_xlbl_rootcheckitem = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 165;BA.debugLine="Private m_EmptyListTextVisibility As Boolean = Tr";
_m_emptylisttextvisibility = __c.True;
 //BA.debugLineNum = 166;BA.debugLine="Private xlbl_EmptyListText As B4XView";
_xlbl_emptylisttext = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 167;BA.debugLine="Private m_EmptyListText As String = \"Nothing here";
_m_emptylisttext = "Nothing here yet";
 //BA.debugLineNum = 168;BA.debugLine="Private m_EmptySearchListText As String = \"No ite";
_m_emptysearchlisttext = "No items found";
 //BA.debugLineNum = 171;BA.debugLine="Private m_TextEngine As BCTextEngine";
_m_textengine = new b4a.ldm.bctextengine();
 //BA.debugLineNum = 173;BA.debugLine="Private xiv_RefreshImage As B4XView";
_xiv_refreshimage = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 175;BA.debugLine="Type AS_SelectionList_Theme(BackgroundColor As In";
;
 //BA.debugLineNum = 177;BA.debugLine="End Sub";
return "";
}
public String  _clear() throws Exception{
 //BA.debugLineNum = 456;BA.debugLine="Public Sub Clear";
 //BA.debugLineNum = 457;BA.debugLine="xclv_Main.Clear";
_xclv_main._clear();
 //BA.debugLineNum = 458;BA.debugLine="xclv_SubItems.Clear";
_xclv_subitems._clear();
 //BA.debugLineNum = 459;BA.debugLine="m_DataMap.Clear";
_m_datamap._clear /*String*/ ();
 //BA.debugLineNum = 461;BA.debugLine="xlbl_EmptyListText.Text = m_EmptyListText";
_xlbl_emptylisttext.setText(BA.ObjectToCharSequence(_m_emptylisttext));
 //BA.debugLineNum = 462;BA.debugLine="xlbl_EmptyListText.Visible = True And m_EmptyList";
_xlbl_emptylisttext.setVisible(__c.True && _m_emptylisttextvisibility);
 //BA.debugLineNum = 463;BA.debugLine="End Sub";
return "";
}
public String  _clearlistintern(b4a.example3.customlistview _xclv,boolean _skipsubmenuitem) throws Exception{
int _i = 0;
 //BA.debugLineNum = 994;BA.debugLine="Private Sub ClearListIntern(xclv As CustomListView";
 //BA.debugLineNum = 995;BA.debugLine="For i = 0 To xclv.Size -1";
{
final int step1 = 1;
final int limit1 = (int) (_xclv._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit1 ;_i = _i + step1 ) {
 //BA.debugLineNum = 997;BA.debugLine="If SkipSubMenuItem And xpnl_RootClvPanelBackgrou";
if (_skipsubmenuitem && _xpnl_rootclvpanelbackground.IsInitialized() && (_xclv._getvalue(_i)).equals(_xpnl_rootclvpanelbackground.getTag())) { 
if (true) continue;};
 //BA.debugLineNum = 999;BA.debugLine="xclv.GetPanel(i).RemoveAllViews";
_xclv._getpanel(_i).RemoveAllViews();
 }
};
 //BA.debugLineNum = 1001;BA.debugLine="xclv.Refresh";
_xclv._refresh();
 //BA.debugLineNum = 1002;BA.debugLine="End Sub";
return "";
}
public String  _clearsearch() throws Exception{
 //BA.debugLineNum = 592;BA.debugLine="Public Sub ClearSearch";
 //BA.debugLineNum = 593;BA.debugLine="m_SearchByText = \"\"";
_m_searchbytext = "";
 //BA.debugLineNum = 594;BA.debugLine="m_SearchByObject = Null";
_m_searchbyobject = __c.Null;
 //BA.debugLineNum = 595;BA.debugLine="m_isInSearchMode = False";
_m_isinsearchmode = __c.False;
 //BA.debugLineNum = 596;BA.debugLine="RebuildList";
_rebuildlist();
 //BA.debugLineNum = 597;BA.debugLine="End Sub";
return "";
}
public void  _clearselections() throws Exception{
ResumableSub_ClearSelections rsub = new ResumableSub_ClearSelections(this);
rsub.resume(ba, null);
}
public static class ResumableSub_ClearSelections extends BA.ResumableSub {
public ResumableSub_ClearSelections(b4a.ldm.as_selectionlist parent) {
this.parent = parent;
}
b4a.ldm.as_selectionlist parent;
Object _k = null;
anywheresoftware.b4a.BA.IterableList group4;
int index4;
int groupLen4;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 600;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 601;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 602;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 5;
return;
case 5:
//C
this.state = 1;
;
 //BA.debugLineNum = 604;BA.debugLine="For Each k As Object In m_SelectionMap.Keys";
if (true) break;

case 1:
//for
this.state = 4;
group4 = parent._m_selectionmap.Keys();
index4 = 0;
groupLen4 = group4.getSize();
this.state = 6;
if (true) break;

case 6:
//C
this.state = 4;
if (index4 < groupLen4) {
this.state = 3;
_k = group4.Get(index4);}
if (true) break;

case 7:
//C
this.state = 6;
index4++;
if (true) break;

case 3:
//C
this.state = 7;
 //BA.debugLineNum = 605;BA.debugLine="SelectionItemChanged(k,False)";
parent._selectionitemchanged(_k,parent.__c.False);
 if (true) break;
if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 608;BA.debugLine="m_SelectionMap.Clear";
parent._m_selectionmap.Clear();
 //BA.debugLineNum = 609;BA.debugLine="ClearListIntern(xclv_Main,False)";
parent._clearlistintern(parent._xclv_main,parent.__c.False);
 //BA.debugLineNum = 610;BA.debugLine="ClearListIntern(xclv_SubItems,False)";
parent._clearlistintern(parent._xclv_subitems,parent.__c.False);
 //BA.debugLineNum = 611;BA.debugLine="SelectionChanged(Null,False)";
parent._selectionchanged(parent.__c.Null,parent.__c.False);
 //BA.debugLineNum = 613;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 8;
return;
case 8:
//C
this.state = -1;
;
 //BA.debugLineNum = 614;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 //BA.debugLineNum = 616;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _closesubmenu() throws Exception{
ResumableSub_CloseSubMenu rsub = new ResumableSub_CloseSubMenu(this);
rsub.resume(ba, null);
}
public static class ResumableSub_CloseSubMenu extends BA.ResumableSub {
public ResumableSub_CloseSubMenu(b4a.ldm.as_selectionlist parent) {
this.parent = parent;
}
b4a.ldm.as_selectionlist parent;
b4a.ldm.bblabel _xbblbl_itemtext = null;
anywheresoftware.b4a.objects.B4XViewWrapper _v = null;
int _currentindex = 0;
anywheresoftware.b4a.BA.IterableList group10;
int index10;
int groupLen10;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 756;BA.debugLine="If m_isSubMenuOpen = False Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if (parent._m_issubmenuopen==parent.__c.False) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) return ;
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 758;BA.debugLine="If xpnl_SubItemListBase.Top > 0 Then";
if (true) break;

case 7:
//if
this.state = 18;
if (parent._xpnl_subitemlistbase.getTop()>0) { 
this.state = 9;
}else {
this.state = 17;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 759;BA.debugLine="SetLayoutAnimated(xclv_Main.AsView,200,0,xclv_Ma";
parent._setlayoutanimated(parent._xclv_main._asview(),(int) (200),(int) (0),parent._xclv_main._asview().getTop(),(int) (parent._xclv_main._asview().getWidth()+parent.__c.DipToCurrent((int) (5))),parent._xclv_main._asview().getHeight());
 //BA.debugLineNum = 760;BA.debugLine="If m_SelectionIconAlignment = getSelectionIconAl";
if (true) break;

case 10:
//if
this.state = 15;
if ((parent._m_selectioniconalignment).equals(parent._getselectioniconalignment_right())) { 
this.state = 12;
;}if (true) break;

case 12:
//C
this.state = 15;
parent._setlayoutanimated(parent._xlbl_rootcheckitem,(int) (200),(int) (parent._xpnl_subitemlistbase.getWidth()-parent._m_textgap*2-parent._xlbl_rootcheckitem.getWidth()),parent._xlbl_rootcheckitem.getTop(),parent._xlbl_rootcheckitem.getWidth(),parent._xlbl_rootcheckitem.getHeight());
if (true) break;

case 15:
//C
this.state = 18;
;
 //BA.debugLineNum = 761;BA.debugLine="SetLayoutAnimated(xpnl_SubItemListBase,200,xpnl_";
parent._setlayoutanimated(parent._xpnl_subitemlistbase,(int) (200),parent._xpnl_subitemlistbase.getLeft(),(int) (parent._xpnl_subitemlistbase.getTop()+parent.__c.DipToCurrent((int) (10))),(int) (parent._xpnl_subitemlistbase.getWidth()-parent.__c.DipToCurrent((int) (5))),(int) (parent._g_itemproperties.Height /*float*/ ));
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 763;BA.debugLine="SetLayoutAnimated(xpnl_SubItemListBase,200,xpnl_";
parent._setlayoutanimated(parent._xpnl_subitemlistbase,(int) (200),parent._xpnl_subitemlistbase.getLeft(),parent._xpnl_subitemlistbase.getTop(),parent._xpnl_subitemlistbase.getWidth(),(int) (parent._g_itemproperties.Height /*float*/ ));
 if (true) break;

case 18:
//C
this.state = 19;
;
 //BA.debugLineNum = 766;BA.debugLine="Dim xbblbl_ItemText As BBLabel";
_xbblbl_itemtext = new b4a.ldm.bblabel();
 //BA.debugLineNum = 768;BA.debugLine="For Each v As B4XView In xpnl_RootItemBackground.";
if (true) break;

case 19:
//for
this.state = 26;
_v = new anywheresoftware.b4a.objects.B4XViewWrapper();
group10 = parent._xpnl_rootitembackground.GetAllViewsRecursive();
index10 = 0;
groupLen10 = group10.getSize();
this.state = 40;
if (true) break;

case 40:
//C
this.state = 26;
if (index10 < groupLen10) {
this.state = 21;
_v = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(group10.Get(index10)));}
if (true) break;

case 41:
//C
this.state = 40;
index10++;
if (true) break;

case 21:
//C
this.state = 22;
 //BA.debugLineNum = 769;BA.debugLine="If v.Tag Is BBLabel And v.Tag.As(BBLabel).Tag =";
if (true) break;

case 22:
//if
this.state = 25;
if (_v.getTag() instanceof b4a.ldm.bblabel && (((b4a.ldm.bblabel)(_v.getTag()))._tag /*Object*/ ).equals((Object)("xbblbl_ItemText"))) { 
this.state = 24;
}if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 770;BA.debugLine="xbblbl_ItemText = v.Tag";
_xbblbl_itemtext = (b4a.ldm.bblabel)(_v.getTag());
 if (true) break;

case 25:
//C
this.state = 41;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 774;BA.debugLine="If m_SelectionIconAlignment = getSelectionIconAli";

case 26:
//if
this.state = 31;
if ((parent._m_selectioniconalignment).equals(parent._getselectioniconalignment_left())) { 
this.state = 28;
}else {
this.state = 30;
}if (true) break;

case 28:
//C
this.state = 31;
 //BA.debugLineNum = 775;BA.debugLine="xbblbl_ItemText.mBase.Width = xpnl_RootItemBackg";
_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setWidth((int) (parent._xpnl_rootitembackground.getWidth()-_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getLeft()-parent._m_textgap*2));
 if (true) break;

case 30:
//C
this.state = 31;
 //BA.debugLineNum = 777;BA.debugLine="xbblbl_ItemText.mBase.Width = xpnl_RootItemBackg";
_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setWidth((int) (parent._xpnl_rootitembackground.getWidth()-_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getLeft()-parent._m_textgap*2-parent._xlbl_rootcheckitem.getWidth()-parent._m_textgap));
 if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 780;BA.debugLine="xlbl_RootCollapsButton.SetRotationAnimated(200,0)";
parent._xlbl_rootcollapsbutton.SetRotationAnimated((int) (200),(float) (0));
 //BA.debugLineNum = 781;BA.debugLine="xpnl_SubItemBackground.SetColorAnimated(200,xpnl_";
parent._xpnl_subitembackground.SetColorAnimated((int) (200),parent._xpnl_subitembackground.getColor(),parent._xui.Color_Transparent);
 //BA.debugLineNum = 782;BA.debugLine="Sleep(200)";
parent.__c.Sleep(ba,this,(int) (200));
this.state = 42;
return;
case 42:
//C
this.state = 32;
;
 //BA.debugLineNum = 783;BA.debugLine="xpnl_SubItemBackground.Visible = False";
parent._xpnl_subitembackground.setVisible(parent.__c.False);
 //BA.debugLineNum = 785;BA.debugLine="xpnl_RootItemBackground.RemoveViewFromParent";
parent._xpnl_rootitembackground.RemoveViewFromParent();
 //BA.debugLineNum = 786;BA.debugLine="xpnl_RootClvPanelBackground.AddView(xpnl_RootItem";
parent._xpnl_rootclvpanelbackground.AddView((android.view.View)(parent._xpnl_rootitembackground.getObject()),(int) (parent._m_sidegap),(int) (0),(int) (parent._mbase.getWidth()-parent._m_sidegap*2),parent._xpnl_rootitembackground.getHeight());
 //BA.debugLineNum = 787;BA.debugLine="xpnl_RootItemBackground.SendToBack";
parent._xpnl_rootitembackground.SendToBack();
 //BA.debugLineNum = 788;BA.debugLine="xclv_SubItems.Clear";
parent._xclv_subitems._clear();
 //BA.debugLineNum = 789;BA.debugLine="m_isSubMenuOpen = False";
parent._m_issubmenuopen = parent.__c.False;
 //BA.debugLineNum = 791;BA.debugLine="If xclv_Main.Size > 0 Then";
if (true) break;

case 32:
//if
this.state = 39;
if (parent._xclv_main._getsize()>0) { 
this.state = 34;
}if (true) break;

case 34:
//C
this.state = 35;
 //BA.debugLineNum = 792;BA.debugLine="Dim CurrentIndex As Int = xclv_Main.GetItemFromV";
_currentindex = parent._xclv_main._getitemfromview(parent._xpnl_rootclvpanelbackground);
 //BA.debugLineNum = 793;BA.debugLine="If CurrentIndex = 0 Or CurrentIndex = (xclv_Main";
if (true) break;

case 35:
//if
this.state = 38;
if (_currentindex==0 || _currentindex==(parent._xclv_main._getsize()-1)) { 
this.state = 37;
}if (true) break;

case 37:
//C
this.state = 38;
 //BA.debugLineNum = 794;BA.debugLine="xpnl_RootItemBackground.SetColorAndBorder(xpnl_";
parent._xpnl_rootitembackground.SetColorAndBorder(parent._xpnl_rootitembackground.getColor(),(int) (0),(int) (0),(int) (parent._m_cornerradius));
 //BA.debugLineNum = 795;BA.debugLine="SetPanelCornerRadius(xpnl_RootItemBackground,m_";
parent._setpanelcornerradius(parent._xpnl_rootitembackground,parent._m_cornerradius,BA.ObjectToBoolean(((_currentindex==0) ? ((Object)(parent.__c.True)) : ((Object)(parent.__c.False)))),BA.ObjectToBoolean(((_currentindex==0) ? ((Object)(parent.__c.True)) : ((Object)(parent.__c.False)))),BA.ObjectToBoolean(((_currentindex==(parent._xclv_main._getsize()-1)) ? ((Object)(parent.__c.True)) : ((Object)(parent.__c.False)))),BA.ObjectToBoolean(((_currentindex==(parent._xclv_main._getsize()-1)) ? ((Object)(parent.__c.True)) : ((Object)(parent.__c.False)))));
 if (true) break;

case 38:
//C
this.state = 39;
;
 if (true) break;

case 39:
//C
this.state = -1;
;
 //BA.debugLineNum = 799;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _colortohex(int _clr) throws Exception{
anywheresoftware.b4a.agraham.byteconverter.ByteConverter _bc = null;
String _hex = "";
 //BA.debugLineNum = 1656;BA.debugLine="Private Sub ColorToHex(clr As Int) As String";
 //BA.debugLineNum = 1657;BA.debugLine="Dim bc As ByteConverter";
_bc = new anywheresoftware.b4a.agraham.byteconverter.ByteConverter();
 //BA.debugLineNum = 1658;BA.debugLine="Dim Hex As String = bc.HexFromBytes(bc.IntsToByte";
_hex = _bc.HexFromBytes(_bc.IntsToBytes(new int[]{_clr}));
 //BA.debugLineNum = 1659;BA.debugLine="If Hex.Length > 6 Then Hex = Hex.SubString(Hex.Le";
if (_hex.length()>6) { 
_hex = _hex.substring((int) (_hex.length()-6));};
 //BA.debugLineNum = 1660;BA.debugLine="Return Hex";
if (true) return _hex;
 //BA.debugLineNum = 1661;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createimageview(String _eventname) throws Exception{
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
 //BA.debugLineNum = 1701;BA.debugLine="Private Sub CreateImageView(EventName As String) A";
 //BA.debugLineNum = 1702;BA.debugLine="Dim iv As ImageView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 1703;BA.debugLine="iv.Initialize(EventName)";
_iv.Initialize(ba,_eventname);
 //BA.debugLineNum = 1704;BA.debugLine="Return iv";
if (true) return (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iv.getObject()));
 //BA.debugLineNum = 1705;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createlabel(String _eventname) throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _lbl = null;
 //BA.debugLineNum = 1695;BA.debugLine="Private Sub CreateLabel(EventName As String) As B4";
 //BA.debugLineNum = 1696;BA.debugLine="Dim lbl As Label";
_lbl = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 1697;BA.debugLine="lbl.Initialize(EventName)";
_lbl.Initialize(ba,_eventname);
 //BA.debugLineNum = 1698;BA.debugLine="Return lbl";
if (true) return (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_lbl.getObject()));
 //BA.debugLineNum = 1699;BA.debugLine="End Sub";
return null;
}
public String  _createsubitemsbase() throws Exception{
 //BA.debugLineNum = 326;BA.debugLine="Private Sub CreateSubItemsBase";
 //BA.debugLineNum = 327;BA.debugLine="xpnl_SubItemBackground = xui.CreatePanel(\"xpnl_Su";
_xpnl_subitembackground = _xui.CreatePanel(ba,"xpnl_SubItemBackground");
 //BA.debugLineNum = 328;BA.debugLine="xpnl_SubItemBackground.Visible = False";
_xpnl_subitembackground.setVisible(__c.False);
 //BA.debugLineNum = 329;BA.debugLine="xpnl_SubItemBackground.Color = xui.Color_ARGB(100";
_xpnl_subitembackground.setColor(_xui.Color_ARGB((int) (100),(int) (0),(int) (0),(int) (0)));
 //BA.debugLineNum = 330;BA.debugLine="mBase.AddView(xpnl_SubItemBackground,0,0,mBase.Wi";
_mbase.AddView((android.view.View)(_xpnl_subitembackground.getObject()),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 332;BA.debugLine="xpnl_SubItemListBase = xui.CreatePanel(\"\")";
_xpnl_subitemlistbase = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 333;BA.debugLine="xpnl_SubItemBackground.AddView(xpnl_SubItemListBa";
_xpnl_subitembackground.AddView((android.view.View)(_xpnl_subitemlistbase.getObject()),(int) (_m_sidegap),(int) (0),(int) (_xpnl_subitembackground.getWidth()-_m_sidegap*2),_xpnl_subitembackground.getHeight());
 //BA.debugLineNum = 334;BA.debugLine="xclv_SubItems = ini_xclv(\"xclv_Main\",xpnl_SubItem";
_xclv_subitems = _ini_xclv("xclv_Main",_xpnl_subitemlistbase,_xui.getIsB4J());
 //BA.debugLineNum = 335;BA.debugLine="End Sub";
return "";
}
public String  _createviewpercode(anywheresoftware.b4a.objects.B4XViewWrapper _parent,float _left,float _top,float _width,float _height) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_viewbase = null;
 //BA.debugLineNum = 274;BA.debugLine="Public Sub CreateViewPerCode(Parent As B4XView,Lef";
 //BA.debugLineNum = 276;BA.debugLine="Dim xpnl_ViewBase As B4XView = xui.CreatePanel(\"\"";
_xpnl_viewbase = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_viewbase = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 277;BA.debugLine="Parent.AddView(xpnl_ViewBase,Left,Top,Max(1dip,Wi";
_parent.AddView((android.view.View)(_xpnl_viewbase.getObject()),(int) (_left),(int) (_top),(int) (__c.Max(__c.DipToCurrent((int) (1)),_width)),(int) (__c.Max(__c.DipToCurrent((int) (1)),_height)));
 //BA.debugLineNum = 279;BA.debugLine="DesignerCreateView(xpnl_ViewBase,CreateLabel(\"\"),";
_designercreateview((Object)(_xpnl_viewbase.getObject()),(anywheresoftware.b4a.objects.LabelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.LabelWrapper(), (android.widget.TextView)(_createlabel("").getObject())),__c.createMap(new Object[] {}));
 //BA.debugLineNum = 281;BA.debugLine="End Sub";
return "";
}
public String  _customdrawitem(Object _item,b4a.ldm.as_selectionlist._as_selectionlist_customdrawitemviews _views) throws Exception{
 //BA.debugLineNum = 1585;BA.debugLine="Private Sub CustomDrawItem(Item As Object,Views As";
 //BA.debugLineNum = 1586;BA.debugLine="If xui.SubExists(mCallBack, mEventName & \"_Custom";
if (_xui.SubExists(ba,_mcallback,_meventname+"_CustomDrawItem",(int) (2))) { 
 //BA.debugLineNum = 1587;BA.debugLine="CallSub3(mCallBack, mEventName & \"_CustomDrawIte";
__c.CallSubNew3(ba,_mcallback,_meventname+"_CustomDrawItem",_item,(Object)(_views));
 };
 //BA.debugLineNum = 1589;BA.debugLine="End Sub";
return "";
}
public boolean  _deselectitem(Object _item) throws Exception{
int _index = 0;
int _i = 0;
 //BA.debugLineNum = 659;BA.debugLine="Public Sub DeselectItem(Item As Object) As Boolean";
 //BA.debugLineNum = 660;BA.debugLine="If m_SelectionMap.ContainsKey(Item) Then";
if (_m_selectionmap.ContainsKey(_item)) { 
 //BA.debugLineNum = 662;BA.debugLine="If Item Is AS_SelectionList_Item Then";
if (_item instanceof b4a.ldm.as_selectionlist._as_selectionlist_item) { 
 //BA.debugLineNum = 663;BA.debugLine="Dim Index As Int = -1";
_index = (int) (-1);
 //BA.debugLineNum = 664;BA.debugLine="For i = 0 To xclv_Main.Size -1";
{
final int step4 = 1;
final int limit4 = (int) (_xclv_main._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 665;BA.debugLine="If xclv_Main.GetValue(i) = Item Then";
if ((_xclv_main._getvalue(_i)).equals(_item)) { 
 //BA.debugLineNum = 666;BA.debugLine="Index = i";
_index = _i;
 //BA.debugLineNum = 667;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 671;BA.debugLine="If Index > -1 Then ItemClickIntern(Item,Index,x";
if (_index>-1) { 
_itemclickintern(_item,_index,_xclv_main,__c.True);};
 }else if(_item instanceof b4a.ldm.as_selectionlist._as_selectionlist_subitem) { 
 //BA.debugLineNum = 674;BA.debugLine="Dim Index As Int = -1";
_index = (int) (-1);
 //BA.debugLineNum = 675;BA.debugLine="For i = 0 To xclv_SubItems.Size -1";
{
final int step13 = 1;
final int limit13 = (int) (_xclv_subitems._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit13 ;_i = _i + step13 ) {
 //BA.debugLineNum = 676;BA.debugLine="If xclv_SubItems.GetValue(i) = Item Then";
if ((_xclv_subitems._getvalue(_i)).equals(_item)) { 
 //BA.debugLineNum = 677;BA.debugLine="Index = i";
_index = _i;
 //BA.debugLineNum = 678;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 682;BA.debugLine="If Index > -1 Then ItemClickIntern(Item,Index,x";
if (_index>-1) { 
_itemclickintern(_item,_index,_xclv_subitems,__c.True);};
 };
 //BA.debugLineNum = 686;BA.debugLine="Return True";
if (true) return __c.True;
 };
 //BA.debugLineNum = 688;BA.debugLine="Return False";
if (true) return __c.False;
 //BA.debugLineNum = 689;BA.debugLine="End Sub";
return false;
}
public boolean  _deselectitem2(Object _value) throws Exception{
Object _k = null;
int _index = 0;
int _i = 0;
 //BA.debugLineNum = 692;BA.debugLine="Public Sub DeselectItem2(Value As Object) As Boole";
 //BA.debugLineNum = 693;BA.debugLine="For Each k As Object In m_SelectionMap.Keys";
{
final anywheresoftware.b4a.BA.IterableList group1 = _m_selectionmap.Keys();
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_k = group1.Get(index1);
 //BA.debugLineNum = 694;BA.debugLine="If k Is AS_SelectionList_Item Then";
if (_k instanceof b4a.ldm.as_selectionlist._as_selectionlist_item) { 
 //BA.debugLineNum = 695;BA.debugLine="If k.As(AS_SelectionList_Item).Value = Value Th";
if ((((b4a.ldm.as_selectionlist._as_selectionlist_item)(_k)).Value /*Object*/ ).equals(_value)) { 
 //BA.debugLineNum = 697;BA.debugLine="Dim Index As Int = -1";
_index = (int) (-1);
 //BA.debugLineNum = 698;BA.debugLine="For i = 0 To xclv_Main.Size -1";
{
final int step5 = 1;
final int limit5 = (int) (_xclv_main._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit5 ;_i = _i + step5 ) {
 //BA.debugLineNum = 699;BA.debugLine="If xclv_Main.GetValue(i) = k Then";
if ((_xclv_main._getvalue(_i)).equals(_k)) { 
 //BA.debugLineNum = 700;BA.debugLine="Index = i";
_index = _i;
 //BA.debugLineNum = 701;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 705;BA.debugLine="If Index > -1 Then ItemClickIntern(k,Index,xcl";
if (_index>-1) { 
_itemclickintern(_k,_index,_xclv_main,__c.True);};
 //BA.debugLineNum = 707;BA.debugLine="Return True";
if (true) return __c.True;
 };
 }else if(_k instanceof b4a.ldm.as_selectionlist._as_selectionlist_subitem) { 
 //BA.debugLineNum = 710;BA.debugLine="If k.As(AS_SelectionList_SubItem).Value = Value";
if ((((b4a.ldm.as_selectionlist._as_selectionlist_subitem)(_k)).Value /*Object*/ ).equals(_value)) { 
 //BA.debugLineNum = 712;BA.debugLine="Dim Index As Int = -1";
_index = (int) (-1);
 //BA.debugLineNum = 713;BA.debugLine="For i = 0 To xclv_SubItems.Size -1";
{
final int step17 = 1;
final int limit17 = (int) (_xclv_subitems._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit17 ;_i = _i + step17 ) {
 //BA.debugLineNum = 714;BA.debugLine="If xclv_SubItems.GetValue(i) = k Then";
if ((_xclv_subitems._getvalue(_i)).equals(_k)) { 
 //BA.debugLineNum = 715;BA.debugLine="Index = i";
_index = _i;
 //BA.debugLineNum = 716;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 720;BA.debugLine="If Index > -1 Then ItemClickIntern(k,Index,xcl";
if (_index>-1) { 
_itemclickintern(_k,_index,_xclv_subitems,__c.True);};
 //BA.debugLineNum = 722;BA.debugLine="Return True";
if (true) return __c.True;
 };
 };
 }
};
 //BA.debugLineNum = 726;BA.debugLine="Return False";
if (true) return __c.False;
 //BA.debugLineNum = 727;BA.debugLine="End Sub";
return false;
}
public String  _designercreateview(Object _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_listbackground = null;
 //BA.debugLineNum = 284;BA.debugLine="Public Sub DesignerCreateView (Base As Object, Lbl";
 //BA.debugLineNum = 285;BA.debugLine="mBase = Base";
_mbase = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_base));
 //BA.debugLineNum = 286;BA.debugLine="m_OldWidth = mBase.Width";
_m_oldwidth = _mbase.getWidth();
 //BA.debugLineNum = 287;BA.debugLine="Tag = mBase.Tag";
_tag = _mbase.getTag();
 //BA.debugLineNum = 288;BA.debugLine="mBase.Tag = Me";
_mbase.setTag(this);
 //BA.debugLineNum = 290;BA.debugLine="IniProps(Props)";
_iniprops(_props);
 //BA.debugLineNum = 291;BA.debugLine="mBase.Color = m_BackgroundColor";
_mbase.setColor(_m_backgroundcolor);
 //BA.debugLineNum = 293;BA.debugLine="Dim xpnl_ListBackground As B4XView = xui.CreatePa";
_xpnl_listbackground = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_listbackground = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 294;BA.debugLine="mBase.AddView(xpnl_ListBackground,0,0,mBase.Width";
_mbase.AddView((android.view.View)(_xpnl_listbackground.getObject()),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 295;BA.debugLine="xclv_Main = ini_xclv(\"xclv_Main\",xpnl_ListBackgro";
_xclv_main = _ini_xclv("xclv_Main",_xpnl_listbackground,_xui.getIsB4J());
 //BA.debugLineNum = 297;BA.debugLine="CreateSubItemsBase";
_createsubitemsbase();
 //BA.debugLineNum = 299;BA.debugLine="xiv_RefreshImage = CreateImageView(\"\")";
_xiv_refreshimage = _createimageview("");
 //BA.debugLineNum = 300;BA.debugLine="xiv_RefreshImage.Visible = False";
_xiv_refreshimage.setVisible(__c.False);
 //BA.debugLineNum = 301;BA.debugLine="mBase.AddView(xiv_RefreshImage,0,0,mBase.Width,mB";
_mbase.AddView((android.view.View)(_xiv_refreshimage.getObject()),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 303;BA.debugLine="xlbl_EmptyListText = CreateLabel(\"\")";
_xlbl_emptylisttext = _createlabel("");
 //BA.debugLineNum = 304;BA.debugLine="xlbl_EmptyListText.TextColor = xui.Color_Black";
_xlbl_emptylisttext.setTextColor(_xui.Color_Black);
 //BA.debugLineNum = 305;BA.debugLine="xlbl_EmptyListText.Font = xui.CreateDefaultBoldFo";
_xlbl_emptylisttext.setFont(_xui.CreateDefaultBoldFont((float) (18)));
 //BA.debugLineNum = 306;BA.debugLine="xlbl_EmptyListText.SetTextAlignment(\"CENTER\",\"CEN";
_xlbl_emptylisttext.SetTextAlignment("CENTER","CENTER");
 //BA.debugLineNum = 307;BA.debugLine="xlbl_EmptyListText.Text = m_EmptyListText";
_xlbl_emptylisttext.setText(BA.ObjectToCharSequence(_m_emptylisttext));
 //BA.debugLineNum = 314;BA.debugLine="xlbl_EmptyListText.As(Label).SingleLine = False";
((anywheresoftware.b4a.objects.LabelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.LabelWrapper(), (android.widget.TextView)(_xlbl_emptylisttext.getObject()))).setSingleLine(__c.False);
 //BA.debugLineNum = 316;BA.debugLine="mBase.AddView(xlbl_EmptyListText,mBase.Width/2 -";
_mbase.AddView((android.view.View)(_xlbl_emptylisttext.getObject()),(int) (_mbase.getWidth()/(double)2-__c.DipToCurrent((int) (200))/(double)2),(int) (_mbase.getHeight()/(double)2-__c.DipToCurrent((int) (100))/(double)2),__c.DipToCurrent((int) (200)),__c.DipToCurrent((int) (100)));
 //BA.debugLineNum = 318;BA.debugLine="m_TextEngine.Initialize(mBase)";
_m_textengine._initialize /*String*/ (ba,_mbase);
 //BA.debugLineNum = 321;BA.debugLine="Base_Resize(mBase.Width,mBase.Height)";
_base_resize(_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 324;BA.debugLine="End Sub";
return "";
}
public String  _fillselectionmap(b4a.example3.customlistview _xclv,b4a.ldm.b4xorderedmap _datamap,anywheresoftware.b4a.objects.collections.Map _values) throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
Object _setvalue = null;
int _i = 0;
 //BA.debugLineNum = 1017;BA.debugLine="Private Sub FillSelectionMap(xclv As CustomListVie";
 //BA.debugLineNum = 1020;BA.debugLine="For Each Item As AS_SelectionList_Item In DataMap";
{
final anywheresoftware.b4a.BA.IterableList group1 = _datamap._getkeys /*anywheresoftware.b4a.objects.collections.List*/ ();
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(group1.Get(index1));
 //BA.debugLineNum = 1022;BA.debugLine="If DataMap.Get(Item) Is List Then";
if (_datamap._get /*Object*/ ((Object)(_item)) instanceof java.util.List) { 
 //BA.debugLineNum = 1023;BA.debugLine="Dim lstSubItems As List = DataMap.Get(Item)";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_datamap._get /*Object*/ ((Object)(_item))));
 //BA.debugLineNum = 1025;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
{
final anywheresoftware.b4a.BA.IterableList group4 = _lstsubitems;
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group4.Get(index4));
 //BA.debugLineNum = 1027;BA.debugLine="For Each SetValue As Object In Values.Keys";
{
final anywheresoftware.b4a.BA.IterableList group5 = _values.Keys();
final int groupLen5 = group5.getSize()
;int index5 = 0;
;
for (; index5 < groupLen5;index5++){
_setvalue = group5.Get(index5);
 //BA.debugLineNum = 1028;BA.debugLine="If SetValue.As(String) = SubItem.Value.As(Str";
if (((BA.ObjectToString(_setvalue))).equals((BA.ObjectToString(_subitem.Value /*Object*/ )))) { 
 //BA.debugLineNum = 1029;BA.debugLine="m_SelectionMap.Put(SubItem,\"\")";
_m_selectionmap.Put((Object)(_subitem),(Object)(""));
 };
 }
};
 }
};
 }else {
 //BA.debugLineNum = 1037;BA.debugLine="For Each SetValue As Object In Values.Keys";
{
final anywheresoftware.b4a.BA.IterableList group12 = _values.Keys();
final int groupLen12 = group12.getSize()
;int index12 = 0;
;
for (; index12 < groupLen12;index12++){
_setvalue = group12.Get(index12);
 //BA.debugLineNum = 1038;BA.debugLine="If SetValue.As(String) = Item.Value.As(String)";
if (((BA.ObjectToString(_setvalue))).equals((BA.ObjectToString(_item.Value /*Object*/ )))) { 
 //BA.debugLineNum = 1039;BA.debugLine="m_SelectionMap.Put(Item,\"\")";
_m_selectionmap.Put((Object)(_item),(Object)(""));
 };
 }
};
 };
 }
};
 //BA.debugLineNum = 1047;BA.debugLine="For i = 0 To xclv.Size -1";
{
final int step19 = 1;
final int limit19 = (int) (_xclv._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit19 ;_i = _i + step19 ) {
 //BA.debugLineNum = 1048;BA.debugLine="xclv.GetPanel(i).RemoveAllViews";
_xclv._getpanel(_i).RemoveAllViews();
 }
};
 //BA.debugLineNum = 1050;BA.debugLine="xclv.Refresh";
_xclv._refresh();
 //BA.debugLineNum = 1051;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper  _fonttobitmap(String _text,boolean _ismaterialicons,float _fontsize,int _color) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
anywheresoftware.b4a.objects.B4XCanvas _cvs1 = null;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _fnt = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _r = null;
int _baseline = 0;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _b = null;
 //BA.debugLineNum = 1708;BA.debugLine="Public Sub FontToBitmap (text As String, IsMateria";
 //BA.debugLineNum = 1709;BA.debugLine="Dim xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 1710;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1711;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, 32dip, 32dip)";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),__c.DipToCurrent((int) (32)),__c.DipToCurrent((int) (32)));
 //BA.debugLineNum = 1712;BA.debugLine="Dim cvs1 As B4XCanvas";
_cvs1 = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 1713;BA.debugLine="cvs1.Initialize(p)";
_cvs1.Initialize(_p);
 //BA.debugLineNum = 1714;BA.debugLine="Dim fnt As B4XFont";
_fnt = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
 //BA.debugLineNum = 1715;BA.debugLine="If IsMaterialIcons Then fnt = xui.CreateMaterialI";
if (_ismaterialicons) { 
_fnt = _xui.CreateMaterialIcons(_fontsize);}
else {
_fnt = _xui.CreateFontAwesome(_fontsize);};
 //BA.debugLineNum = 1716;BA.debugLine="Dim r As B4XRect = cvs1.MeasureText(text, fnt)";
_r = _cvs1.MeasureText(_text,_fnt);
 //BA.debugLineNum = 1717;BA.debugLine="Dim BaseLine As Int = cvs1.TargetRect.CenterY - r";
_baseline = (int) (_cvs1.getTargetRect().getCenterY()-_r.getHeight()/(double)2-_r.getTop());
 //BA.debugLineNum = 1718;BA.debugLine="cvs1.DrawText(text, cvs1.TargetRect.CenterX, Base";
_cvs1.DrawText(ba,_text,_cvs1.getTargetRect().getCenterX(),(float) (_baseline),_fnt,_color,BA.getEnumFromString(android.graphics.Paint.Align.class,"CENTER"));
 //BA.debugLineNum = 1719;BA.debugLine="Dim b As B4XBitmap = cvs1.CreateBitmap";
_b = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_b = _cvs1.CreateBitmap();
 //BA.debugLineNum = 1720;BA.debugLine="cvs1.Release";
_cvs1.Release();
 //BA.debugLineNum = 1721;BA.debugLine="Return b";
if (true) return _b;
 //BA.debugLineNum = 1722;BA.debugLine="End Sub";
return null;
}
public String  _generatetext(String _maintext,int _textcolor) throws Exception{
String _maintextlower = "";
String _searchtextlower = "";
int _startindex = 0;
int _endindex = 0;
String _beforetext = "";
String _highlighttext = "";
String _aftertext = "";
String _result = "";
 //BA.debugLineNum = 1298;BA.debugLine="Private Sub GenerateText(MainText As String,TextCo";
 //BA.debugLineNum = 1299;BA.debugLine="If m_SearchByText = \"\" Then Return MainText";
if ((_m_searchbytext).equals("")) { 
if (true) return _maintext;};
 //BA.debugLineNum = 1300;BA.debugLine="Dim MainTextLower As String = MainText.ToLowerCas";
_maintextlower = _maintext.toLowerCase();
 //BA.debugLineNum = 1301;BA.debugLine="Dim SearchTextLower As String = m_SearchByText.To";
_searchtextlower = _m_searchbytext.toLowerCase();
 //BA.debugLineNum = 1304;BA.debugLine="If SearchTextLower = \"\" Or Not(MainTextLower.Cont";
if ((_searchtextlower).equals("") || __c.Not(_maintextlower.contains(_searchtextlower))) { 
 //BA.debugLineNum = 1305;BA.debugLine="Return MainText ' No highlighting if SearchTextL";
if (true) return _maintext;
 };
 //BA.debugLineNum = 1309;BA.debugLine="Dim StartIndex As Int = MainTextLower.IndexOf(Sea";
_startindex = _maintextlower.indexOf(_searchtextlower);
 //BA.debugLineNum = 1310;BA.debugLine="Dim EndIndex As Int = StartIndex + SearchTextLowe";
_endindex = (int) (_startindex+_searchtextlower.length());
 //BA.debugLineNum = 1313;BA.debugLine="Dim BeforeText As String = MainText.SubString2(0,";
_beforetext = _maintext.substring((int) (0),(int) (__c.Min(_maintext.length(),_startindex)));
 //BA.debugLineNum = 1314;BA.debugLine="Dim HighlightText As String = MainText.SubString2";
_highlighttext = _maintext.substring(_startindex,(int) (__c.Min(_maintext.length(),_endindex)));
 //BA.debugLineNum = 1315;BA.debugLine="Dim AfterText As String = MainText.SubString(EndI";
_aftertext = _maintext.substring(_endindex);
 //BA.debugLineNum = 1318;BA.debugLine="Dim Result As String";
_result = "";
 //BA.debugLineNum = 1319;BA.debugLine="Result = $\"[color=#${ColorToHex(TextColor)}]${Bef";
_result = ("[color=#"+__c.SmartStringFormatter("",(Object)(_colortohex(_textcolor)))+"]"+__c.SmartStringFormatter("",(Object)(_beforetext))+"[/color][color=#"+__c.SmartStringFormatter("",(Object)(_colortohex(_m_searchtexthighlightedcolor)))+"]"+__c.SmartStringFormatter("",(Object)(_highlighttext))+"[/color][color=#"+__c.SmartStringFormatter("",(Object)(_colortohex(_textcolor)))+"]"+__c.SmartStringFormatter("",(Object)(_aftertext))+"[/color]");
 //BA.debugLineNum = 1321;BA.debugLine="Return Result";
if (true) return _result;
 //BA.debugLineNum = 1322;BA.debugLine="End Sub";
return "";
}
public int  _getbackgroundcolor() throws Exception{
 //BA.debugLineNum = 949;BA.debugLine="Public Sub getBackgroundColor As Int";
 //BA.debugLineNum = 950;BA.debugLine="Return m_BackgroundColor";
if (true) return _m_backgroundcolor;
 //BA.debugLineNum = 951;BA.debugLine="End Sub";
return 0;
}
public b4a.ldm.as_selectionlist._as_selectionlist_checkitemproperties  _getcheckitemproperties() throws Exception{
 //BA.debugLineNum = 809;BA.debugLine="Public Sub getCheckItemProperties As AS_SelectionL";
 //BA.debugLineNum = 810;BA.debugLine="Return g_CheckItemProperties";
if (true) return _g_checkitemproperties;
 //BA.debugLineNum = 811;BA.debugLine="End Sub";
return null;
}
public float  _getcornerradius() throws Exception{
 //BA.debugLineNum = 876;BA.debugLine="Public Sub getCornerRadius As Float";
 //BA.debugLineNum = 877;BA.debugLine="Return m_CornerRadius";
if (true) return _m_cornerradius;
 //BA.debugLineNum = 878;BA.debugLine="End Sub";
return 0f;
}
public String  _getemptylisttext() throws Exception{
 //BA.debugLineNum = 841;BA.debugLine="Public Sub getEmptyListText As String";
 //BA.debugLineNum = 842;BA.debugLine="Return m_EmptyListText";
if (true) return _m_emptylisttext;
 //BA.debugLineNum = 843;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getemptylisttextlabel() throws Exception{
 //BA.debugLineNum = 823;BA.debugLine="Public Sub getEmptyListTextLabel As B4XView";
 //BA.debugLineNum = 824;BA.debugLine="Return xlbl_EmptyListText";
if (true) return _xlbl_emptylisttext;
 //BA.debugLineNum = 825;BA.debugLine="End Sub";
return null;
}
public boolean  _getemptylisttextvisibility() throws Exception{
 //BA.debugLineNum = 818;BA.debugLine="Public Sub getEmptyListTextVisibility As Boolean";
 //BA.debugLineNum = 819;BA.debugLine="Return m_EmptyListTextVisibility";
if (true) return _m_emptylisttextvisibility;
 //BA.debugLineNum = 820;BA.debugLine="End Sub";
return false;
}
public String  _getemptysearchlisttext() throws Exception{
 //BA.debugLineNum = 832;BA.debugLine="Public Sub getEmptySearchListText As String";
 //BA.debugLineNum = 833;BA.debugLine="Return m_EmptySearchListText";
if (true) return _m_emptysearchlisttext;
 //BA.debugLineNum = 834;BA.debugLine="End Sub";
return "";
}
public boolean  _gethapticfeedback() throws Exception{
 //BA.debugLineNum = 911;BA.debugLine="Public Sub getHapticFeedback As Boolean";
 //BA.debugLineNum = 912;BA.debugLine="Return m_HapticFeedback";
if (true) return _m_hapticfeedback;
 //BA.debugLineNum = 913;BA.debugLine="End Sub";
return false;
}
public b4a.ldm.as_selectionlist._as_selectionlist_itemproperties  _getitemproperties() throws Exception{
 //BA.debugLineNum = 954;BA.debugLine="Public Sub getItemProperties As AS_SelectionList_I";
 //BA.debugLineNum = 955;BA.debugLine="Return g_ItemProperties";
if (true) return _g_itemproperties;
 //BA.debugLineNum = 956;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.List  _getitems() throws Exception{
anywheresoftware.b4a.objects.collections.List _lstitems = null;
int _i = 0;
 //BA.debugLineNum = 407;BA.debugLine="Public Sub GetItems As List";
 //BA.debugLineNum = 408;BA.debugLine="Dim lstItems As List";
_lstitems = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 409;BA.debugLine="lstItems.Initialize";
_lstitems.Initialize();
 //BA.debugLineNum = 410;BA.debugLine="For i = 0 To xclv_Main.Size -1";
{
final int step3 = 1;
final int limit3 = (int) (_xclv_main._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 411;BA.debugLine="lstItems.Add(xclv_Main.GetValue(i))";
_lstitems.Add(_xclv_main._getvalue(_i));
 }
};
 //BA.debugLineNum = 413;BA.debugLine="Return lstItems";
if (true) return _lstitems;
 //BA.debugLineNum = 414;BA.debugLine="End Sub";
return null;
}
public int  _getmaxselectioncount() throws Exception{
 //BA.debugLineNum = 930;BA.debugLine="Public Sub getMaxSelectionCount As Int";
 //BA.debugLineNum = 931;BA.debugLine="Return m_MaxSelectionCount";
if (true) return _m_maxselectioncount;
 //BA.debugLineNum = 932;BA.debugLine="End Sub";
return 0;
}
public String  _getrootitemclickbehavior() throws Exception{
 //BA.debugLineNum = 885;BA.debugLine="Public Sub getRootItemClickBehavior As String";
 //BA.debugLineNum = 886;BA.debugLine="Return m_RootItemClickBehavior";
if (true) return _m_rootitemclickbehavior;
 //BA.debugLineNum = 887;BA.debugLine="End Sub";
return "";
}
public String  _getrootitemclickbehavior_closesubmenu() throws Exception{
 //BA.debugLineNum = 1630;BA.debugLine="Public Sub getRootItemClickBehavior_CloseSubMenu A";
 //BA.debugLineNum = 1631;BA.debugLine="Return \"CloseSubMenu\"";
if (true) return "CloseSubMenu";
 //BA.debugLineNum = 1632;BA.debugLine="End Sub";
return "";
}
public String  _getrootitemclickbehavior_selectallsubitems() throws Exception{
 //BA.debugLineNum = 1639;BA.debugLine="Public Sub getRootItemClickBehavior_SelectAllSubIt";
 //BA.debugLineNum = 1640;BA.debugLine="Return \"SelectAllSubItems\"";
if (true) return "SelectAllSubItems";
 //BA.debugLineNum = 1641;BA.debugLine="End Sub";
return "";
}
public String  _getrootitemclickbehavior_selectrootitem() throws Exception{
 //BA.debugLineNum = 1634;BA.debugLine="Public Sub getRootItemClickBehavior_SelectRootItem";
 //BA.debugLineNum = 1635;BA.debugLine="Return \"SelectRootItem\"";
if (true) return "SelectRootItem";
 //BA.debugLineNum = 1636;BA.debugLine="End Sub";
return "";
}
public String  _getsearchtext() throws Exception{
 //BA.debugLineNum = 971;BA.debugLine="Public Sub getSearchText As String";
 //BA.debugLineNum = 972;BA.debugLine="Return m_SearchByText";
if (true) return _m_searchbytext;
 //BA.debugLineNum = 973;BA.debugLine="End Sub";
return "";
}
public int  _getsearchtexthighlightedcolor() throws Exception{
 //BA.debugLineNum = 850;BA.debugLine="Public Sub getSearchTextHighlightedColor As Int";
 //BA.debugLineNum = 851;BA.debugLine="Return m_SearchTextHighlightedColor";
if (true) return _m_searchtexthighlightedcolor;
 //BA.debugLineNum = 852;BA.debugLine="End Sub";
return 0;
}
public b4a.ldm.as_selectionlist._as_selectionlist_selecteditemproperties  _getselecteditemproperties() throws Exception{
 //BA.debugLineNum = 963;BA.debugLine="Public Sub getSelectedItemProperties As AS_Selecti";
 //BA.debugLineNum = 964;BA.debugLine="Return g_SelectedItemProperties";
if (true) return _g_selecteditemproperties;
 //BA.debugLineNum = 965;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.as_selectionlist._as_selectionlist_selectedsubitemproperties  _getselectedsubitempropertiess() throws Exception{
 //BA.debugLineNum = 967;BA.debugLine="Public Sub getSelectedSubItemPropertiess As AS_Sel";
 //BA.debugLineNum = 968;BA.debugLine="Return g_SelectedSubItemPropertiess";
if (true) return _g_selectedsubitempropertiess;
 //BA.debugLineNum = 969;BA.debugLine="End Sub";
return null;
}
public String  _getselectioniconalignment() throws Exception{
 //BA.debugLineNum = 860;BA.debugLine="Public Sub getSelectionIconAlignment As String";
 //BA.debugLineNum = 861;BA.debugLine="Return m_SelectionIconAlignment";
if (true) return _m_selectioniconalignment;
 //BA.debugLineNum = 862;BA.debugLine="End Sub";
return "";
}
public String  _getselectioniconalignment_left() throws Exception{
 //BA.debugLineNum = 1644;BA.debugLine="Public Sub getSelectionIconAlignment_Left As Strin";
 //BA.debugLineNum = 1645;BA.debugLine="Return \"LEFT\"";
if (true) return "LEFT";
 //BA.debugLineNum = 1646;BA.debugLine="End Sub";
return "";
}
public String  _getselectioniconalignment_right() throws Exception{
 //BA.debugLineNum = 1648;BA.debugLine="Public Sub getSelectionIconAlignment_Right As Stri";
 //BA.debugLineNum = 1649;BA.debugLine="Return \"RIGHT\"";
if (true) return "RIGHT";
 //BA.debugLineNum = 1650;BA.debugLine="End Sub";
return "";
}
public String  _getselectionmode() throws Exception{
 //BA.debugLineNum = 916;BA.debugLine="Public Sub getSelectionMode As String";
 //BA.debugLineNum = 917;BA.debugLine="Return m_SelectionMode";
if (true) return _m_selectionmode;
 //BA.debugLineNum = 918;BA.debugLine="End Sub";
return "";
}
public String  _getselectionmode_multi() throws Exception{
 //BA.debugLineNum = 1613;BA.debugLine="Public Sub getSelectionMode_Multi As String";
 //BA.debugLineNum = 1614;BA.debugLine="Return \"Multi\"";
if (true) return "Multi";
 //BA.debugLineNum = 1615;BA.debugLine="End Sub";
return "";
}
public String  _getselectionmode_single() throws Exception{
 //BA.debugLineNum = 1609;BA.debugLine="Public Sub getSelectionMode_Single As String";
 //BA.debugLineNum = 1610;BA.debugLine="Return \"Single\"";
if (true) return "Single";
 //BA.debugLineNum = 1611;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.collections.List  _getselections() throws Exception{
anywheresoftware.b4a.objects.collections.List _lst = null;
Object _k = null;
 //BA.debugLineNum = 649;BA.debugLine="Public Sub GetSelections As List";
 //BA.debugLineNum = 650;BA.debugLine="Dim lst As List";
_lst = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 651;BA.debugLine="lst.Initialize";
_lst.Initialize();
 //BA.debugLineNum = 652;BA.debugLine="For Each k As Object In m_SelectionMap.Keys";
{
final anywheresoftware.b4a.BA.IterableList group3 = _m_selectionmap.Keys();
final int groupLen3 = group3.getSize()
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_k = group3.Get(index3);
 //BA.debugLineNum = 653;BA.debugLine="lst.Add(k)";
_lst.Add(_k);
 }
};
 //BA.debugLineNum = 655;BA.debugLine="Return lst";
if (true) return _lst;
 //BA.debugLineNum = 656;BA.debugLine="End Sub";
return null;
}
public String  _getseperatorwidth_beginwithicon() throws Exception{
 //BA.debugLineNum = 1622;BA.debugLine="Public Sub getSeperatorWidth_BeginWithIcon As Stri";
 //BA.debugLineNum = 1623;BA.debugLine="Return \"BeginWithIcon\"";
if (true) return "BeginWithIcon";
 //BA.debugLineNum = 1624;BA.debugLine="End Sub";
return "";
}
public String  _getseperatorwidth_beginwithtext() throws Exception{
 //BA.debugLineNum = 1618;BA.debugLine="Public Sub getSeperatorWidth_BeginWithText As Stri";
 //BA.debugLineNum = 1619;BA.debugLine="Return \"BeginWithText\"";
if (true) return "BeginWithText";
 //BA.debugLineNum = 1620;BA.debugLine="End Sub";
return "";
}
public String  _getseperatorwidth_fullwidth() throws Exception{
 //BA.debugLineNum = 1626;BA.debugLine="Public Sub getSeperatorWidth_FullWidth As String";
 //BA.debugLineNum = 1627;BA.debugLine="Return \"FullWidth\"";
if (true) return "FullWidth";
 //BA.debugLineNum = 1628;BA.debugLine="End Sub";
return "";
}
public boolean  _getshowseperators() throws Exception{
 //BA.debugLineNum = 868;BA.debugLine="Public Sub getShowSeperators As Boolean";
 //BA.debugLineNum = 869;BA.debugLine="Return m_ShowSeperators";
if (true) return _m_showseperators;
 //BA.debugLineNum = 870;BA.debugLine="End Sub";
return false;
}
public float  _getsidegap() throws Exception{
 //BA.debugLineNum = 894;BA.debugLine="Public Sub getSideGap As Float";
 //BA.debugLineNum = 895;BA.debugLine="Return m_SideGap";
if (true) return _m_sidegap;
 //BA.debugLineNum = 896;BA.debugLine="End Sub";
return 0f;
}
public int  _getsize() throws Exception{
 //BA.debugLineNum = 934;BA.debugLine="Public Sub getSize As Int";
 //BA.debugLineNum = 935;BA.debugLine="Return m_DataMap.Size";
if (true) return _m_datamap._getsize /*int*/ ();
 //BA.debugLineNum = 936;BA.debugLine="End Sub";
return 0;
}
public b4a.ldm.as_selectionlist._as_selectionlist_subitemproperties  _getsubitemproperties() throws Exception{
 //BA.debugLineNum = 959;BA.debugLine="Public Sub getSubItemProperties As AS_SelectionLis";
 //BA.debugLineNum = 960;BA.debugLine="Return g_SubItemProperties";
if (true) return _g_subitemproperties;
 //BA.debugLineNum = 961;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.as_selectionlist._as_selectionlist_theme  _gettheme_dark() throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_theme _theme = null;
 //BA.debugLineNum = 223;BA.debugLine="Public Sub getTheme_Dark As AS_SelectionList_Theme";
 //BA.debugLineNum = 225;BA.debugLine="Dim Theme As AS_SelectionList_Theme";
_theme = new b4a.ldm.as_selectionlist._as_selectionlist_theme();
 //BA.debugLineNum = 226;BA.debugLine="Theme.Initialize";
_theme.Initialize();
 //BA.debugLineNum = 227;BA.debugLine="Theme.BackgroundColor = xui.Color_ARGB(255,19, 20";
_theme.BackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (19),(int) (20),(int) (22));
 //BA.debugLineNum = 228;BA.debugLine="Theme.Item_BackgroundColor = xui.Color_ARGB(255,3";
_theme.Item_BackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (32),(int) (33),(int) (37));
 //BA.debugLineNum = 229;BA.debugLine="Theme.Item_TextColor = xui.Color_White";
_theme.Item_TextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 230;BA.debugLine="Theme.Item_SeperatorColor = xui.Color_ARGB(40,255";
_theme.Item_SeperatorColor /*int*/  = _xui.Color_ARGB((int) (40),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 231;BA.debugLine="Theme.SearchTextHighlightedColor = xui.Color_ARGB";
_theme.SearchTextHighlightedColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (221),(int) (95),(int) (96));
 //BA.debugLineNum = 232;BA.debugLine="Theme.EmptyListTextColor = xui.Color_White";
_theme.EmptyListTextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 233;BA.debugLine="Theme.CheckItem_SelectedTextColor = xui.Color_Whi";
_theme.CheckItem_SelectedTextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 234;BA.debugLine="Theme.CheckItem_UnselectedTextColor = xui.Color_W";
_theme.CheckItem_UnselectedTextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 236;BA.debugLine="Theme.SubItem_BackgroundColor = xui.Color_ARGB(25";
_theme.SubItem_BackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (32),(int) (33),(int) (37));
 //BA.debugLineNum = 237;BA.debugLine="Theme.SubItem_TextColor = xui.Color_White";
_theme.SubItem_TextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 238;BA.debugLine="Theme.SubItem_SeperatorColor = xui.Color_ARGB(40,";
_theme.SubItem_SeperatorColor /*int*/  = _xui.Color_ARGB((int) (40),(int) (255),(int) (255),(int) (255));
 //BA.debugLineNum = 240;BA.debugLine="Return Theme";
if (true) return _theme;
 //BA.debugLineNum = 242;BA.debugLine="End Sub";
return null;
}
public b4a.ldm.as_selectionlist._as_selectionlist_theme  _gettheme_light() throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_theme _theme = null;
 //BA.debugLineNum = 244;BA.debugLine="Public Sub getTheme_Light As AS_SelectionList_Them";
 //BA.debugLineNum = 246;BA.debugLine="Dim Theme As AS_SelectionList_Theme";
_theme = new b4a.ldm.as_selectionlist._as_selectionlist_theme();
 //BA.debugLineNum = 247;BA.debugLine="Theme.Initialize";
_theme.Initialize();
 //BA.debugLineNum = 248;BA.debugLine="Theme.BackgroundColor = xui.Color_White";
_theme.BackgroundColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 249;BA.debugLine="Theme.Item_BackgroundColor = xui.Color_ARGB(255,2";
_theme.Item_BackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (227),(int) (226),(int) (232));
 //BA.debugLineNum = 250;BA.debugLine="Theme.Item_TextColor = xui.Color_Black";
_theme.Item_TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 251;BA.debugLine="Theme.Item_SeperatorColor = xui.Color_ARGB(40,0,0";
_theme.Item_SeperatorColor /*int*/  = _xui.Color_ARGB((int) (40),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 252;BA.debugLine="Theme.SearchTextHighlightedColor = xui.Color_ARGB";
_theme.SearchTextHighlightedColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (221),(int) (95),(int) (96));
 //BA.debugLineNum = 253;BA.debugLine="Theme.EmptyListTextColor = xui.Color_Black";
_theme.EmptyListTextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 254;BA.debugLine="Theme.CheckItem_SelectedTextColor = xui.Color_Bla";
_theme.CheckItem_SelectedTextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 255;BA.debugLine="Theme.CheckItem_UnselectedTextColor = xui.Color_B";
_theme.CheckItem_UnselectedTextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 258;BA.debugLine="Theme.SubItem_BackgroundColor = xui.Color_ARGB(25";
_theme.SubItem_BackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (227),(int) (226),(int) (232));
 //BA.debugLineNum = 259;BA.debugLine="Theme.SubItem_TextColor = xui.Color_Black";
_theme.SubItem_TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 260;BA.debugLine="Theme.SubItem_SeperatorColor = xui.Color_ARGB(40,";
_theme.SubItem_SeperatorColor /*int*/  = _xui.Color_ARGB((int) (40),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 262;BA.debugLine="Return Theme";
if (true) return _theme;
 //BA.debugLineNum = 264;BA.debugLine="End Sub";
return null;
}
public String  _getthemechangetransition() throws Exception{
 //BA.debugLineNum = 903;BA.debugLine="Public Sub getThemeChangeTransition As String";
 //BA.debugLineNum = 904;BA.debugLine="Return m_ThemeChangeTransition";
if (true) return _m_themechangetransition;
 //BA.debugLineNum = 905;BA.debugLine="End Sub";
return "";
}
public String  _getthemechangetransition_fade() throws Exception{
 //BA.debugLineNum = 1601;BA.debugLine="Public Sub getThemeChangeTransition_Fade As String";
 //BA.debugLineNum = 1602;BA.debugLine="Return \"Fade\"";
if (true) return "Fade";
 //BA.debugLineNum = 1603;BA.debugLine="End Sub";
return "";
}
public String  _getthemechangetransition_none() throws Exception{
 //BA.debugLineNum = 1605;BA.debugLine="Public Sub getThemeChangeTransition_None As String";
 //BA.debugLineNum = 1606;BA.debugLine="Return \"None\"";
if (true) return "None";
 //BA.debugLineNum = 1607;BA.debugLine="End Sub";
return "";
}
public String  _handleselection(anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_background,b4a.example3.customlistview _xclv) throws Exception{
int _index = 0;
 //BA.debugLineNum = 1545;BA.debugLine="Private Sub HandleSelection(xpnl_Background As B4X";
 //BA.debugLineNum = 1547;BA.debugLine="Dim Index As Int = xclv.GetItemFromView(xpnl_Back";
_index = _xclv._getitemfromview(_xpnl_background);
 //BA.debugLineNum = 1548;BA.debugLine="xpnl_Background.RemoveAllViews";
_xpnl_background.RemoveAllViews();
 //BA.debugLineNum = 1549;BA.debugLine="BuildItem(xpnl_Background,xclv.GetValue(Index),xc";
_builditem(_xpnl_background,_xclv._getvalue(_index),_xclv);
 //BA.debugLineNum = 1551;BA.debugLine="End Sub";
return "";
}
public b4a.example3.customlistview  _ini_xclv(String _eventname,anywheresoftware.b4a.objects.B4XViewWrapper _parent,boolean _showscrollbar) throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _tmplbl = null;
b4a.example3.customlistview _clv = null;
anywheresoftware.b4a.objects.collections.Map _tmpmap = null;
 //BA.debugLineNum = 1663;BA.debugLine="Private Sub ini_xclv(EventName As String,Parent As";
 //BA.debugLineNum = 1664;BA.debugLine="Dim tmplbl As Label";
_tmplbl = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 1665;BA.debugLine="tmplbl.Initialize(\"\")";
_tmplbl.Initialize(ba,"");
 //BA.debugLineNum = 1667;BA.debugLine="Dim clv As CustomListView";
_clv = new b4a.example3.customlistview();
 //BA.debugLineNum = 1669;BA.debugLine="Dim tmpmap As Map";
_tmpmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 1670;BA.debugLine="tmpmap.Initialize";
_tmpmap.Initialize();
 //BA.debugLineNum = 1671;BA.debugLine="tmpmap.Put(\"DividerColor\",0x00FFFFFF)";
_tmpmap.Put((Object)("DividerColor"),(Object)(((int)0x00ffffff)));
 //BA.debugLineNum = 1672;BA.debugLine="tmpmap.Put(\"DividerHeight\",0)";
_tmpmap.Put((Object)("DividerHeight"),(Object)(0));
 //BA.debugLineNum = 1673;BA.debugLine="tmpmap.Put(\"PressedColor\",0x00FFFFFF)";
_tmpmap.Put((Object)("PressedColor"),(Object)(((int)0x00ffffff)));
 //BA.debugLineNum = 1674;BA.debugLine="tmpmap.Put(\"InsertAnimationDuration\",0)";
_tmpmap.Put((Object)("InsertAnimationDuration"),(Object)(0));
 //BA.debugLineNum = 1675;BA.debugLine="tmpmap.Put(\"ListOrientation\",\"Vertical\")";
_tmpmap.Put((Object)("ListOrientation"),(Object)("Vertical"));
 //BA.debugLineNum = 1676;BA.debugLine="tmpmap.Put(\"ShowScrollBar\",False)";
_tmpmap.Put((Object)("ShowScrollBar"),(Object)(__c.False));
 //BA.debugLineNum = 1677;BA.debugLine="clv.Initialize(Me,EventName)";
_clv._initialize(ba,this,_eventname);
 //BA.debugLineNum = 1678;BA.debugLine="clv.DesignerCreateView(Parent,tmplbl,tmpmap)";
_clv._designercreateview((Object)(_parent.getObject()),_tmplbl,_tmpmap);
 //BA.debugLineNum = 1691;BA.debugLine="Return clv";
if (true) return _clv;
 //BA.debugLineNum = 1693;BA.debugLine="End Sub";
return null;
}
public String  _iniprops(anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
 //BA.debugLineNum = 337;BA.debugLine="Private Sub IniProps(Props As Map)";
 //BA.debugLineNum = 339;BA.debugLine="m_ThemeChangeTransition = Props.GetDefault(\"Theme";
_m_themechangetransition = BA.ObjectToString(_props.GetDefault((Object)("ThemeChangeTransition"),(Object)("Fade")));
 //BA.debugLineNum = 340;BA.debugLine="m_BackgroundColor = xui.PaintOrColorToColor(Props";
_m_backgroundcolor = _xui.PaintOrColorToColor(_props.GetDefault((Object)("BackgroundColor"),(Object)(((int)0xffffffff))));
 //BA.debugLineNum = 341;BA.debugLine="m_SelectionMode = Props.GetDefault(\"SelectionMode";
_m_selectionmode = BA.ObjectToString(_props.GetDefault((Object)("SelectionMode"),(Object)("Single")));
 //BA.debugLineNum = 342;BA.debugLine="m_RootItemClickBehavior = Props.GetDefault(\"RootI";
_m_rootitemclickbehavior = BA.ObjectToString(_props.GetDefault((Object)("RootItemClickBehavior"),(Object)("CloseSubMenu")));
 //BA.debugLineNum = 343;BA.debugLine="m_CanDeselect = Props.GetDefault(\"CanDeselect\",Tr";
_m_candeselect = BA.ObjectToBoolean(_props.GetDefault((Object)("CanDeselect"),(Object)(__c.True)));
 //BA.debugLineNum = 344;BA.debugLine="m_ShowSeperators = Props.GetDefault(\"ShowSeperato";
_m_showseperators = BA.ObjectToBoolean(_props.GetDefault((Object)("ShowSeperators"),(Object)(__c.True)));
 //BA.debugLineNum = 345;BA.debugLine="m_HapticFeedback = Props.GetDefault(\"HapticFeedba";
_m_hapticfeedback = BA.ObjectToBoolean(_props.GetDefault((Object)("HapticFeedback"),(Object)(__c.True)));
 //BA.debugLineNum = 346;BA.debugLine="m_SeperatorWidth = Props.GetDefault(\"SeperatorWid";
_m_seperatorwidth = BA.ObjectToString(_props.GetDefault((Object)("SeperatorWidth"),(Object)(_getseperatorwidth_beginwithtext())));
 //BA.debugLineNum = 347;BA.debugLine="m_SelectionIconAlignment = Props.GetDefault(\"Sele";
_m_selectioniconalignment = (BA.ObjectToString(_props.GetDefault((Object)("SelectionIconAlignment"),(Object)(_getselectioniconalignment_right())))).toUpperCase();
 //BA.debugLineNum = 348;BA.debugLine="m_SearchTextHighlightedColor = xui.PaintOrColorTo";
_m_searchtexthighlightedcolor = _xui.PaintOrColorToColor(_props.GetDefault((Object)("SearchTextHighlightedColor"),(Object)(_xui.Color_ARGB((int) (255),(int) (221),(int) (95),(int) (96)))));
 //BA.debugLineNum = 350;BA.debugLine="g_ItemProperties.Initialize";
_g_itemproperties.Initialize();
 //BA.debugLineNum = 351;BA.debugLine="g_ItemProperties.BackgroundColor = xui.PaintOrCol";
_g_itemproperties.BackgroundColor /*int*/  = _xui.PaintOrColorToColor(_props.GetDefault((Object)("ItemBackgroundColor"),(Object)(((int)0xffe3e2e8))));
 //BA.debugLineNum = 352;BA.debugLine="g_ItemProperties.TextColor = xui.Color_Black";
_g_itemproperties.TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 353;BA.debugLine="g_ItemProperties.xFont = xui.CreateDefaultBoldFon";
_g_itemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xui.CreateDefaultBoldFont((float) (18));
 //BA.debugLineNum = 354;BA.debugLine="g_ItemProperties.SeperatorColor = xui.PaintOrColo";
_g_itemproperties.SeperatorColor /*int*/  = _xui.PaintOrColorToColor(_props.GetDefault((Object)("SeperatorColor"),(Object)(((int)0x28000000))));
 //BA.debugLineNum = 355;BA.debugLine="g_ItemProperties.Height = 50dip";
_g_itemproperties.Height /*float*/  = (float) (__c.DipToCurrent((int) (50)));
 //BA.debugLineNum = 357;BA.debugLine="g_SubItemProperties.Initialize";
_g_subitemproperties.Initialize();
 //BA.debugLineNum = 358;BA.debugLine="g_SubItemProperties.BackgroundColor = xui.PaintOr";
_g_subitemproperties.BackgroundColor /*int*/  = _xui.PaintOrColorToColor(_props.GetDefault((Object)("ItemBackgroundColor"),(Object)(((int)0xffe3e2e8))));
 //BA.debugLineNum = 359;BA.debugLine="g_SubItemProperties.TextColor = xui.Color_Black";
_g_subitemproperties.TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 360;BA.debugLine="g_SubItemProperties.xFont = xui.CreateDefaultBold";
_g_subitemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xui.CreateDefaultBoldFont((float) (16));
 //BA.debugLineNum = 361;BA.debugLine="g_SubItemProperties.SeperatorColor = xui.PaintOrC";
_g_subitemproperties.SeperatorColor /*int*/  = _xui.PaintOrColorToColor(_props.GetDefault((Object)("SeperatorColor"),(Object)(((int)0x28000000))));
 //BA.debugLineNum = 362;BA.debugLine="g_SubItemProperties.Height = 50dip";
_g_subitemproperties.Height /*float*/  = (float) (__c.DipToCurrent((int) (50)));
 //BA.debugLineNum = 364;BA.debugLine="g_SelectedItemProperties.Initialize";
_g_selecteditemproperties.Initialize();
 //BA.debugLineNum = 365;BA.debugLine="g_SelectedItemProperties.BackgroundColor = xui.Pa";
_g_selecteditemproperties.BackgroundColor /*int*/  = _xui.PaintOrColorToColor(_props.GetDefault((Object)("ItemBackgroundColor"),(Object)(((int)0xffe3e2e8))));
 //BA.debugLineNum = 366;BA.debugLine="g_SelectedItemProperties.TextColor = xui.Color_Bl";
_g_selecteditemproperties.TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 367;BA.debugLine="g_SelectedItemProperties.xFont = xui.CreateDefaul";
_g_selecteditemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xui.CreateDefaultBoldFont((float) (18));
 //BA.debugLineNum = 369;BA.debugLine="g_SelectedSubItemPropertiess.Initialize";
_g_selectedsubitempropertiess.Initialize();
 //BA.debugLineNum = 370;BA.debugLine="g_SelectedSubItemPropertiess.BackgroundColor = xu";
_g_selectedsubitempropertiess.BackgroundColor /*int*/  = _xui.PaintOrColorToColor(_props.GetDefault((Object)("ItemBackgroundColor"),(Object)(((int)0xffe3e2e8))));
 //BA.debugLineNum = 371;BA.debugLine="g_SelectedSubItemPropertiess.TextColor = xui.Colo";
_g_selectedsubitempropertiess.TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 372;BA.debugLine="g_SelectedSubItemPropertiess.xFont = xui.CreateDe";
_g_selectedsubitempropertiess.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xui.CreateDefaultBoldFont((float) (16));
 //BA.debugLineNum = 374;BA.debugLine="g_CheckItemProperties.Initialize";
_g_checkitemproperties.Initialize();
 //BA.debugLineNum = 375;BA.debugLine="g_CheckItemProperties.xFont = xui.CreateMaterialI";
_g_checkitemproperties.xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _xui.CreateMaterialIcons((float) (20));
 //BA.debugLineNum = 376;BA.debugLine="g_CheckItemProperties.CheckedIcon = Chr(0xE5CA)";
_g_checkitemproperties.CheckedIcon /*String*/  = BA.ObjectToString(__c.Chr(((int)0xe5ca)));
 //BA.debugLineNum = 377;BA.debugLine="g_CheckItemProperties.UncheckIcon = \"\"";
_g_checkitemproperties.UncheckIcon /*String*/  = "";
 //BA.debugLineNum = 378;BA.debugLine="g_CheckItemProperties.SelectedTextColor = xui.Col";
_g_checkitemproperties.SelectedTextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 379;BA.debugLine="g_CheckItemProperties.UnselectedTextColor = xui.C";
_g_checkitemproperties.UnselectedTextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 381;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callback,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 266;BA.debugLine="Public Sub Initialize (Callback As Object, EventNa";
 //BA.debugLineNum = 267;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 268;BA.debugLine="mCallBack = Callback";
_mcallback = _callback;
 //BA.debugLineNum = 269;BA.debugLine="m_SelectionMap.Initialize";
_m_selectionmap.Initialize();
 //BA.debugLineNum = 270;BA.debugLine="m_DataMap.Initialize";
_m_datamap._initialize /*String*/ (ba);
 //BA.debugLineNum = 271;BA.debugLine="m_SubDataMap.Initialize";
_m_subdatamap._initialize /*String*/ (ba);
 //BA.debugLineNum = 272;BA.debugLine="End Sub";
return "";
}
public String  _itemclickintern(Object _thisitem,int _index,b4a.example3.customlistview _xclv,boolean _withevent) throws Exception{
boolean _issubmenuopen = false;
Object _k = null;
 //BA.debugLineNum = 1471;BA.debugLine="Private Sub ItemClickIntern(ThisItem As Object,Ind";
 //BA.debugLineNum = 1472;BA.debugLine="Dim isSubMenuOpen As Boolean = m_isSubMenuOpen";
_issubmenuopen = _m_issubmenuopen;
 //BA.debugLineNum = 1473;BA.debugLine="If m_SelectionMap.ContainsKey(ThisItem) And m_Can";
if (_m_selectionmap.ContainsKey(_thisitem) && _m_candeselect) { 
 //BA.debugLineNum = 1474;BA.debugLine="m_SelectionMap.Remove(ThisItem)";
_m_selectionmap.Remove(_thisitem);
 //BA.debugLineNum = 1475;BA.debugLine="HandleSelection(xclv.GetPanel(Index),xclv)";
_handleselection(_xclv._getpanel(_index),_xclv);
 //BA.debugLineNum = 1476;BA.debugLine="If WithEvent Then SelectionChanged(ThisItem,Fals";
if (_withevent) { 
_selectionchanged(_thisitem,__c.False);};
 }else if(_m_selectionmap.ContainsKey(_thisitem)==__c.False) { 
 //BA.debugLineNum = 1479;BA.debugLine="If m_SelectionMode = \"Single\" Then";
if ((_m_selectionmode).equals("Single")) { 
 //BA.debugLineNum = 1481;BA.debugLine="If m_SelectionMap.Size > 0 Then";
if (_m_selectionmap.getSize()>0) { 
 //BA.debugLineNum = 1483;BA.debugLine="For Each k As Object In m_SelectionMap.Keys";
{
final anywheresoftware.b4a.BA.IterableList group9 = _m_selectionmap.Keys();
final int groupLen9 = group9.getSize()
;int index9 = 0;
;
for (; index9 < groupLen9;index9++){
_k = group9.Get(index9);
 //BA.debugLineNum = 1484;BA.debugLine="SelectionItemChanged(k,False)";
_selectionitemchanged(_k,__c.False);
 }
};
 //BA.debugLineNum = 1487;BA.debugLine="m_SelectionMap.Clear";
_m_selectionmap.Clear();
 //BA.debugLineNum = 1488;BA.debugLine="ClearListIntern(xclv_Main,True)";
_clearlistintern(_xclv_main,__c.True);
 //BA.debugLineNum = 1489;BA.debugLine="ClearListIntern(xclv_SubItems,True)";
_clearlistintern(_xclv_subitems,__c.True);
 };
 //BA.debugLineNum = 1500;BA.debugLine="m_SelectionMap.Put(ThisItem,Index)";
_m_selectionmap.Put(_thisitem,(Object)(_index));
 //BA.debugLineNum = 1501;BA.debugLine="HandleSelection(xclv.GetPanel(Index),xclv)";
_handleselection(_xclv._getpanel(_index),_xclv);
 //BA.debugLineNum = 1502;BA.debugLine="If WithEvent Then SelectionChanged(ThisItem,Tru";
if (_withevent) { 
_selectionchanged(_thisitem,__c.True);};
 //BA.debugLineNum = 1503;BA.debugLine="If m_isSubMenuOpen Then CloseSubMenu";
if (_m_issubmenuopen) { 
_closesubmenu();};
 }else if((_m_selectionmode).equals("Multi")) { 
 //BA.debugLineNum = 1505;BA.debugLine="If m_MaxSelectionCount > 0 And m_MaxSelectionCo";
if (_m_maxselectioncount>0 && _m_maxselectioncount==_m_selectionmap.getSize()) { 
if (true) return "";};
 //BA.debugLineNum = 1506;BA.debugLine="m_SelectionMap.Put(ThisItem,Index)";
_m_selectionmap.Put(_thisitem,(Object)(_index));
 //BA.debugLineNum = 1507;BA.debugLine="HandleSelection(xclv.GetPanel(Index),xclv)";
_handleselection(_xclv._getpanel(_index),_xclv);
 //BA.debugLineNum = 1508;BA.debugLine="If WithEvent Then SelectionChanged(ThisItem,Tru";
if (_withevent) { 
_selectionchanged(_thisitem,__c.True);};
 };
 };
 //BA.debugLineNum = 1513;BA.debugLine="If isSubMenuOpen Then";
if (_issubmenuopen) { 
 //BA.debugLineNum = 1515;BA.debugLine="RefreshRootItem";
_refreshrootitem();
 };
 //BA.debugLineNum = 1519;BA.debugLine="End Sub";
return "";
}
public void  _rebuildlist() throws Exception{
ResumableSub_RebuildList rsub = new ResumableSub_RebuildList(this);
rsub.resume(ba, null);
}
public static class ResumableSub_RebuildList extends BA.ResumableSub {
public ResumableSub_RebuildList(b4a.ldm.as_selectionlist parent) {
this.parent = parent;
}
b4a.ldm.as_selectionlist parent;
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
anywheresoftware.b4a.BA.IterableList group7;
int index7;
int groupLen7;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 496;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 497;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 498;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 5;
return;
case 5:
//C
this.state = 1;
;
 //BA.debugLineNum = 500;BA.debugLine="xclv_Main.Clear";
parent._xclv_main._clear();
 //BA.debugLineNum = 501;BA.debugLine="xclv_SubItems.Clear";
parent._xclv_subitems._clear();
 //BA.debugLineNum = 502;BA.debugLine="m_DataMap.Values.Sort(True)";
parent._m_datamap._getvalues /*anywheresoftware.b4a.objects.collections.List*/ ().Sort(parent.__c.True);
 //BA.debugLineNum = 503;BA.debugLine="For Each Item As AS_SelectionList_Item In m_DataM";
if (true) break;

case 1:
//for
this.state = 4;
group7 = parent._m_datamap._getkeys /*anywheresoftware.b4a.objects.collections.List*/ ();
index7 = 0;
groupLen7 = group7.getSize();
this.state = 6;
if (true) break;

case 6:
//C
this.state = 4;
if (index7 < groupLen7) {
this.state = 3;
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(group7.Get(index7));}
if (true) break;

case 7:
//C
this.state = 6;
index7++;
if (true) break;

case 3:
//C
this.state = 7;
 //BA.debugLineNum = 504;BA.debugLine="AddItemIntern(Item,False)";
parent._additemintern(_item,parent.__c.False);
 if (true) break;
if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 507;BA.debugLine="xlbl_EmptyListText.Text = m_EmptyListText";
parent._xlbl_emptylisttext.setText(BA.ObjectToCharSequence(parent._m_emptylisttext));
 //BA.debugLineNum = 508;BA.debugLine="xlbl_EmptyListText.Visible = xclv_Main.Size = 0 A";
parent._xlbl_emptylisttext.setVisible(parent._xclv_main._getsize()==0 && parent._m_emptylisttextvisibility);
 //BA.debugLineNum = 510;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 8;
return;
case 8:
//C
this.state = -1;
;
 //BA.debugLineNum = 511;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 //BA.debugLineNum = 512;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _refreshlist() throws Exception{
int _i = 0;
 //BA.debugLineNum = 479;BA.debugLine="Public Sub RefreshList";
 //BA.debugLineNum = 480;BA.debugLine="For i = 0 To xclv_Main.Size -1";
{
final int step1 = 1;
final int limit1 = (int) (_xclv_main._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit1 ;_i = _i + step1 ) {
 //BA.debugLineNum = 481;BA.debugLine="If xclv_Main.GetPanel(i).NumberOfViews > 0 Then";
if (_xclv_main._getpanel(_i).getNumberOfViews()>0) { 
 //BA.debugLineNum = 482;BA.debugLine="xclv_Main.GetPanel(i).RemoveAllViews";
_xclv_main._getpanel(_i).RemoveAllViews();
 //BA.debugLineNum = 483;BA.debugLine="BuildItem(xclv_Main.GetPanel(i),xclv_Main.GetVa";
_builditem(_xclv_main._getpanel(_i),_xclv_main._getvalue(_i),_xclv_main);
 };
 }
};
 //BA.debugLineNum = 486;BA.debugLine="For i = 0 To xclv_SubItems.Size -1";
{
final int step7 = 1;
final int limit7 = (int) (_xclv_subitems._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit7 ;_i = _i + step7 ) {
 //BA.debugLineNum = 487;BA.debugLine="If xclv_SubItems.GetPanel(i).NumberOfViews > 0 T";
if (_xclv_subitems._getpanel(_i).getNumberOfViews()>0) { 
 //BA.debugLineNum = 488;BA.debugLine="xclv_SubItems.GetPanel(i).RemoveAllViews";
_xclv_subitems._getpanel(_i).RemoveAllViews();
 //BA.debugLineNum = 489;BA.debugLine="BuildItem(xclv_SubItems.GetPanel(i),xclv_SubIte";
_builditem(_xclv_subitems._getpanel(_i),_xclv_subitems._getvalue(_i),_xclv_subitems);
 };
 }
};
 //BA.debugLineNum = 492;BA.debugLine="End Sub";
return "";
}
public String  _refreshrootitem() throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
 //BA.debugLineNum = 1521;BA.debugLine="Private Sub RefreshRootItem";
 //BA.debugLineNum = 1522;BA.debugLine="Dim Item As AS_SelectionList_Item = xpnl_RootClvP";
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(_xpnl_rootclvpanelbackground.getTag());
 //BA.debugLineNum = 1523;BA.debugLine="If Item Is AS_SelectionList_Item And m_SubDataMap";
if (_item instanceof b4a.ldm.as_selectionlist._as_selectionlist_item && _m_subdatamap._containskey /*boolean*/ ((Object)(_item))) { 
 //BA.debugLineNum = 1525;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Item)";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ ((Object)(_item))));
 //BA.debugLineNum = 1526;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
{
final anywheresoftware.b4a.BA.IterableList group4 = _lstsubitems;
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group4.Get(index4));
 //BA.debugLineNum = 1528;BA.debugLine="If m_SelectionMap.ContainsKey(SubItem) Then";
if (_m_selectionmap.ContainsKey((Object)(_subitem))) { 
 //BA.debugLineNum = 1529;BA.debugLine="xlbl_RootCheckItem.TextColor = g_SelectedItemP";
_xlbl_rootcheckitem.setTextColor(_g_selecteditemproperties.TextColor /*int*/ );
 //BA.debugLineNum = 1530;BA.debugLine="xlbl_RootCheckItem.Text = Chr(0xE15B)";
_xlbl_rootcheckitem.setText(BA.ObjectToCharSequence(__c.Chr(((int)0xe15b))));
 //BA.debugLineNum = 1531;BA.debugLine="Exit";
if (true) break;
 }else if(_m_selectionmap.ContainsKey((Object)(_item))) { 
 //BA.debugLineNum = 1533;BA.debugLine="xlbl_RootCheckItem.TextColor = g_SelectedItemP";
_xlbl_rootcheckitem.setTextColor(_g_selecteditemproperties.TextColor /*int*/ );
 //BA.debugLineNum = 1534;BA.debugLine="xlbl_RootCheckItem.Text = Chr(0xE5CA)";
_xlbl_rootcheckitem.setText(BA.ObjectToCharSequence(__c.Chr(((int)0xe5ca))));
 //BA.debugLineNum = 1535;BA.debugLine="Exit";
if (true) break;
 }else {
 //BA.debugLineNum = 1537;BA.debugLine="xlbl_RootCheckItem.Text = \"\"";
_xlbl_rootcheckitem.setText(BA.ObjectToCharSequence(""));
 };
 }
};
 };
 //BA.debugLineNum = 1543;BA.debugLine="End Sub";
return "";
}
public void  _searchbytext(String _text) throws Exception{
ResumableSub_SearchByText rsub = new ResumableSub_SearchByText(this,_text);
rsub.resume(ba, null);
}
public static class ResumableSub_SearchByText extends BA.ResumableSub {
public ResumableSub_SearchByText(b4a.ldm.as_selectionlist parent,String _text) {
this.parent = parent;
this._text = _text;
}
b4a.ldm.as_selectionlist parent;
String _text;
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
boolean _searchvaluefound = false;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
anywheresoftware.b4a.BA.IterableList group13;
int index13;
int groupLen13;
anywheresoftware.b4a.BA.IterableList group17;
int index17;
int groupLen17;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 515;BA.debugLine="m_SearchByText = Text";
parent._m_searchbytext = _text;
 //BA.debugLineNum = 516;BA.debugLine="If Text.Trim = \"\" Then";
if (true) break;

case 1:
//if
this.state = 4;
if ((_text.trim()).equals("")) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 517;BA.debugLine="ClearSearch";
parent._clearsearch();
 //BA.debugLineNum = 518;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 521;BA.debugLine="m_isInSearchMode = True";
parent._m_isinsearchmode = parent.__c.True;
 //BA.debugLineNum = 522;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 523;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 524;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 30;
return;
case 30:
//C
this.state = 5;
;
 //BA.debugLineNum = 526;BA.debugLine="xclv_Main.Clear";
parent._xclv_main._clear();
 //BA.debugLineNum = 527;BA.debugLine="xclv_SubItems.Clear";
parent._xclv_subitems._clear();
 //BA.debugLineNum = 528;BA.debugLine="m_DataMap.Values.Sort(True)";
parent._m_datamap._getvalues /*anywheresoftware.b4a.objects.collections.List*/ ().Sort(parent.__c.True);
 //BA.debugLineNum = 529;BA.debugLine="For Each Item As AS_SelectionList_Item In m_DataM";
if (true) break;

case 5:
//for
this.state = 25;
group13 = parent._m_datamap._getkeys /*anywheresoftware.b4a.objects.collections.List*/ ();
index13 = 0;
groupLen13 = group13.getSize();
this.state = 31;
if (true) break;

case 31:
//C
this.state = 25;
if (index13 < groupLen13) {
this.state = 7;
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(group13.Get(index13));}
if (true) break;

case 32:
//C
this.state = 31;
index13++;
if (true) break;

case 7:
//C
this.state = 8;
 //BA.debugLineNum = 531;BA.debugLine="Dim SearchValueFound As Boolean = False";
_searchvaluefound = parent.__c.False;
 //BA.debugLineNum = 532;BA.debugLine="If m_SubDataMap.ContainsKey(Item) Then";
if (true) break;

case 8:
//if
this.state = 19;
if (parent._m_subdatamap._containskey /*boolean*/ ((Object)(_item))) { 
this.state = 10;
}if (true) break;

case 10:
//C
this.state = 11;
 //BA.debugLineNum = 533;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Item";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(parent._m_subdatamap._get /*Object*/ ((Object)(_item))));
 //BA.debugLineNum = 534;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
if (true) break;

case 11:
//for
this.state = 18;
group17 = _lstsubitems;
index17 = 0;
groupLen17 = group17.getSize();
this.state = 33;
if (true) break;

case 33:
//C
this.state = 18;
if (index17 < groupLen17) {
this.state = 13;
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group17.Get(index17));}
if (true) break;

case 34:
//C
this.state = 33;
index17++;
if (true) break;

case 13:
//C
this.state = 14;
 //BA.debugLineNum = 535;BA.debugLine="If (m_SearchByText <> \"\" And SubItem.Text.ToLo";
if (true) break;

case 14:
//if
this.state = 17;
if (((parent._m_searchbytext).equals("") == false && _subitem.Text /*String*/ .toLowerCase().contains(parent._m_searchbytext.toLowerCase()))) { 
this.state = 16;
}if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 536;BA.debugLine="SearchValueFound = True";
_searchvaluefound = parent.__c.True;
 //BA.debugLineNum = 537;BA.debugLine="Exit";
this.state = 18;
if (true) break;
 if (true) break;

case 17:
//C
this.state = 34;
;
 if (true) break;
if (true) break;

case 18:
//C
this.state = 19;
;
 if (true) break;
;
 //BA.debugLineNum = 542;BA.debugLine="If Item.Text.ToLowerCase.Contains(Text.ToLowerCa";

case 19:
//if
this.state = 24;
if (_item.Text /*String*/ .toLowerCase().contains(_text.toLowerCase()) || _searchvaluefound) { 
this.state = 21;
;}if (true) break;

case 21:
//C
this.state = 24;
parent._additemintern(_item,parent.__c.False);
if (true) break;

case 24:
//C
this.state = 32;
;
 if (true) break;
if (true) break;

case 25:
//C
this.state = 26;
;
 //BA.debugLineNum = 545;BA.debugLine="xlbl_EmptyListText.Text = m_EmptySearchListText";
parent._xlbl_emptylisttext.setText(BA.ObjectToCharSequence(parent._m_emptysearchlisttext));
 //BA.debugLineNum = 546;BA.debugLine="xlbl_EmptyListText.Visible = xclv_Main.Size = 0 A";
parent._xlbl_emptylisttext.setVisible(parent._xclv_main._getsize()==0 && parent._m_emptylisttextvisibility);
 //BA.debugLineNum = 548;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 35;
return;
case 35:
//C
this.state = 26;
;
 //BA.debugLineNum = 549;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 //BA.debugLineNum = 551;BA.debugLine="If m_isSubMenuOpen Then";
if (true) break;

case 26:
//if
this.state = 29;
if (parent._m_issubmenuopen) { 
this.state = 28;
}if (true) break;

case 28:
//C
this.state = 29;
 //BA.debugLineNum = 552;BA.debugLine="xpnl_SubItemBackground.SetColorAnimated(200,xpnl";
parent._xpnl_subitembackground.SetColorAnimated((int) (200),parent._xpnl_subitembackground.getColor(),parent._xui.Color_Transparent);
 //BA.debugLineNum = 553;BA.debugLine="Sleep(200)";
parent.__c.Sleep(ba,this,(int) (200));
this.state = 36;
return;
case 36:
//C
this.state = 29;
;
 //BA.debugLineNum = 554;BA.debugLine="xpnl_SubItemBackground.Visible = False";
parent._xpnl_subitembackground.setVisible(parent.__c.False);
 if (true) break;

case 29:
//C
this.state = -1;
;
 //BA.debugLineNum = 557;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _searchbyvalue(Object _value) throws Exception{
ResumableSub_SearchByValue rsub = new ResumableSub_SearchByValue(this,_value);
rsub.resume(ba, null);
}
public static class ResumableSub_SearchByValue extends BA.ResumableSub {
public ResumableSub_SearchByValue(b4a.ldm.as_selectionlist parent,Object _value) {
this.parent = parent;
this._value = _value;
}
b4a.ldm.as_selectionlist parent;
Object _value;
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
boolean _searchvaluefound = false;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
anywheresoftware.b4a.BA.IterableList group9;
int index9;
int groupLen9;
anywheresoftware.b4a.BA.IterableList group13;
int index13;
int groupLen13;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 560;BA.debugLine="m_SearchByObject = Value";
parent._m_searchbyobject = _value;
 //BA.debugLineNum = 561;BA.debugLine="m_isInSearchMode = True";
parent._m_isinsearchmode = parent.__c.True;
 //BA.debugLineNum = 562;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 563;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 564;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 22;
return;
case 22:
//C
this.state = 1;
;
 //BA.debugLineNum = 566;BA.debugLine="xclv_Main.Clear";
parent._xclv_main._clear();
 //BA.debugLineNum = 567;BA.debugLine="xclv_SubItems.Clear";
parent._xclv_subitems._clear();
 //BA.debugLineNum = 568;BA.debugLine="m_DataMap.Values.Sort(True)";
parent._m_datamap._getvalues /*anywheresoftware.b4a.objects.collections.List*/ ().Sort(parent.__c.True);
 //BA.debugLineNum = 569;BA.debugLine="For Each Item As AS_SelectionList_Item In m_DataM";
if (true) break;

case 1:
//for
this.state = 21;
group9 = parent._m_datamap._getkeys /*anywheresoftware.b4a.objects.collections.List*/ ();
index9 = 0;
groupLen9 = group9.getSize();
this.state = 23;
if (true) break;

case 23:
//C
this.state = 21;
if (index9 < groupLen9) {
this.state = 3;
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(group9.Get(index9));}
if (true) break;

case 24:
//C
this.state = 23;
index9++;
if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 571;BA.debugLine="Dim SearchValueFound As Boolean = False";
_searchvaluefound = parent.__c.False;
 //BA.debugLineNum = 572;BA.debugLine="If m_SubDataMap.ContainsKey(Item) Then";
if (true) break;

case 4:
//if
this.state = 15;
if (parent._m_subdatamap._containskey /*boolean*/ ((Object)(_item))) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 573;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Item";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(parent._m_subdatamap._get /*Object*/ ((Object)(_item))));
 //BA.debugLineNum = 574;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
if (true) break;

case 7:
//for
this.state = 14;
group13 = _lstsubitems;
index13 = 0;
groupLen13 = group13.getSize();
this.state = 25;
if (true) break;

case 25:
//C
this.state = 14;
if (index13 < groupLen13) {
this.state = 9;
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group13.Get(index13));}
if (true) break;

case 26:
//C
this.state = 25;
index13++;
if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 575;BA.debugLine="If (m_SearchByObject <> Null And m_SearchByObj";
if (true) break;

case 10:
//if
this.state = 13;
if ((parent._m_searchbyobject!= null && (parent._m_searchbyobject).equals(_subitem.Value /*Object*/ ))) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 576;BA.debugLine="SearchValueFound = True";
_searchvaluefound = parent.__c.True;
 //BA.debugLineNum = 577;BA.debugLine="Exit";
this.state = 14;
if (true) break;
 if (true) break;

case 13:
//C
this.state = 26;
;
 if (true) break;
if (true) break;

case 14:
//C
this.state = 15;
;
 if (true) break;
;
 //BA.debugLineNum = 582;BA.debugLine="If Item.Value = Value Or SearchValueFound Then A";

case 15:
//if
this.state = 20;
if ((_item.Value /*Object*/ ).equals(_value) || _searchvaluefound) { 
this.state = 17;
;}if (true) break;

case 17:
//C
this.state = 20;
parent._additemintern(_item,parent.__c.False);
if (true) break;

case 20:
//C
this.state = 24;
;
 if (true) break;
if (true) break;

case 21:
//C
this.state = -1;
;
 //BA.debugLineNum = 585;BA.debugLine="xlbl_EmptyListText.Text = m_EmptySearchListText";
parent._xlbl_emptylisttext.setText(BA.ObjectToCharSequence(parent._m_emptysearchlisttext));
 //BA.debugLineNum = 586;BA.debugLine="xlbl_EmptyListText.Visible = xclv_Main.Size = 0 A";
parent._xlbl_emptylisttext.setVisible(parent._xclv_main._getsize()==0 && parent._m_emptylisttextvisibility);
 //BA.debugLineNum = 588;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 27;
return;
case 27:
//C
this.state = -1;
;
 //BA.debugLineNum = 589;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 //BA.debugLineNum = 590;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _selectall() throws Exception{
b4a.ldm.as_selectionlist._as_selectionlist_item _item = null;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
boolean _haptic = false;
 //BA.debugLineNum = 619;BA.debugLine="Public Sub SelectAll";
 //BA.debugLineNum = 621;BA.debugLine="For Each Item As AS_SelectionList_Item In m_DataM";
{
final anywheresoftware.b4a.BA.IterableList group1 = _m_datamap._getkeys /*anywheresoftware.b4a.objects.collections.List*/ ();
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(group1.Get(index1));
 //BA.debugLineNum = 622;BA.debugLine="m_SelectionMap.Put(Item,\"\")";
_m_selectionmap.Put((Object)(_item),(Object)(""));
 }
};
 //BA.debugLineNum = 625;BA.debugLine="For Each Item As AS_SelectionList_Item In m_SubDa";
{
final anywheresoftware.b4a.BA.IterableList group4 = _m_subdatamap._getkeys /*anywheresoftware.b4a.objects.collections.List*/ ();
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_item = (b4a.ldm.as_selectionlist._as_selectionlist_item)(group4.Get(index4));
 //BA.debugLineNum = 627;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Item)";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ ((Object)(_item))));
 //BA.debugLineNum = 629;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
{
final anywheresoftware.b4a.BA.IterableList group6 = _lstsubitems;
final int groupLen6 = group6.getSize()
;int index6 = 0;
;
for (; index6 < groupLen6;index6++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group6.Get(index6));
 //BA.debugLineNum = 630;BA.debugLine="m_SelectionMap.Put(SubItem,\"\")";
_m_selectionmap.Put((Object)(_subitem),(Object)(""));
 }
};
 //BA.debugLineNum = 633;BA.debugLine="m_SelectionMap.Put(SubItem,\"\")";
_m_selectionmap.Put((Object)(_subitem),(Object)(""));
 }
};
 //BA.debugLineNum = 636;BA.debugLine="RefreshList";
_refreshlist();
 //BA.debugLineNum = 638;BA.debugLine="Dim Haptic As Boolean = m_HapticFeedback";
_haptic = _m_hapticfeedback;
 //BA.debugLineNum = 639;BA.debugLine="m_HapticFeedback = False";
_m_hapticfeedback = __c.False;
 //BA.debugLineNum = 640;BA.debugLine="SelectionChanged(Null,True)";
_selectionchanged(__c.Null,__c.True);
 //BA.debugLineNum = 641;BA.debugLine="m_HapticFeedback = Haptic";
_m_hapticfeedback = _haptic;
 //BA.debugLineNum = 642;BA.debugLine="End Sub";
return "";
}
public String  _selectionchanged(Object _item,boolean _checked) throws Exception{
 //BA.debugLineNum = 1577;BA.debugLine="Private Sub SelectionChanged(Item As Object,Checke";
 //BA.debugLineNum = 1578;BA.debugLine="If Item <> Null Then SelectionItemChanged(Item,Ch";
if (_item!= null) { 
_selectionitemchanged(_item,_checked);};
 //BA.debugLineNum = 1579;BA.debugLine="If m_HapticFeedback Then XUIViewsUtils.PerformHap";
if (_m_hapticfeedback) { 
_xuiviewsutils._performhapticfeedback /*String*/ (ba,_mbase);};
 //BA.debugLineNum = 1580;BA.debugLine="If xui.SubExists(mCallBack, mEventName & \"_Select";
if (_xui.SubExists(ba,_mcallback,_meventname+"_SelectionChanged",(int) (0))) { 
 //BA.debugLineNum = 1581;BA.debugLine="CallSub(mCallBack, mEventName & \"_SelectionChang";
__c.CallSubNew(ba,_mcallback,_meventname+"_SelectionChanged");
 };
 //BA.debugLineNum = 1583;BA.debugLine="End Sub";
return "";
}
public String  _selectionitemchanged(Object _item,boolean _checked) throws Exception{
 //BA.debugLineNum = 1591;BA.debugLine="Private Sub SelectionItemChanged(Item As Object,Ch";
 //BA.debugLineNum = 1592;BA.debugLine="If xui.SubExists(mCallBack, mEventName & \"_Select";
if (_xui.SubExists(ba,_mcallback,_meventname+"_SelectionItemChanged",(int) (2))) { 
 //BA.debugLineNum = 1593;BA.debugLine="CallSub3(mCallBack, mEventName & \"_SelectionItem";
__c.CallSubNew3(ba,_mcallback,_meventname+"_SelectionItemChanged",_item,(Object)(_checked));
 };
 //BA.debugLineNum = 1595;BA.debugLine="End Sub";
return "";
}
public String  _setbackgroundcolor(int _backgroundcolor) throws Exception{
 //BA.debugLineNum = 938;BA.debugLine="Public Sub setBackgroundColor(BackgroundColor As I";
 //BA.debugLineNum = 939;BA.debugLine="m_BackgroundColor = BackgroundColor";
_m_backgroundcolor = _backgroundcolor;
 //BA.debugLineNum = 940;BA.debugLine="mBase.Color = BackgroundColor";
_mbase.setColor(_backgroundcolor);
 //BA.debugLineNum = 941;BA.debugLine="xclv_Main.AsView.Color = BackgroundColor";
_xclv_main._asview().setColor(_backgroundcolor);
 //BA.debugLineNum = 942;BA.debugLine="xclv_Main.sv.ScrollViewInnerPanel.Color = Backgro";
_xclv_main._sv.getScrollViewInnerPanel().setColor(_backgroundcolor);
 //BA.debugLineNum = 943;BA.debugLine="xclv_Main.GetBase.Color = BackgroundColor";
_xclv_main._getbase().setColor(_backgroundcolor);
 //BA.debugLineNum = 944;BA.debugLine="xclv_SubItems.AsView.Color = BackgroundColor";
_xclv_subitems._asview().setColor(_backgroundcolor);
 //BA.debugLineNum = 945;BA.debugLine="xclv_SubItems.sv.ScrollViewInnerPanel.Color = Bac";
_xclv_subitems._sv.getScrollViewInnerPanel().setColor(_backgroundcolor);
 //BA.debugLineNum = 946;BA.debugLine="xclv_SubItems.GetBase.Color = BackgroundColor";
_xclv_subitems._getbase().setColor(_backgroundcolor);
 //BA.debugLineNum = 947;BA.debugLine="End Sub";
return "";
}
public String  _setcircleclip(anywheresoftware.b4a.objects.B4XViewWrapper _pnl,int _radius) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 1724;BA.debugLine="Private Sub SetCircleClip (pnl As B4XView,radius A";
 //BA.debugLineNum = 1738;BA.debugLine="Dim jo As JavaObject = pnl";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_pnl.getObject()));
 //BA.debugLineNum = 1739;BA.debugLine="jo.RunMethod(\"setClipToOutline\", Array(True))";
_jo.RunMethod("setClipToOutline",new Object[]{(Object)(__c.True)});
 //BA.debugLineNum = 1740;BA.debugLine="pnl.SetColorAndBorder(pnl.Color,0,0,radius)";
_pnl.SetColorAndBorder(_pnl.getColor(),(int) (0),(int) (0),_radius);
 //BA.debugLineNum = 1749;BA.debugLine="End Sub";
return "";
}
public String  _setcornerradius(float _cornerradius) throws Exception{
 //BA.debugLineNum = 872;BA.debugLine="Public Sub setCornerRadius(CornerRadius As Float)";
 //BA.debugLineNum = 873;BA.debugLine="m_CornerRadius = CornerRadius";
_m_cornerradius = _cornerradius;
 //BA.debugLineNum = 874;BA.debugLine="End Sub";
return "";
}
public String  _setemptylisttext(String _text) throws Exception{
 //BA.debugLineNum = 837;BA.debugLine="Public Sub setEmptyListText(Text As String)";
 //BA.debugLineNum = 838;BA.debugLine="m_EmptyListText = Text";
_m_emptylisttext = _text;
 //BA.debugLineNum = 839;BA.debugLine="End Sub";
return "";
}
public String  _setemptylisttextvisibility(boolean _visible) throws Exception{
 //BA.debugLineNum = 814;BA.debugLine="Public Sub setEmptyListTextVisibility(Visible As B";
 //BA.debugLineNum = 815;BA.debugLine="m_EmptyListTextVisibility = Visible";
_m_emptylisttextvisibility = _visible;
 //BA.debugLineNum = 816;BA.debugLine="End Sub";
return "";
}
public String  _setemptysearchlisttext(String _text) throws Exception{
 //BA.debugLineNum = 828;BA.debugLine="Public Sub setEmptySearchListText(Text As String)";
 //BA.debugLineNum = 829;BA.debugLine="m_EmptySearchListText = Text";
_m_emptysearchlisttext = _text;
 //BA.debugLineNum = 830;BA.debugLine="End Sub";
return "";
}
public String  _sethapticfeedback(boolean _hapticfeedback) throws Exception{
 //BA.debugLineNum = 907;BA.debugLine="Public Sub setHapticFeedback(HapticFeedback As Boo";
 //BA.debugLineNum = 908;BA.debugLine="m_HapticFeedback = HapticFeedback";
_m_hapticfeedback = _hapticfeedback;
 //BA.debugLineNum = 909;BA.debugLine="End Sub";
return "";
}
public void  _setlayoutanimated(anywheresoftware.b4a.objects.B4XViewWrapper _v,int _duration,int _left,int _top,int _width,int _height) throws Exception{
ResumableSub_SetLayoutAnimated rsub = new ResumableSub_SetLayoutAnimated(this,_v,_duration,_left,_top,_width,_height);
rsub.resume(ba, null);
}
public static class ResumableSub_SetLayoutAnimated extends BA.ResumableSub {
public ResumableSub_SetLayoutAnimated(b4a.ldm.as_selectionlist parent,anywheresoftware.b4a.objects.B4XViewWrapper _v,int _duration,int _left,int _top,int _width,int _height) {
this.parent = parent;
this._v = _v;
this._duration = _duration;
this._left = _left;
this._top = _top;
this._width = _width;
this._height = _height;
}
b4a.ldm.as_selectionlist parent;
anywheresoftware.b4a.objects.B4XViewWrapper _v;
int _duration;
int _left;
int _top;
int _width;
int _height;
long _starttime = 0L;
int _startheight = 0;
int _deltaheight = 0;
long _t = 0L;
int _h = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 1780;BA.debugLine="v.SetLayoutAnimated(Duration,Left,Top,Width,v.Hei";
_v.SetLayoutAnimated(_duration,_left,_top,_width,_v.getHeight());
 //BA.debugLineNum = 1781;BA.debugLine="Dim startTime As Long = DateTime.Now";
_starttime = parent.__c.DateTime.getNow();
 //BA.debugLineNum = 1782;BA.debugLine="Dim startHeight As Int = v.Height";
_startheight = _v.getHeight();
 //BA.debugLineNum = 1783;BA.debugLine="Dim deltaHeight As Int = Height - startHeight";
_deltaheight = (int) (_height-_startheight);
 //BA.debugLineNum = 1784;BA.debugLine="Dim t As Long = DateTime.Now";
_t = parent.__c.DateTime.getNow();
 //BA.debugLineNum = 1785;BA.debugLine="Do While t < startTime + Duration";
if (true) break;

case 1:
//do while
this.state = 4;
while (_t<_starttime+_duration) {
this.state = 3;
if (true) break;
}
if (true) break;

case 3:
//C
this.state = 1;
 //BA.debugLineNum = 1786;BA.debugLine="Dim h As Int = startHeight + deltaHeight * (t -";
_h = (int) (_startheight+_deltaheight*(_t-_starttime)/(double)_duration);
 //BA.debugLineNum = 1787;BA.debugLine="v.Height = h";
_v.setHeight(_h);
 //BA.debugLineNum = 1788;BA.debugLine="Sleep(10)";
parent.__c.Sleep(ba,this,(int) (10));
this.state = 5;
return;
case 5:
//C
this.state = 1;
;
 //BA.debugLineNum = 1789;BA.debugLine="t = DateTime.Now";
_t = parent.__c.DateTime.getNow();
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 1791;BA.debugLine="v.Height = Height";
_v.setHeight(_height);
 //BA.debugLineNum = 1795;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _setmaxselectioncount(int _maxselecion) throws Exception{
 //BA.debugLineNum = 926;BA.debugLine="Public Sub setMaxSelectionCount(MaxSelecion As Int";
 //BA.debugLineNum = 927;BA.debugLine="m_MaxSelectionCount = MaxSelecion";
_m_maxselectioncount = _maxselecion;
 //BA.debugLineNum = 928;BA.debugLine="End Sub";
return "";
}
public String  _setpanelcornerradius(anywheresoftware.b4a.objects.B4XViewWrapper _view,float _cornerradius,boolean _topleft,boolean _topright,boolean _bottomleft,boolean _bottomright) throws Exception{
anywheresoftware.b4a.objects.drawable.ColorDrawable _cdw = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 1752;BA.debugLine="Private Sub SetPanelCornerRadius(View As B4XView,";
 //BA.debugLineNum = 1760;BA.debugLine="Dim cdw As ColorDrawable";
_cdw = new anywheresoftware.b4a.objects.drawable.ColorDrawable();
 //BA.debugLineNum = 1761;BA.debugLine="cdw.Initialize(View.Color, 0)";
_cdw.Initialize(_view.getColor(),(int) (0));
 //BA.debugLineNum = 1762;BA.debugLine="View.As(View).Background = cdw";
((anywheresoftware.b4a.objects.ConcreteViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ConcreteViewWrapper(), (android.view.View)(_view.getObject()))).setBackground((android.graphics.drawable.Drawable)(_cdw.getObject()));
 //BA.debugLineNum = 1763;BA.debugLine="Dim jo As JavaObject = View.As(View).Backgroun";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(((anywheresoftware.b4a.objects.ConcreteViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ConcreteViewWrapper(), (android.view.View)(_view.getObject()))).getBackground()));
 //BA.debugLineNum = 1764;BA.debugLine="If View.As(View).Background Is ColorDrawable O";
if (((anywheresoftware.b4a.objects.ConcreteViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ConcreteViewWrapper(), (android.view.View)(_view.getObject()))).getBackground() instanceof android.graphics.drawable.Drawable || ((anywheresoftware.b4a.objects.ConcreteViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ConcreteViewWrapper(), (android.view.View)(_view.getObject()))).getBackground() instanceof android.graphics.drawable.GradientDrawable) { 
 //BA.debugLineNum = 1765;BA.debugLine="jo.RunMethod(\"setCornerRadii\", Array As Ob";
_jo.RunMethod("setCornerRadii",new Object[]{(Object)(new float[]{(float)(BA.ObjectToNumber(((_topleft) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_topleft) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_topright) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_topright) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_bottomright) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_bottomright) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_bottomleft) ? ((Object)(_cornerradius)) : ((Object)(0))))),(float)(BA.ObjectToNumber(((_bottomleft) ? ((Object)(_cornerradius)) : ((Object)(0)))))})});
 };
 //BA.debugLineNum = 1776;BA.debugLine="End Sub";
return "";
}
public String  _setrootitemclickbehavior(String _rootitemclickbehavior) throws Exception{
 //BA.debugLineNum = 881;BA.debugLine="Public Sub setRootItemClickBehavior(RootItemClickB";
 //BA.debugLineNum = 882;BA.debugLine="m_RootItemClickBehavior = RootItemClickBehavior";
_m_rootitemclickbehavior = _rootitemclickbehavior;
 //BA.debugLineNum = 883;BA.debugLine="End Sub";
return "";
}
public String  _setsearchtext(String _searchtext) throws Exception{
 //BA.debugLineNum = 975;BA.debugLine="Public Sub setSearchText(SearchText As String)";
 //BA.debugLineNum = 976;BA.debugLine="m_SearchByText = SearchText";
_m_searchbytext = _searchtext;
 //BA.debugLineNum = 977;BA.debugLine="End Sub";
return "";
}
public String  _setsearchtexthighlightedcolor(int _color) throws Exception{
 //BA.debugLineNum = 846;BA.debugLine="Public Sub setSearchTextHighlightedColor(Color As";
 //BA.debugLineNum = 847;BA.debugLine="m_SearchTextHighlightedColor = Color";
_m_searchtexthighlightedcolor = _color;
 //BA.debugLineNum = 848;BA.debugLine="End Sub";
return "";
}
public String  _setselectioniconalignment(String _alignment) throws Exception{
 //BA.debugLineNum = 856;BA.debugLine="Public Sub setSelectionIconAlignment(Alignment As";
 //BA.debugLineNum = 857;BA.debugLine="m_SelectionIconAlignment = Alignment";
_m_selectioniconalignment = _alignment;
 //BA.debugLineNum = 858;BA.debugLine="End Sub";
return "";
}
public void  _setselectionintern(anywheresoftware.b4a.objects.collections.Map _values) throws Exception{
ResumableSub_SetSelectionIntern rsub = new ResumableSub_SetSelectionIntern(this,_values);
rsub.resume(ba, null);
}
public static class ResumableSub_SetSelectionIntern extends BA.ResumableSub {
public ResumableSub_SetSelectionIntern(b4a.ldm.as_selectionlist parent,anywheresoftware.b4a.objects.collections.Map _values) {
this.parent = parent;
this._values = _values;
}
b4a.ldm.as_selectionlist parent;
anywheresoftware.b4a.objects.collections.Map _values;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = -1;
 //BA.debugLineNum = 1005;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 1006;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 1007;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 1;
return;
case 1:
//C
this.state = -1;
;
 //BA.debugLineNum = 1009;BA.debugLine="m_SelectionMap.Clear";
parent._m_selectionmap.Clear();
 //BA.debugLineNum = 1010;BA.debugLine="FillSelectionMap(xclv_Main,m_DataMap,Values)";
parent._fillselectionmap(parent._xclv_main,parent._m_datamap,_values);
 //BA.debugLineNum = 1011;BA.debugLine="FillSelectionMap(xclv_SubItems,m_SubDataMap,Value";
parent._fillselectionmap(parent._xclv_subitems,parent._m_subdatamap,_values);
 //BA.debugLineNum = 1013;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 2;
return;
case 2:
//C
this.state = -1;
;
 //BA.debugLineNum = 1014;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 //BA.debugLineNum = 1015;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _setselectionmode(String _selectionmode) throws Exception{
 //BA.debugLineNum = 920;BA.debugLine="Public Sub setSelectionMode(SelectionMode As Strin";
 //BA.debugLineNum = 921;BA.debugLine="m_SelectionMode = SelectionMode";
_m_selectionmode = _selectionmode;
 //BA.debugLineNum = 922;BA.debugLine="End Sub";
return "";
}
public String  _setselections(Object[] _values) throws Exception{
anywheresoftware.b4a.objects.collections.Map _tmpmap = null;
Object _value = null;
 //BA.debugLineNum = 730;BA.debugLine="Public Sub SetSelections(Values() As Object)";
 //BA.debugLineNum = 731;BA.debugLine="Dim tmpMap As Map";
_tmpmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 732;BA.debugLine="tmpMap.Initialize";
_tmpmap.Initialize();
 //BA.debugLineNum = 733;BA.debugLine="For Each Value As Object In Values";
{
final Object[] group3 = _values;
final int groupLen3 = group3.length
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_value = group3[index3];
 //BA.debugLineNum = 734;BA.debugLine="tmpMap.Put(Value,\"\")";
_tmpmap.Put(_value,(Object)(""));
 }
};
 //BA.debugLineNum = 736;BA.debugLine="SetSelectionIntern(tmpMap)";
_setselectionintern(_tmpmap);
 //BA.debugLineNum = 737;BA.debugLine="End Sub";
return "";
}
public String  _setselections2(anywheresoftware.b4a.objects.collections.List _values) throws Exception{
anywheresoftware.b4a.objects.collections.Map _tmpmap = null;
Object _value = null;
 //BA.debugLineNum = 746;BA.debugLine="Public Sub SetSelections2(Values As List)";
 //BA.debugLineNum = 747;BA.debugLine="Dim tmpMap As Map";
_tmpmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 748;BA.debugLine="tmpMap.Initialize";
_tmpmap.Initialize();
 //BA.debugLineNum = 749;BA.debugLine="For Each Value As Object In Values";
{
final anywheresoftware.b4a.BA.IterableList group3 = _values;
final int groupLen3 = group3.getSize()
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_value = group3.Get(index3);
 //BA.debugLineNum = 750;BA.debugLine="tmpMap.Put(Value,\"\")";
_tmpmap.Put(_value,(Object)(""));
 }
};
 //BA.debugLineNum = 752;BA.debugLine="SetSelectionIntern(tmpMap)";
_setselectionintern(_tmpmap);
 //BA.debugLineNum = 753;BA.debugLine="End Sub";
return "";
}
public String  _setshowseperators(boolean _showseperators) throws Exception{
 //BA.debugLineNum = 864;BA.debugLine="Public Sub setShowSeperators(ShowSeperators As Boo";
 //BA.debugLineNum = 865;BA.debugLine="m_ShowSeperators = ShowSeperators";
_m_showseperators = _showseperators;
 //BA.debugLineNum = 866;BA.debugLine="End Sub";
return "";
}
public String  _setsidegap(float _sidegap) throws Exception{
 //BA.debugLineNum = 890;BA.debugLine="Public Sub setSideGap(SideGap As Float)";
 //BA.debugLineNum = 891;BA.debugLine="m_SideGap = SideGap";
_m_sidegap = _sidegap;
 //BA.debugLineNum = 892;BA.debugLine="End Sub";
return "";
}
public void  _settheme(b4a.ldm.as_selectionlist._as_selectionlist_theme _theme) throws Exception{
ResumableSub_setTheme rsub = new ResumableSub_setTheme(this,_theme);
rsub.resume(ba, null);
}
public static class ResumableSub_setTheme extends BA.ResumableSub {
public ResumableSub_setTheme(b4a.ldm.as_selectionlist parent,b4a.ldm.as_selectionlist._as_selectionlist_theme _theme) {
this.parent = parent;
this._theme = _theme;
}
b4a.ldm.as_selectionlist parent;
b4a.ldm.as_selectionlist._as_selectionlist_theme _theme;
int _i = 0;
int step19;
int limit19;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 181;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
parent._xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(parent._mbase.Snapshot().getObject()));
 //BA.debugLineNum = 182;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.True);
 //BA.debugLineNum = 184;BA.debugLine="g_ItemProperties.BackgroundColor = Theme.Item_Bac";
parent._g_itemproperties.BackgroundColor /*int*/  = _theme.Item_BackgroundColor /*int*/ ;
 //BA.debugLineNum = 185;BA.debugLine="g_ItemProperties.TextColor = Theme.Item_TextColor";
parent._g_itemproperties.TextColor /*int*/  = _theme.Item_TextColor /*int*/ ;
 //BA.debugLineNum = 186;BA.debugLine="g_ItemProperties.SeperatorColor = Theme.Item_Sepe";
parent._g_itemproperties.SeperatorColor /*int*/  = _theme.Item_SeperatorColor /*int*/ ;
 //BA.debugLineNum = 188;BA.debugLine="g_SubItemProperties.BackgroundColor = Theme.SubIt";
parent._g_subitemproperties.BackgroundColor /*int*/  = _theme.SubItem_BackgroundColor /*int*/ ;
 //BA.debugLineNum = 189;BA.debugLine="g_SubItemProperties.TextColor = Theme.SubItem_Tex";
parent._g_subitemproperties.TextColor /*int*/  = _theme.SubItem_TextColor /*int*/ ;
 //BA.debugLineNum = 190;BA.debugLine="g_SubItemProperties.SeperatorColor = Theme.SubIte";
parent._g_subitemproperties.SeperatorColor /*int*/  = _theme.SubItem_SeperatorColor /*int*/ ;
 //BA.debugLineNum = 192;BA.debugLine="g_SelectedItemProperties.BackgroundColor = Theme.";
parent._g_selecteditemproperties.BackgroundColor /*int*/  = _theme.Item_BackgroundColor /*int*/ ;
 //BA.debugLineNum = 193;BA.debugLine="g_SelectedItemProperties.TextColor = Theme.Item_T";
parent._g_selecteditemproperties.TextColor /*int*/  = _theme.Item_TextColor /*int*/ ;
 //BA.debugLineNum = 195;BA.debugLine="g_SelectedSubItemPropertiess.BackgroundColor = Th";
parent._g_selectedsubitempropertiess.BackgroundColor /*int*/  = _theme.SubItem_BackgroundColor /*int*/ ;
 //BA.debugLineNum = 196;BA.debugLine="g_SelectedSubItemPropertiess.TextColor = Theme.Su";
parent._g_selectedsubitempropertiess.TextColor /*int*/  = _theme.SubItem_TextColor /*int*/ ;
 //BA.debugLineNum = 198;BA.debugLine="g_CheckItemProperties.SelectedTextColor = Theme.C";
parent._g_checkitemproperties.SelectedTextColor /*int*/  = _theme.CheckItem_SelectedTextColor /*int*/ ;
 //BA.debugLineNum = 199;BA.debugLine="g_CheckItemProperties.UnselectedTextColor = Theme";
parent._g_checkitemproperties.UnselectedTextColor /*int*/  = _theme.CheckItem_UnselectedTextColor /*int*/ ;
 //BA.debugLineNum = 201;BA.debugLine="m_SearchTextHighlightedColor = Theme.SearchTextHi";
parent._m_searchtexthighlightedcolor = _theme.SearchTextHighlightedColor /*int*/ ;
 //BA.debugLineNum = 202;BA.debugLine="xlbl_EmptyListText.TextColor = Theme.EmptyListTex";
parent._xlbl_emptylisttext.setTextColor(_theme.EmptyListTextColor /*int*/ );
 //BA.debugLineNum = 204;BA.debugLine="setBackgroundColor(Theme.BackgroundColor)";
parent._setbackgroundcolor(_theme.BackgroundColor /*int*/ );
 //BA.debugLineNum = 206;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 11;
return;
case 11:
//C
this.state = 1;
;
 //BA.debugLineNum = 208;BA.debugLine="For i = 0 To xclv_Main.Size -1";
if (true) break;

case 1:
//for
this.state = 4;
step19 = 1;
limit19 = (int) (parent._xclv_main._getsize()-1);
_i = (int) (0) ;
this.state = 12;
if (true) break;

case 12:
//C
this.state = 4;
if ((step19 > 0 && _i <= limit19) || (step19 < 0 && _i >= limit19)) this.state = 3;
if (true) break;

case 13:
//C
this.state = 12;
_i = ((int)(0 + _i + step19)) ;
if (true) break;

case 3:
//C
this.state = 13;
 //BA.debugLineNum = 209;BA.debugLine="xclv_Main.GetPanel(i).RemoveAllViews";
parent._xclv_main._getpanel(_i).RemoveAllViews();
 if (true) break;
if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 211;BA.debugLine="xclv_Main.Refresh";
parent._xclv_main._refresh();
 //BA.debugLineNum = 213;BA.debugLine="Select m_ThemeChangeTransition";
if (true) break;

case 5:
//select
this.state = 10;
switch (BA.switchObjectToInt(parent._m_themechangetransition,"None","Fade")) {
case 0: {
this.state = 7;
if (true) break;
}
case 1: {
this.state = 9;
if (true) break;
}
}
if (true) break;

case 7:
//C
this.state = 10;
 //BA.debugLineNum = 215;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 217;BA.debugLine="Sleep(250)";
parent.__c.Sleep(ba,this,(int) (250));
this.state = 14;
return;
case 14:
//C
this.state = 10;
;
 //BA.debugLineNum = 218;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(250,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (250),parent.__c.False);
 if (true) break;

case 10:
//C
this.state = -1;
;
 //BA.debugLineNum = 221;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _setthemechangetransition(String _themechangetransition) throws Exception{
 //BA.debugLineNum = 899;BA.debugLine="Public Sub setThemeChangeTransition(ThemeChangeTra";
 //BA.debugLineNum = 900;BA.debugLine="m_ThemeChangeTransition = ThemeChangeTransition";
_m_themechangetransition = _themechangetransition;
 //BA.debugLineNum = 901;BA.debugLine="End Sub";
return "";
}
public String  _startrefresh() throws Exception{
 //BA.debugLineNum = 467;BA.debugLine="Public Sub StartRefresh";
 //BA.debugLineNum = 468;BA.debugLine="xiv_RefreshImage.SetBitmap(mBase.Snapshot)";
_xiv_refreshimage.SetBitmap((android.graphics.Bitmap)(_mbase.Snapshot().getObject()));
 //BA.debugLineNum = 469;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,True)";
_xiv_refreshimage.SetVisibleAnimated((int) (0),__c.True);
 //BA.debugLineNum = 470;BA.debugLine="End Sub";
return "";
}
public void  _stoprefresh() throws Exception{
ResumableSub_StopRefresh rsub = new ResumableSub_StopRefresh(this);
rsub.resume(ba, null);
}
public static class ResumableSub_StopRefresh extends BA.ResumableSub {
public ResumableSub_StopRefresh(b4a.ldm.as_selectionlist parent) {
this.parent = parent;
}
b4a.ldm.as_selectionlist parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = -1;
 //BA.debugLineNum = 474;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 1;
return;
case 1:
//C
this.state = -1;
;
 //BA.debugLineNum = 475;BA.debugLine="xiv_RefreshImage.SetVisibleAnimated(0,False)";
parent._xiv_refreshimage.SetVisibleAnimated((int) (0),parent.__c.False);
 //BA.debugLineNum = 476;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _updatebblabelheight(b4a.ldm.bblabel _lbl) throws Exception{
b4a.ldm.bctextengine._bcparagraph _par = null;
int _maxheight = 0;
b4a.ldm.bctextengine._bctextline _line = null;
double _height = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _clippanel = null;
 //BA.debugLineNum = 1278;BA.debugLine="Private Sub UpdateBBLabelHeight(lbl As BBLabel)";
 //BA.debugLineNum = 1279;BA.debugLine="Dim par As BCParagraph = lbl.Paragraph";
_par = _lbl._paragraph /*b4a.ldm.bctextengine._bcparagraph*/ ;
 //BA.debugLineNum = 1280;BA.debugLine="If par.IsInitialized = False Then Return";
if (_par.IsInitialized /*boolean*/ ==__c.False) { 
if (true) return "";};
 //BA.debugLineNum = 1281;BA.debugLine="Dim MaxHeight As Int = lbl.mBase.Height";
_maxheight = _lbl._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getHeight();
 //BA.debugLineNum = 1282;BA.debugLine="For Each line As BCTextLine In par.TextLines";
{
final anywheresoftware.b4a.BA.IterableList group4 = _par.TextLines /*anywheresoftware.b4a.objects.collections.List*/ ;
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_line = (b4a.ldm.bctextengine._bctextline)(group4.Get(index4));
 //BA.debugLineNum = 1283;BA.debugLine="If lbl.Padding.Top + (line.BaselineY + line.MaxH";
if (_lbl._padding /*anywheresoftware.b4a.objects.B4XCanvas.B4XRect*/ .getTop()+(_line.BaselineY /*int*/ +_line.MaxHeightBelowBaseLine /*int*/ )/(double)_m_textengine._mscale /*float*/ >_maxheight) { 
 //BA.debugLineNum = 1284;BA.debugLine="Dim Height As Double = lbl.Padding.Top + (line.";
_height = _lbl._padding /*anywheresoftware.b4a.objects.B4XCanvas.B4XRect*/ .getTop()+(_line.BaselineY /*int*/ -_line.MaxHeightAboveBaseLine /*int*/ )/(double)_m_textengine._mscale /*float*/ -__c.DipToCurrent((int) (1));
 //BA.debugLineNum = 1286;BA.debugLine="Dim ClipPanel As B4XView = xui.CreatePanel(\"\")";
_clippanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
_clippanel = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1287;BA.debugLine="ClipPanel.Color = xui.Color_Red'xui.Color_Trans";
_clippanel.setColor(_xui.Color_Red);
 //BA.debugLineNum = 1288;BA.debugLine="lbl.mBase.AddView(ClipPanel,0,Height,lbl.mBase.";
_lbl._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .AddView((android.view.View)(_clippanel.getObject()),(int) (0),(int) (_height),_lbl._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getWidth(),(int) (_height));
 //BA.debugLineNum = 1289;BA.debugLine="lbl.mBase.Top = lbl.mBase.Top + (lbl.mBase.Heig";
_lbl._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setTop((int) (_lbl._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getTop()+(_lbl._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getHeight()-_height)));
 //BA.debugLineNum = 1292;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 1295;BA.debugLine="End Sub";
return "";
}
public String  _xclv_main_itemclick(int _index,Object _value) throws Exception{
b4a.example3.customlistview _xclv = null;
anywheresoftware.b4a.objects.collections.List _lstsubitems = null;
int _indexcounter = 0;
b4a.ldm.as_selectionlist._as_selectionlist_subitem _subitem = null;
b4a.ldm.bblabel _xbblbl_itemtext = null;
anywheresoftware.b4a.objects.B4XViewWrapper _v = null;
float _finallistwidth = 0f;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl_background = null;
b4a.example3.customlistview._clvitem _rawlistitem = null;
float _top = 0f;
float _height = 0f;
 //BA.debugLineNum = 1338;BA.debugLine="Private Sub xclv_Main_ItemClick (Index As Int, Val";
 //BA.debugLineNum = 1340;BA.debugLine="Dim xclv As CustomListView = Sender";
_xclv = (b4a.example3.customlistview)(__c.Sender(ba));
 //BA.debugLineNum = 1342;BA.debugLine="If m_SubDataMap.ContainsKey(Value) Then";
if (_m_subdatamap._containskey /*boolean*/ (_value)) { 
 //BA.debugLineNum = 1344;BA.debugLine="If m_isSubMenuOpen Then";
if (_m_issubmenuopen) { 
 //BA.debugLineNum = 1346;BA.debugLine="Select m_RootItemClickBehavior";
switch (BA.switchObjectToInt(_m_rootitemclickbehavior,_getrootitemclickbehavior_closesubmenu(),_getrootitemclickbehavior_selectallsubitems(),_getrootitemclickbehavior_selectrootitem())) {
case 0: {
 //BA.debugLineNum = 1348;BA.debugLine="CloseSubMenu";
_closesubmenu();
 break; }
case 1: {
 //BA.debugLineNum = 1352;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Va";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ (_value)));
 //BA.debugLineNum = 1353;BA.debugLine="Dim IndexCounter As Int = 0";
_indexcounter = (int) (0);
 //BA.debugLineNum = 1354;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem";
{
final anywheresoftware.b4a.BA.IterableList group10 = _lstsubitems;
final int groupLen10 = group10.getSize()
;int index10 = 0;
;
for (; index10 < groupLen10;index10++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group10.Get(index10));
 //BA.debugLineNum = 1355;BA.debugLine="ItemClickIntern(SubItem,IndexCounter+1,xclv_";
_itemclickintern((Object)(_subitem),(int) (_indexcounter+1),_xclv_subitems,__c.False);
 //BA.debugLineNum = 1356;BA.debugLine="IndexCounter = IndexCounter +1";
_indexcounter = (int) (_indexcounter+1);
 //BA.debugLineNum = 1357;BA.debugLine="SelectionItemChanged(SubItem,m_SelectionMap.";
_selectionitemchanged((Object)(_subitem),_m_selectionmap.ContainsKey((Object)(_subitem)));
 }
};
 break; }
case 2: {
 //BA.debugLineNum = 1362;BA.debugLine="ItemClickIntern(Value,0,xclv_SubItems,True)";
_itemclickintern(_value,(int) (0),_xclv_subitems,__c.True);
 break; }
}
;
 //BA.debugLineNum = 1366;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1374;BA.debugLine="m_isSubMenuOpen = True";
_m_issubmenuopen = __c.True;
 //BA.debugLineNum = 1375;BA.debugLine="xpnl_RootClvPanelBackground = xclv_Main.GetPanel";
_xpnl_rootclvpanelbackground = _xclv_main._getpanel(_index);
 //BA.debugLineNum = 1376;BA.debugLine="xpnl_SubItemBackground.SetLayoutAnimated(0,0,0,m";
_xpnl_subitembackground.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 1377;BA.debugLine="xpnl_RootClvPanelBackground.Tag = xclv_Main.GetV";
_xpnl_rootclvpanelbackground.setTag(_xclv_main._getvalue(_index));
 //BA.debugLineNum = 1378;BA.debugLine="Dim xbblbl_ItemText As BBLabel";
_xbblbl_itemtext = new b4a.ldm.bblabel();
 //BA.debugLineNum = 1380;BA.debugLine="For Each v As B4XView In xclv_Main.GetPanel(Inde";
_v = new anywheresoftware.b4a.objects.B4XViewWrapper();
{
final anywheresoftware.b4a.BA.IterableList group25 = _xclv_main._getpanel(_index).GetAllViewsRecursive();
final int groupLen25 = group25.getSize()
;int index25 = 0;
;
for (; index25 < groupLen25;index25++){
_v = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(group25.Get(index25)));
 //BA.debugLineNum = 1381;BA.debugLine="If v.Tag Is String And v.Tag = \"xlbl_CollapsBut";
if (_v.getTag() instanceof String && (_v.getTag()).equals((Object)("xlbl_CollapsButton"))) { 
 //BA.debugLineNum = 1382;BA.debugLine="xlbl_RootCollapsButton = v";
_xlbl_rootcollapsbutton = _v;
 }else if(_v.getTag() instanceof String && (_v.getTag()).equals((Object)("xpnl_ItemBackground"))) { 
 //BA.debugLineNum = 1384;BA.debugLine="xpnl_RootItemBackground = v";
_xpnl_rootitembackground = _v;
 }else if(_v.getTag() instanceof String && (_v.getTag()).equals((Object)("xlbl_CheckItem"))) { 
 //BA.debugLineNum = 1386;BA.debugLine="xlbl_RootCheckItem = v";
_xlbl_rootcheckitem = _v;
 }else if(_v.getTag() instanceof b4a.ldm.bblabel && (((b4a.ldm.bblabel)(_v.getTag()))._tag /*Object*/ ).equals((Object)("xbblbl_ItemText"))) { 
 //BA.debugLineNum = 1388;BA.debugLine="xbblbl_ItemText = v.Tag";
_xbblbl_itemtext = (b4a.ldm.bblabel)(_v.getTag());
 };
 }
};
 //BA.debugLineNum = 1391;BA.debugLine="xlbl_RootCollapsButton.SetRotationAnimated(200,9";
_xlbl_rootcollapsbutton.SetRotationAnimated((int) (200),(float) (90));
 //BA.debugLineNum = 1393;BA.debugLine="Dim lstSubItems As List = m_SubDataMap.Get(Value";
_lstsubitems = new anywheresoftware.b4a.objects.collections.List();
_lstsubitems = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m_subdatamap._get /*Object*/ (_value)));
 //BA.debugLineNum = 1397;BA.debugLine="Dim FinalListWidth As Float = mBase.Width-m_Side";
_finallistwidth = (float) (_mbase.getWidth()-_m_sidegap*2+(double)(BA.ObjectToNumber(((_index>0) ? ((Object)(_m_textgap)) : ((Object)(0))))));
 //BA.debugLineNum = 1399;BA.debugLine="xpnl_RootItemBackground.RemoveViewFromParent";
_xpnl_rootitembackground.RemoveViewFromParent();
 //BA.debugLineNum = 1401;BA.debugLine="Dim xpnl_Background As B4XView = xui.CreatePanel";
_xpnl_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_background = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1402;BA.debugLine="xpnl_Background.SetLayoutAnimated(0,0,0,FinalLis";
_xpnl_background.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_finallistwidth),(int) (_g_itemproperties.Height /*float*/ ));
 //BA.debugLineNum = 1403;BA.debugLine="xpnl_Background.Color = m_BackgroundColor";
_xpnl_background.setColor(_m_backgroundcolor);
 //BA.debugLineNum = 1404;BA.debugLine="xpnl_Background.AddView(xpnl_RootItemBackground,";
_xpnl_background.AddView((android.view.View)(_xpnl_rootitembackground.getObject()),(int) (0),(int) (0),(int) (_finallistwidth),_xpnl_subitemlistbase.getHeight());
 //BA.debugLineNum = 1406;BA.debugLine="xclv_SubItems.Add(xpnl_Background,Value)";
_xclv_subitems._add(_xpnl_background,_value);
 //BA.debugLineNum = 1408;BA.debugLine="For Each SubItem As AS_SelectionList_SubItem In";
{
final anywheresoftware.b4a.BA.IterableList group45 = _lstsubitems;
final int groupLen45 = group45.getSize()
;int index45 = 0;
;
for (; index45 < groupLen45;index45++){
_subitem = (b4a.ldm.as_selectionlist._as_selectionlist_subitem)(group45.Get(index45));
 //BA.debugLineNum = 1410;BA.debugLine="If m_isInSearchMode And (m_SearchByText <> \"\" A";
if (_m_isinsearchmode && ((_m_searchbytext).equals("") == false && _subitem.Text /*String*/ .toLowerCase().contains(_m_searchbytext.toLowerCase())) || (_m_searchbyobject!= null && (_m_searchbyobject).equals(_subitem.Value /*Object*/ ))) { 
 }else if(_m_isinsearchmode) { 
 //BA.debugLineNum = 1413;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 1416;BA.debugLine="Dim xpnl_Background As B4XView = xui.CreatePane";
_xpnl_background = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl_background = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 1417;BA.debugLine="xpnl_Background.SetLayoutAnimated(0,0,0,FinalLi";
_xpnl_background.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_finallistwidth),(int) (_g_itemproperties.Height /*float*/ ));
 //BA.debugLineNum = 1418;BA.debugLine="xpnl_Background.Color = m_BackgroundColor";
_xpnl_background.setColor(_m_backgroundcolor);
 //BA.debugLineNum = 1420;BA.debugLine="xclv_SubItems.Add(xpnl_Background,SubItem)";
_xclv_subitems._add(_xpnl_background,(Object)(_subitem));
 }
};
 //BA.debugLineNum = 1424;BA.debugLine="Dim RawListItem As CLVItem = xclv_Main.GetRawLis";
_rawlistitem = _xclv_main._getrawlistitem(_index);
 //BA.debugLineNum = 1425;BA.debugLine="Dim Top As Float = (RawListItem.Offset - xclv_Ma";
_top = (float) ((_rawlistitem.Offset-_xclv_main._sv.getScrollViewOffsetY()));
 //BA.debugLineNum = 1427;BA.debugLine="Dim Height As Float = Min(xclv_Main.AsView.Heigh";
_height = (float) (__c.Min(_xclv_main._asview().getHeight()-_top,_g_itemproperties.Height /*float*/ *(_xclv_subitems._getsize())));
 //BA.debugLineNum = 1429;BA.debugLine="If Top + Height > xpnl_SubItemBackground.Height";
if (_top+_height>_xpnl_subitembackground.getHeight()) { 
 //BA.debugLineNum = 1430;BA.debugLine="Top = xpnl_SubItemBackground.Height - Height";
_top = (float) (_xpnl_subitembackground.getHeight()-_height);
 };
 //BA.debugLineNum = 1433;BA.debugLine="xpnl_SubItemListBase.SetLayoutAnimated(0,m_SideG";
_xpnl_subitemlistbase.SetLayoutAnimated((int) (0),(int) (_m_sidegap),(int) (_top),(int) (_mbase.getWidth()-_m_sidegap*2),(int) (_g_itemproperties.Height /*float*/ ));
 //BA.debugLineNum = 1434;BA.debugLine="xclv_SubItems.Base_Resize(FinalListWidth,Height)";
_xclv_subitems._base_resize(_finallistwidth,_height);
 //BA.debugLineNum = 1437;BA.debugLine="SetCircleClip(xpnl_SubItemListBase,m_CornerRadiu";
_setcircleclip(_xpnl_subitemlistbase,(int) (_m_cornerradius));
 //BA.debugLineNum = 1440;BA.debugLine="SetPanelCornerRadius(xpnl_RootItemBackground,0,T";
_setpanelcornerradius(_xpnl_rootitembackground,(float) (0),__c.True,__c.True,__c.True,__c.True);
 //BA.debugLineNum = 1442;BA.debugLine="xpnl_SubItemBackground.Visible = True";
_xpnl_subitembackground.setVisible(__c.True);
 //BA.debugLineNum = 1443;BA.debugLine="xpnl_SubItemBackground.SetColorAnimated(200,xpnl";
_xpnl_subitembackground.SetColorAnimated((int) (200),_xpnl_subitembackground.getColor(),_xui.Color_ARGB((int) (100),(int) (0),(int) (0),(int) (0)));
 //BA.debugLineNum = 1444;BA.debugLine="If Index > 0 Then";
if (_index>0) { 
 //BA.debugLineNum = 1445;BA.debugLine="SetLayoutAnimated(xpnl_SubItemListBase,200,xpnl";
_setlayoutanimated(_xpnl_subitemlistbase,(int) (200),_xpnl_subitemlistbase.getLeft(),(int) (_xpnl_subitemlistbase.getTop()-__c.DipToCurrent((int) (10))),(int) (_finallistwidth),(int) (_height));
 //BA.debugLineNum = 1446;BA.debugLine="SetLayoutAnimated(xclv_Main.AsView,200,5dip,xcl";
_setlayoutanimated(_xclv_main._asview(),(int) (200),__c.DipToCurrent((int) (5)),_xclv_main._asview().getTop(),(int) (_xclv_main._asview().getWidth()-__c.DipToCurrent((int) (5))),_xclv_main._asview().getHeight());
 }else {
 //BA.debugLineNum = 1448;BA.debugLine="SetLayoutAnimated(xpnl_SubItemListBase,200,xpnl";
_setlayoutanimated(_xpnl_subitemlistbase,(int) (200),_xpnl_subitemlistbase.getLeft(),_xpnl_subitemlistbase.getTop(),(int) (_finallistwidth),(int) (_height));
 };
 //BA.debugLineNum = 1451;BA.debugLine="If m_SelectionIconAlignment = getSelectionIconAl";
if ((_m_selectioniconalignment).equals(_getselectioniconalignment_right())) { 
 //BA.debugLineNum = 1452;BA.debugLine="SetLayoutAnimated(xlbl_RootCheckItem,200,FinalL";
_setlayoutanimated(_xlbl_rootcheckitem,(int) (200),(int) (_finallistwidth-_xlbl_rootcheckitem.getWidth()-_m_textgap),_xlbl_rootcheckitem.getTop(),_xlbl_rootcheckitem.getWidth(),_xlbl_rootcheckitem.getHeight());
 //BA.debugLineNum = 1453;BA.debugLine="xbblbl_ItemText.mBase.Width = xpnl_RootItemBack";
_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setWidth((int) (_xpnl_rootitembackground.getWidth()-_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getLeft()-_m_textgap-_xlbl_rootcheckitem.getWidth()-_m_textgap));
 }else {
 //BA.debugLineNum = 1455;BA.debugLine="xbblbl_ItemText.mBase.Width = xpnl_RootItemBack";
_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setWidth((int) (_xpnl_rootitembackground.getWidth()-_xbblbl_itemtext._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getLeft()-_m_textgap));
 };
 //BA.debugLineNum = 1458;BA.debugLine="xclv_SubItems.Refresh";
_xclv_subitems._refresh();
 }else {
 //BA.debugLineNum = 1465;BA.debugLine="ItemClickIntern(Value,Index,xclv,True)";
_itemclickintern(_value,_index,_xclv,__c.True);
 };
 //BA.debugLineNum = 1469;BA.debugLine="End Sub";
return "";
}
public String  _xclv_main_visiblerangechanged(int _firstindex,int _lastindex) throws Exception{
b4a.example3.customlistview _xclv = null;
int _extrasize = 0;
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
 //BA.debugLineNum = 1554;BA.debugLine="Private Sub xclv_Main_VisibleRangeChanged (FirstIn";
 //BA.debugLineNum = 1555;BA.debugLine="Dim xclv As CustomListView = Sender";
_xclv = (b4a.example3.customlistview)(__c.Sender(ba));
 //BA.debugLineNum = 1556;BA.debugLine="Dim ExtraSize As Int = 20";
_extrasize = (int) (20);
 //BA.debugLineNum = 1557;BA.debugLine="For i = 0 To xclv.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (_xclv._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 1558;BA.debugLine="Dim p As B4XView = xclv.GetPanel(i)";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xclv._getpanel(_i);
 //BA.debugLineNum = 1559;BA.debugLine="If i > FirstIndex - ExtraSize And i < LastIndex";
if (_i>_firstindex-_extrasize && _i<_lastindex+_extrasize) { 
 //BA.debugLineNum = 1561;BA.debugLine="If p.NumberOfViews = 0 Then";
if (_p.getNumberOfViews()==0) { 
 //BA.debugLineNum = 1562;BA.debugLine="BuildItem(p,xclv.GetValue(i),xclv)";
_builditem(_p,_xclv._getvalue(_i),_xclv);
 };
 }else {
 //BA.debugLineNum = 1566;BA.debugLine="If p.NumberOfViews > 0 Then";
if (_p.getNumberOfViews()>0) { 
 //BA.debugLineNum = 1567;BA.debugLine="p.RemoveAllViews";
_p.RemoveAllViews();
 };
 };
 }
};
 //BA.debugLineNum = 1571;BA.debugLine="End Sub";
return "";
}
public String  _xpnl_subitembackground_click() throws Exception{
 //BA.debugLineNum = 1331;BA.debugLine="Private Sub xpnl_SubItemBackground_Click";
 //BA.debugLineNum = 1334;BA.debugLine="CloseSubMenu";
_closesubmenu();
 //BA.debugLineNum = 1336;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
