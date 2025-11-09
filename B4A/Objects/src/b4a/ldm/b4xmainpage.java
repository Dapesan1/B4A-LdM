package b4a.ldm;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class b4xmainpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.ldm.b4xmainpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.ldm.b4xmainpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public b4a.ldm.aspopupmenu _pop = null;
public b4a.ldm.as_tabmenuadvanced _as_tabmenuadvanced1 = null;
public adr.stringfunctions.stringfunctions _sf = null;
public b4a.ldm.b4xdrawer _drawer = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _hamburgericon = null;
public anywheresoftware.b4a.phone.Phone _phone = null;
public anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_num_usuario = null;
public anywheresoftware.b4a.objects.collections.List _ldm_lineas_ocultas = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel_ldm = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel_albaran = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_obra = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _ppal_orden = null;
public b4a.ldm.as_selectionlist _ppal_categoria = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _ppal_destino = null;
public b4a.example3.customlistview _lldm = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_id = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_clasif = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_comentarios = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_descripcion = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_medidas = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_obra = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_orden = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_panel = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_plano = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_pos = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_entregado = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_pendiente = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_total = null;
public int _lldm_lin_selec = 0;
public b4a.example3.customlistview _l_albaran = null;
public anywheresoftware.b4a.objects.ButtonWrapper _ppal_ldm_filtrar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_id = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_ldm_selecionar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_cantidad = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_clasif = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_comentarios = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_descripcion = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_obra = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_orden = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_plano = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_ll_entregado = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_ll_pendiente = null;
public int _lalbaran_lin_selec = 0;
public anywheresoftware.b4a.objects.B4XViewWrapper _btnsalir = null;
public anywheresoftware.b4a.objects.ButtonWrapper _albaran_guardar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _albaran_destino = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _manual_obra = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _manual_cod_pieza = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _manual_descripcion = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _manual_notas = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _manual_cantidad = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _manual_guardar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel_manual = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _listado_filtrar_destino = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _listado_filtrar_obra = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _listado_filtrar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel_lista_albaranes = null;
public b4a.example3.customlistview _lalbaran_cabecera = null;
public b4a.example3.customlistview _lalbaran_lineas = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_cab_destino = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_cab_num_albaran = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_cab_fecha = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_cab_obra = null;
public int _lalbaran_cabecera_lin_selec = 0;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_lin_cantidad = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_lin_categoria = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_lin_cod_pieza = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lalbaran_lin_descripcion = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _abrir_plano = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_tiene_plano = null;
public b4a.example3.customlistview _larticulos = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _larticulos_añadir = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _larticulos_descripcion = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _larticulos_filtrar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel_articulos = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _larticulos_referencia = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _lalbaran_categoria = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _larticulos_orden = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_cod_pieza = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_descripcion = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_cant_recibida = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_cant_pendiente = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ll_cant_un = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_observ = null;
public b4a.ldm.as_checkboxadvanced _chkobserv = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ppal_categ_label = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel_ppal_categoria = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _ll_seleccionado = null;
public b4a.example.dateutils _dateutils = null;
public b4a.ldm.main _main = null;
public b4a.ldm.ppal _ppal = null;
public b4a.ldm.starter _starter = null;
public b4a.ldm.b4xcollections _b4xcollections = null;
public b4a.ldm.b4xpages _b4xpages = null;
public b4a.ldm.httputils2service _httputils2service = null;
public b4a.ldm.xuiviewsutils _xuiviewsutils = null;
public void  _abrir_plano_click() throws Exception{
ResumableSub_Abrir_Plano_Click rsub = new ResumableSub_Abrir_Plano_Click(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Abrir_Plano_Click extends BA.ResumableSub {
public ResumableSub_Abrir_Plano_Click(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
String _fichero_a_buscar = "";
String _serverpath = "";
boolean _success = false;
anywheresoftware.b4a.objects.IntentWrapper _in = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 989;BA.debugLine="If LLdM_Lin_Selec>=0 Then";
if (true) break;

case 1:
//if
this.state = 20;
if (parent._lldm_lin_selec>=0) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 990;BA.debugLine="Dim pnl As B4XView = LLdM.GetPanel(LLdM_Lin_Sele";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._lldm._getpanel(parent._lldm_lin_selec);
 //BA.debugLineNum = 991;BA.debugLine="If pnl.GetView(0).GetView(12).text=1 Then	'Este";
if (true) break;

case 4:
//if
this.state = 19;
if ((_pnl.GetView((int) (0)).GetView((int) (12)).getText()).equals(BA.NumberToString(1))) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 992;BA.debugLine="Dim Fichero_A_Buscar As String		'Los planos tie";
_fichero_a_buscar = "";
 //BA.debugLineNum = 993;BA.debugLine="Fichero_A_Buscar=pnl.GetView(0).GetView(4).text";
_fichero_a_buscar = _pnl.GetView((int) (0)).GetView((int) (4)).getText()+".PDF";
 //BA.debugLineNum = 995;BA.debugLine="Log(Fichero_A_Buscar)";
parent.__c.LogImpl("43538951",_fichero_a_buscar,0);
 //BA.debugLineNum = 996;BA.debugLine="If File.Exists(Starter.Provider.SharedFolder, F";
if (true) break;

case 7:
//if
this.state = 18;
if (parent.__c.File.Exists(parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_fichero_a_buscar)==parent.__c.False) { 
this.state = 9;
}else {
this.state = 17;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 997;BA.debugLine="ProgressDialogShow(\"Descargando plano\")";
parent.__c.ProgressDialogShow(ba,BA.ObjectToCharSequence("Descargando plano"));
 //BA.debugLineNum = 999;BA.debugLine="Starter.ftp.Initialize(\"ftp\", Starter.ftp_Host";
parent._starter._ftp /*anywheresoftware.b4a.net.FTPWrapper*/ .Initialize(ba,"ftp",parent._starter._ftp_host /*String*/ ,(int) (21),parent._starter._ftp_usuario /*String*/ ,parent._starter._ftp_clave /*String*/ );
 //BA.debugLineNum = 1000;BA.debugLine="Starter.ftp.PassiveMode=True";
parent._starter._ftp /*anywheresoftware.b4a.net.FTPWrapper*/ .setPassiveMode(parent.__c.True);
 //BA.debugLineNum = 1001;BA.debugLine="Log(Starter.ftp_Ruta_Planos & Ppal_Obra.Text.R";
parent.__c.LogImpl("43538957",parent._starter._ftp_ruta_planos /*String*/ +parent._ppal_obra.getText().replace("/","-")+"/"+_fichero_a_buscar+" ----"+parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ +_fichero_a_buscar,0);
 //BA.debugLineNum = 1002;BA.debugLine="Starter.ftp.DownloadFile(Starter.ftp_Ruta_Plan";
parent._starter._ftp /*anywheresoftware.b4a.net.FTPWrapper*/ .DownloadFile(ba,parent._starter._ftp_ruta_planos /*String*/ +parent._ppal_obra.getText().replace("/","-")+"/"+_fichero_a_buscar,parent.__c.False,parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_fichero_a_buscar);
 //BA.debugLineNum = 1003;BA.debugLine="Wait for ftp_DownloadCompleted(ServerPath As S";
parent.__c.WaitFor("ftp_downloadcompleted", ba, this, null);
this.state = 21;
return;
case 21:
//C
this.state = 10;
_serverpath = (String) result[0];
_success = (Boolean) result[1];
;
 //BA.debugLineNum = 1004;BA.debugLine="If Success=True Then";
if (true) break;

case 10:
//if
this.state = 15;
if (_success==parent.__c.True) { 
this.state = 12;
}else {
this.state = 14;
}if (true) break;

case 12:
//C
this.state = 15;
 //BA.debugLineNum = 1005;BA.debugLine="Dim in As Intent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 1006;BA.debugLine="in.Initialize(in.ACTION_VIEW, \"\")";
_in.Initialize(_in.ACTION_VIEW,"");
 //BA.debugLineNum = 1007;BA.debugLine="Starter.Provider.SetFileUriAsIntentData(in, F";
parent._starter._provider /*b4a.ldm.fileprovider*/ ._setfileuriasintentdata /*String*/ (_in,_fichero_a_buscar);
 //BA.debugLineNum = 1009;BA.debugLine="in.SetType(\"application/pdf\")";
_in.SetType("application/pdf");
 //BA.debugLineNum = 1010;BA.debugLine="StartActivity(in)";
parent.__c.StartActivity(ba,(Object)(_in.getObject()));
 if (true) break;

case 14:
//C
this.state = 15;
 //BA.debugLineNum = 1012;BA.debugLine="ToastMessageShow(\"No encuentro el plano en el";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("No encuentro el plano en el servidor: "+parent._starter._ftp_ruta_planos /*String*/ +parent._ppal_obra.getText().replace("/","-")+"/"+_fichero_a_buscar),parent.__c.False);
 //BA.debugLineNum = 1013;BA.debugLine="Log(\"No encuentro el plano en el servidor: \"";
parent.__c.LogImpl("43538969","No encuentro el plano en el servidor: "+parent._starter._ftp_ruta_planos /*String*/ +parent._ppal_obra.getText().replace("/","-")+"/"+_fichero_a_buscar,0);
 if (true) break;

case 15:
//C
this.state = 18;
;
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 1016;BA.debugLine="Log(\"El plano ya está descargado\")";
parent.__c.LogImpl("43538972","El plano ya está descargado",0);
 //BA.debugLineNum = 1017;BA.debugLine="Dim in As Intent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 1018;BA.debugLine="in.Initialize(in.ACTION_VIEW, \"\")";
_in.Initialize(_in.ACTION_VIEW,"");
 //BA.debugLineNum = 1019;BA.debugLine="Starter.Provider.SetFileUriAsIntentData(in, Fi";
parent._starter._provider /*b4a.ldm.fileprovider*/ ._setfileuriasintentdata /*String*/ (_in,_fichero_a_buscar);
 //BA.debugLineNum = 1021;BA.debugLine="in.SetType(\"application/pdf\")";
_in.SetType("application/pdf");
 //BA.debugLineNum = 1022;BA.debugLine="StartActivity(in)";
parent.__c.StartActivity(ba,(Object)(_in.getObject()));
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
this.state = -1;
;
 //BA.debugLineNum = 1028;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _albaran_borrar() throws Exception{
 //BA.debugLineNum = 854;BA.debugLine="Private Sub Albaran_Borrar";
 //BA.debugLineNum = 855;BA.debugLine="L_Albaran.Clear";
_l_albaran._clear();
 //BA.debugLineNum = 856;BA.debugLine="Albaran_Destino.Text=\"\"";
_albaran_destino.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 857;BA.debugLine="LLdM.Clear";
_lldm._clear();
 //BA.debugLineNum = 858;BA.debugLine="LdM_Lineas_Ocultas.Clear";
_ldm_lineas_ocultas.Clear();
 //BA.debugLineNum = 860;BA.debugLine="End Sub";
return "";
}
public String  _albaran_borrar_linea() throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _pnl_albaran = null;
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl_ldm = null;
 //BA.debugLineNum = 834;BA.debugLine="Private Sub Albaran_Borrar_Linea";
 //BA.debugLineNum = 839;BA.debugLine="Dim pnl_Albaran As B4XView = L_Albaran.GetPanel(L";
_pnl_albaran = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl_albaran = _l_albaran._getpanel(_lalbaran_lin_selec);
 //BA.debugLineNum = 840;BA.debugLine="For i=0 To LLdM.Size-1";
{
final int step2 = 1;
final int limit2 = (int) (_lldm._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 841;BA.debugLine="Dim pnl_LdM As B4XView = LLdM.GetPanel(i)";
_pnl_ldm = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl_ldm = _lldm._getpanel(_i);
 //BA.debugLineNum = 842;BA.debugLine="If pnl_LdM.GetView(0).GetView(9).text=pnl_Albara";
if ((_pnl_ldm.GetView((int) (0)).GetView((int) (9)).getText()).equals(_pnl_albaran.GetView((int) (0)).GetView((int) (7)).getText())) { 
 //BA.debugLineNum = 843;BA.debugLine="LLdM_Lin_Selec=i";
_lldm_lin_selec = _i;
 };
 }
};
 //BA.debugLineNum = 846;BA.debugLine="If LLdM_Lin_Selec>=0 Then";
if (_lldm_lin_selec>=0) { 
 //BA.debugLineNum = 847;BA.debugLine="LLdM.AnimationDuration=0	'Hay que poner tiempo d";
_lldm._animationduration = (int) (0);
 //BA.debugLineNum = 848;BA.debugLine="LLdM.ResizeItem(LLdM_Lin_Selec,80dip)";
_lldm._resizeitem(_lldm_lin_selec,__c.DipToCurrent((int) (80)));
 };
 //BA.debugLineNum = 851;BA.debugLine="L_Albaran.RemoveAt(LAlbaran_Lin_Selec)";
_l_albaran._removeat(_lalbaran_lin_selec);
 //BA.debugLineNum = 852;BA.debugLine="ToastMessageShow(\"Linea eliminada\",False)";
__c.ToastMessageShow(BA.ObjectToCharSequence("Linea eliminada"),__c.False);
 //BA.debugLineNum = 853;BA.debugLine="End Sub";
return "";
}
public void  _albaran_comentarios() throws Exception{
ResumableSub_Albaran_Comentarios rsub = new ResumableSub_Albaran_Comentarios(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Albaran_Comentarios extends BA.ResumableSub {
public ResumableSub_Albaran_Comentarios(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
b4a.ldm.b4xdialog _dialog = null;
b4a.ldm.b4xinputtemplate _input = null;
int _result = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 820;BA.debugLine="Dim pnl As B4XView = L_Albaran.GetPanel(LAlbaran_";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._l_albaran._getpanel(parent._lalbaran_lin_selec);
 //BA.debugLineNum = 822;BA.debugLine="Private dialog As B4XDialog";
_dialog = new b4a.ldm.b4xdialog();
 //BA.debugLineNum = 823;BA.debugLine="dialog.Initialize(B4XPages.GetNativeParent(Me))";
_dialog._initialize /*String*/ (ba,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent).getObject())));
 //BA.debugLineNum = 824;BA.debugLine="dialog.Title = \"Cantidad\"";
_dialog._title /*Object*/  = (Object)("Cantidad");
 //BA.debugLineNum = 825;BA.debugLine="Dim input As B4XInputTemplate";
_input = new b4a.ldm.b4xinputtemplate();
 //BA.debugLineNum = 826;BA.debugLine="input.Initialize";
_input._initialize /*String*/ (ba);
 //BA.debugLineNum = 827;BA.debugLine="input.lblTitle.Text = \"Indica la nueva nota\"";
_input._lbltitle /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setText(BA.ObjectToCharSequence("Indica la nueva nota"));
 //BA.debugLineNum = 828;BA.debugLine="input.Text=pnl.GetView(0).GetView(5).text";
_input._text /*String*/  = _pnl.GetView((int) (0)).GetView((int) (5)).getText();
 //BA.debugLineNum = 829;BA.debugLine="Wait For (dialog.ShowTemplate(input, \"OK\", \"\", \"C";
parent.__c.WaitFor("complete", ba, this, _dialog._showtemplate /*anywheresoftware.b4a.keywords.Common.ResumableSubWrapper*/ ((Object)(_input),(Object)("OK"),(Object)(""),(Object)("CANCEL")));
this.state = 5;
return;
case 5:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 830;BA.debugLine="If Result = xui.DialogResponse_Positive Then";
if (true) break;

case 1:
//if
this.state = 4;
if (_result==parent._xui.DialogResponse_Positive) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 831;BA.debugLine="pnl.GetView(0).GetView(5).text=input.text";
_pnl.GetView((int) (0)).GetView((int) (5)).setText(BA.ObjectToCharSequence(_input._text /*String*/ ));
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 833;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _complete(int _result) throws Exception{
}
public void  _albaran_editar() throws Exception{
ResumableSub_Albaran_Editar rsub = new ResumableSub_Albaran_Editar(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Albaran_Editar extends BA.ResumableSub {
public ResumableSub_Albaran_Editar(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
b4a.ldm.b4xdialog _dialog = null;
b4a.ldm.b4xinputtemplate _input = null;
int _result = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 798;BA.debugLine="If LAlbaran_Lin_Selec>=0 Then";
if (true) break;

case 1:
//if
this.state = 14;
if (parent._lalbaran_lin_selec>=0) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 799;BA.debugLine="Private dialog As B4XDialog";
_dialog = new b4a.ldm.b4xdialog();
 //BA.debugLineNum = 800;BA.debugLine="dialog.Initialize(B4XPages.GetNativeParent(Me))";
_dialog._initialize /*String*/ (ba,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent).getObject())));
 //BA.debugLineNum = 801;BA.debugLine="dialog.Title = \"Cantidad\"";
_dialog._title /*Object*/  = (Object)("Cantidad");
 //BA.debugLineNum = 802;BA.debugLine="Dim input As B4XInputTemplate";
_input = new b4a.ldm.b4xinputtemplate();
 //BA.debugLineNum = 803;BA.debugLine="input.Initialize";
_input._initialize /*String*/ (ba);
 //BA.debugLineNum = 804;BA.debugLine="input.lblTitle.Text = \"Indica la nueva cantidad\"";
_input._lbltitle /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setText(BA.ObjectToCharSequence("Indica la nueva cantidad"));
 //BA.debugLineNum = 806;BA.debugLine="Wait For (dialog.ShowTemplate(input, \"OK\", \"\", \"";
parent.__c.WaitFor("complete", ba, this, _dialog._showtemplate /*anywheresoftware.b4a.keywords.Common.ResumableSubWrapper*/ ((Object)(_input),(Object)("OK"),(Object)(""),(Object)("CANCEL")));
this.state = 15;
return;
case 15:
//C
this.state = 4;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 807;BA.debugLine="If Result = xui.DialogResponse_Positive Then";
if (true) break;

case 4:
//if
this.state = 13;
if (_result==parent._xui.DialogResponse_Positive) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 808;BA.debugLine="ToastMessageShow(input.Text,False)";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence(_input._text /*String*/ ),parent.__c.False);
 //BA.debugLineNum = 809;BA.debugLine="If IsNumber(input.Text)=True Then";
if (true) break;

case 7:
//if
this.state = 12;
if (parent.__c.IsNumber(_input._text /*String*/ )==parent.__c.True) { 
this.state = 9;
}else {
this.state = 11;
}if (true) break;

case 9:
//C
this.state = 12;
 //BA.debugLineNum = 811;BA.debugLine="Dim pnl As B4XView = L_Albaran.GetPanel(LAlbar";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._l_albaran._getpanel(parent._lalbaran_lin_selec);
 //BA.debugLineNum = 812;BA.debugLine="pnl.GetView(0).GetView(4).Text = input.Text";
_pnl.GetView((int) (0)).GetView((int) (4)).setText(BA.ObjectToCharSequence(_input._text /*String*/ ));
 if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 814;BA.debugLine="ToastMessageShow(\"El valor que has metido no e";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("El valor que has metido no es númerico. No modifico nada"),parent.__c.False);
 if (true) break;

case 12:
//C
this.state = 13;
;
 if (true) break;

case 13:
//C
this.state = 14;
;
 if (true) break;

case 14:
//C
this.state = -1;
;
 //BA.debugLineNum = 818;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _albaran_guardar_click() throws Exception{
ResumableSub_Albaran_Guardar_Click rsub = new ResumableSub_Albaran_Guardar_Click(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Albaran_Guardar_Click extends BA.ResumableSub {
public ResumableSub_Albaran_Guardar_Click(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
String _hoy = "";
String _consulta = "";
b4a.ldm.httpjob _job = null;
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
anywheresoftware.b4a.objects.collections.List _lista_albaran = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
int _num_albaran = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
int _i = 0;
int _entrega = 0;
int _entregado_final = 0;
int _pendiente_final = 0;
int step33;
int limit33;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 668;BA.debugLine="If Albaran_Destino.Text<>\"\" Then";
if (true) break;

case 1:
//if
this.state = 54;
if ((parent._albaran_destino.getText()).equals("") == false) { 
this.state = 3;
}else {
this.state = 53;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 669;BA.debugLine="DateTime.DateFormat=\"yyyy-MM-dd hh:mm:ss\"";
parent.__c.DateTime.setDateFormat("yyyy-MM-dd hh:mm:ss");
 //BA.debugLineNum = 670;BA.debugLine="Dim Hoy As String =DateTime.Date(DateTime.Now)";
_hoy = parent.__c.DateTime.Date(parent.__c.DateTime.getNow());
 //BA.debugLineNum = 672;BA.debugLine="Dim Consulta As String=\"SELECT MAX(Num_Mov) As M";
_consulta = "SELECT MAX(Num_Mov) As MAXMov FROM "+parent._starter._bd_movs_cabecera /*String*/ ;
 //BA.debugLineNum = 673;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 674;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 675;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", Co";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 676;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 55;
return;
case 55:
//C
this.state = 4;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 677;BA.debugLine="If job.Success Then";
if (true) break;

case 4:
//if
this.state = 7;
if (_job._success /*boolean*/ ) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 678;BA.debugLine="Dim parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 679;BA.debugLine="parser.Initialize(job.GetString)";
_parser.Initialize(_job._getstring /*String*/ ());
 //BA.debugLineNum = 680;BA.debugLine="Log(\"Response from server: \" & job.GetString)";
parent.__c.LogImpl("42686989","Response from server: "+_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 681;BA.debugLine="Dim Lista_Albaran As List";
_lista_albaran = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 682;BA.debugLine="Lista_Albaran.Initialize";
_lista_albaran.Initialize();
 //BA.debugLineNum = 683;BA.debugLine="Lista_Albaran = parser.NextArray";
_lista_albaran = _parser.NextArray();
 //BA.debugLineNum = 684;BA.debugLine="Dim m As Map = Lista_Albaran.Get(0)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lista_albaran.Get((int) (0))));
 //BA.debugLineNum = 685;BA.debugLine="Dim Num_Albaran As Int=m.Get(\"MAXMov\")+1";
_num_albaran = (int) ((double)(BA.ObjectToNumber(_m.Get((Object)("MAXMov"))))+1);
 if (true) break;

case 7:
//C
this.state = 8;
;
 //BA.debugLineNum = 688;BA.debugLine="Dim pnl As B4XView = L_Albaran.GetPanel(0)";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._l_albaran._getpanel((int) (0));
 //BA.debugLineNum = 689;BA.debugLine="Dim Consulta As String=\"INSERT INTO \" & Starter.";
_consulta = "INSERT INTO "+parent._starter._bd_movs_cabecera /*String*/ +" (Num_Mov,Obra, Tipo,Destino,Fecha,Entregado_por,Entregado_Nombre,Nota_Cabecera) VALUES ";
 //BA.debugLineNum = 690;BA.debugLine="Consulta=Consulta & \"(\" & Num_Albaran & \",'\" & p";
_consulta = _consulta+"("+BA.NumberToString(_num_albaran)+",'"+_pnl.GetView((int) (0)).GetView((int) (1)).getText()+"','Salida','"+parent._albaran_destino.getText()+"','"+_hoy+"','"+parent._ppal_num_usuario.getText()+"','','')";
 //BA.debugLineNum = 691;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("42687000",_consulta,0);
 //BA.debugLineNum = 692;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 693;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 694;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", Co";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 695;BA.debugLine="Wait For (job) JobDone(job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 56;
return;
case 56:
//C
this.state = 8;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 696;BA.debugLine="If job.Success Then";
if (true) break;

case 8:
//if
this.state = 13;
if (_job._success /*boolean*/ ) { 
this.state = 10;
}else {
this.state = 12;
}if (true) break;

case 10:
//C
this.state = 13;
 //BA.debugLineNum = 697;BA.debugLine="Log(\"Insertar cabecera correcto\")";
parent.__c.LogImpl("42687006","Insertar cabecera correcto",0);
 if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 699;BA.debugLine="Log(\"Insertar cabecera fallido\")";
parent.__c.LogImpl("42687008","Insertar cabecera fallido",0);
 if (true) break;

case 13:
//C
this.state = 14;
;
 //BA.debugLineNum = 701;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 704;BA.debugLine="For i=0 To L_Albaran.Size-1";
if (true) break;

case 14:
//for
this.state = 51;
step33 = 1;
limit33 = (int) (parent._l_albaran._getsize()-1);
_i = (int) (0) ;
this.state = 57;
if (true) break;

case 57:
//C
this.state = 51;
if ((step33 > 0 && _i <= limit33) || (step33 < 0 && _i >= limit33)) this.state = 16;
if (true) break;

case 58:
//C
this.state = 57;
_i = ((int)(0 + _i + step33)) ;
if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 705;BA.debugLine="pnl= L_Albaran.GetPanel(i)";
_pnl = parent._l_albaran._getpanel(_i);
 //BA.debugLineNum = 706;BA.debugLine="Consulta =\"INSERT INTO \" & Starter.BD_Movs_Lin";
_consulta = "INSERT INTO "+parent._starter._bd_movs_lineas /*String*/ +" (Num_Mov, Linea_LdM,Linea_Mov,Categoria,Referencia,Descripcion,Cantidad,Nota_Linea,Imagen1,Imagen2) VALUES ";
 //BA.debugLineNum = 707;BA.debugLine="Consulta=Consulta & \"(\" & Num_Albaran & \",'\"  &";
_consulta = _consulta+"("+BA.NumberToString(_num_albaran)+",'"+_pnl.GetView((int) (0)).GetView((int) (7)).getText()+"',"+BA.NumberToString(_i)+",'";
 //BA.debugLineNum = 708;BA.debugLine="Consulta=Consulta  & pnl.GetView(0).GetView(2).";
_consulta = _consulta+_pnl.GetView((int) (0)).GetView((int) (2)).getText()+"','"+_pnl.GetView((int) (0)).GetView((int) (3)).getText()+"','"+_pnl.GetView((int) (0)).GetView((int) (0)).getText()+"',"+_pnl.GetView((int) (0)).GetView((int) (4)).getText()+",'"+_pnl.GetView((int) (0)).GetView((int) (5)).getText()+"','','')";
 //BA.debugLineNum = 709;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("42687018",_consulta,0);
 //BA.debugLineNum = 710;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 711;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 712;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", C";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 713;BA.debugLine="Wait For (job) JobDone(job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 59;
return;
case 59:
//C
this.state = 17;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 714;BA.debugLine="If job.Success Then";
if (true) break;

case 17:
//if
this.state = 22;
if (_job._success /*boolean*/ ) { 
this.state = 19;
}else {
this.state = 21;
}if (true) break;

case 19:
//C
this.state = 22;
 //BA.debugLineNum = 715;BA.debugLine="Log(\"Insertar linea correcto\")";
parent.__c.LogImpl("42687024","Insertar linea correcto",0);
 if (true) break;

case 21:
//C
this.state = 22;
 //BA.debugLineNum = 717;BA.debugLine="Log(\"Insertar linea fallido\")";
parent.__c.LogImpl("42687026","Insertar linea fallido",0);
 if (true) break;

case 22:
//C
this.state = 23;
;
 //BA.debugLineNum = 719;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 722;BA.debugLine="If pnl.GetView(0).GetView(7).Text>0 Then		'El I";
if (true) break;

case 23:
//if
this.state = 50;
if ((double)(Double.parseDouble(_pnl.GetView((int) (0)).GetView((int) (7)).getText()))>0) { 
this.state = 25;
}if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 723;BA.debugLine="Log(\"Actualizando cantidad de la LdM\")";
parent.__c.LogImpl("42687032","Actualizando cantidad de la LdM",0);
 //BA.debugLineNum = 724;BA.debugLine="Dim Entrega As Int=0";
_entrega = (int) (0);
 //BA.debugLineNum = 725;BA.debugLine="If pnl.GetView(0).GetView(4).Text<>Null Then E";
if (true) break;

case 26:
//if
this.state = 31;
if (_pnl.GetView((int) (0)).GetView((int) (4)).getText()!= null) { 
this.state = 28;
;}if (true) break;

case 28:
//C
this.state = 31;
_entrega = (int)(Double.parseDouble(_pnl.GetView((int) (0)).GetView((int) (4)).getText()));
if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 726;BA.debugLine="Log(Entrega)";
parent.__c.LogImpl("42687035",BA.NumberToString(_entrega),0);
 //BA.debugLineNum = 727;BA.debugLine="Dim Entregado_Final As Int=0";
_entregado_final = (int) (0);
 //BA.debugLineNum = 728;BA.debugLine="If pnl.GetView(0).GetView(9).Text<>Null Then E";
if (true) break;

case 32:
//if
this.state = 37;
if (_pnl.GetView((int) (0)).GetView((int) (9)).getText()!= null) { 
this.state = 34;
;}if (true) break;

case 34:
//C
this.state = 37;
_entregado_final = (int)(Double.parseDouble(_pnl.GetView((int) (0)).GetView((int) (9)).getText()));
if (true) break;

case 37:
//C
this.state = 38;
;
 //BA.debugLineNum = 729;BA.debugLine="Log(Entregado_Final)";
parent.__c.LogImpl("42687038",BA.NumberToString(_entregado_final),0);
 //BA.debugLineNum = 730;BA.debugLine="Entregado_Final= Entregado_Final+Entrega		'Ent";
_entregado_final = (int) (_entregado_final+_entrega);
 //BA.debugLineNum = 732;BA.debugLine="Dim Pendiente_Final As Int=0";
_pendiente_final = (int) (0);
 //BA.debugLineNum = 733;BA.debugLine="If pnl.GetView(0).GetView(8).Text <>Null Then";
if (true) break;

case 38:
//if
this.state = 43;
if (_pnl.GetView((int) (0)).GetView((int) (8)).getText()!= null) { 
this.state = 40;
;}if (true) break;

case 40:
//C
this.state = 43;
_pendiente_final = (int)(Double.parseDouble(_pnl.GetView((int) (0)).GetView((int) (8)).getText()));
if (true) break;

case 43:
//C
this.state = 44;
;
 //BA.debugLineNum = 734;BA.debugLine="Pendiente_Final=Pendiente_Final-Entrega		'Pend";
_pendiente_final = (int) (_pendiente_final-_entrega);
 //BA.debugLineNum = 735;BA.debugLine="Log(Pendiente_Final)";
parent.__c.LogImpl("42687044",BA.NumberToString(_pendiente_final),0);
 //BA.debugLineNum = 736;BA.debugLine="Consulta=\"UPDATE \" & Starter.BD_LdM & \" SET En";
_consulta = "UPDATE "+parent._starter._bd_ldm /*String*/ +" SET Entregado="+BA.NumberToString(_entregado_final)+",Pendiente="+BA.NumberToString(_pendiente_final)+" WHERE Id="+_pnl.GetView((int) (0)).GetView((int) (7)).getText();
 //BA.debugLineNum = 737;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("42687046",_consulta,0);
 //BA.debugLineNum = 739;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 740;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 741;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\",";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 742;BA.debugLine="Wait For (job) JobDone(job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 60;
return;
case 60:
//C
this.state = 44;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 743;BA.debugLine="If job.Success Then";
if (true) break;

case 44:
//if
this.state = 49;
if (_job._success /*boolean*/ ) { 
this.state = 46;
}else {
this.state = 48;
}if (true) break;

case 46:
//C
this.state = 49;
 //BA.debugLineNum = 744;BA.debugLine="Log(\"Editar cantidad correcto\")";
parent.__c.LogImpl("42687053","Editar cantidad correcto",0);
 if (true) break;

case 48:
//C
this.state = 49;
 //BA.debugLineNum = 746;BA.debugLine="Log(\"Editar cantidad fallido\")";
parent.__c.LogImpl("42687055","Editar cantidad fallido",0);
 if (true) break;

case 49:
//C
this.state = 50;
;
 //BA.debugLineNum = 748;BA.debugLine="job.Release";
_job._release /*String*/ ();
 if (true) break;

case 50:
//C
this.state = 58;
;
 if (true) break;
if (true) break;

case 51:
//C
this.state = 54;
;
 //BA.debugLineNum = 751;BA.debugLine="Albaran_Borrar";
parent._albaran_borrar();
 //BA.debugLineNum = 752;BA.debugLine="ToastMessageShow(\"Albaran introducido con éxito.";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Albaran introducido con éxito. Ya puedes ir a un ordenador a imprimirlo"),parent.__c.True);
 if (true) break;

case 53:
//C
this.state = 54;
 //BA.debugLineNum = 754;BA.debugLine="ToastMessageShow(\"Debes indicar un destino ante";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Debes indicar un destino antes de seguir"),parent.__c.False);
 if (true) break;

case 54:
//C
this.state = -1;
;
 //BA.debugLineNum = 756;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _jobdone(b4a.ldm.httpjob _job) throws Exception{
}
public String  _as_tabmenuadvanced1_tabclick(int _index) throws Exception{
 //BA.debugLineNum = 226;BA.debugLine="Private Sub AS_TabMenuAdvanced1_TabClick (Index As";
 //BA.debugLineNum = 227;BA.debugLine="If Index=0 Then		'Tabla LdM";
if (_index==0) { 
 //BA.debugLineNum = 228;BA.debugLine="Panel_Albaran.Visible=False";
_panel_albaran.setVisible(__c.False);
 //BA.debugLineNum = 229;BA.debugLine="Panel_Manual.Visible=False";
_panel_manual.setVisible(__c.False);
 //BA.debugLineNum = 230;BA.debugLine="Panel_LdM.Visible=True";
_panel_ldm.setVisible(__c.True);
 //BA.debugLineNum = 231;BA.debugLine="Panel_Articulos.Visible=False";
_panel_articulos.setVisible(__c.False);
 //BA.debugLineNum = 232;BA.debugLine="Panel_Lista_Albaranes.Visible=False";
_panel_lista_albaranes.setVisible(__c.False);
 }else if(_index==1) { 
 //BA.debugLineNum = 234;BA.debugLine="Panel_Albaran.Visible=False";
_panel_albaran.setVisible(__c.False);
 //BA.debugLineNum = 235;BA.debugLine="Panel_Manual.Visible=False";
_panel_manual.setVisible(__c.False);
 //BA.debugLineNum = 236;BA.debugLine="Panel_LdM.Visible=False";
_panel_ldm.setVisible(__c.False);
 //BA.debugLineNum = 237;BA.debugLine="Panel_Articulos.Visible=True";
_panel_articulos.setVisible(__c.True);
 //BA.debugLineNum = 238;BA.debugLine="Panel_Lista_Albaranes.Visible=False";
_panel_lista_albaranes.setVisible(__c.False);
 }else if(_index==2) { 
 //BA.debugLineNum = 240;BA.debugLine="Panel_Albaran.Visible=False";
_panel_albaran.setVisible(__c.False);
 //BA.debugLineNum = 241;BA.debugLine="Panel_Manual.Visible=True";
_panel_manual.setVisible(__c.True);
 //BA.debugLineNum = 242;BA.debugLine="Panel_Articulos.Visible=False";
_panel_articulos.setVisible(__c.False);
 //BA.debugLineNum = 243;BA.debugLine="Panel_LdM.Visible=False";
_panel_ldm.setVisible(__c.False);
 //BA.debugLineNum = 244;BA.debugLine="Panel_Lista_Albaranes.Visible=False";
_panel_lista_albaranes.setVisible(__c.False);
 }else if(_index==3) { 
 //BA.debugLineNum = 246;BA.debugLine="Panel_Albaran.Visible=True";
_panel_albaran.setVisible(__c.True);
 //BA.debugLineNum = 247;BA.debugLine="Panel_Manual.Visible=False";
_panel_manual.setVisible(__c.False);
 //BA.debugLineNum = 248;BA.debugLine="Panel_Articulos.Visible=False";
_panel_articulos.setVisible(__c.False);
 //BA.debugLineNum = 249;BA.debugLine="Panel_LdM.Visible=False";
_panel_ldm.setVisible(__c.False);
 //BA.debugLineNum = 250;BA.debugLine="Panel_Lista_Albaranes.Visible=False";
_panel_lista_albaranes.setVisible(__c.False);
 //BA.debugLineNum = 251;BA.debugLine="Panel_Articulos.Visible=False";
_panel_articulos.setVisible(__c.False);
 //BA.debugLineNum = 252;BA.debugLine="AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue=0";
_as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/  = BA.NumberToString(0);
 //BA.debugLineNum = 253;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
_as_tabmenuadvanced1._refresh /*String*/ ();
 }else if(_index==4) { 
 //BA.debugLineNum = 255;BA.debugLine="Panel_Albaran.Visible=False";
_panel_albaran.setVisible(__c.False);
 //BA.debugLineNum = 256;BA.debugLine="Panel_Manual.Visible=False";
_panel_manual.setVisible(__c.False);
 //BA.debugLineNum = 257;BA.debugLine="Panel_Articulos.Visible=False";
_panel_articulos.setVisible(__c.False);
 //BA.debugLineNum = 258;BA.debugLine="Panel_LdM.Visible=False";
_panel_ldm.setVisible(__c.False);
 //BA.debugLineNum = 259;BA.debugLine="Panel_Lista_Albaranes.Visible=True";
_panel_lista_albaranes.setVisible(__c.True);
 };
 //BA.debugLineNum = 261;BA.debugLine="Log(\"TabClick: \" & Index)";
__c.LogImpl("41835043","TabClick: "+BA.NumberToString(_index),0);
 //BA.debugLineNum = 262;BA.debugLine="End Sub";
return "";
}
public void  _b4xpage_appear() throws Exception{
ResumableSub_B4XPage_Appear rsub = new ResumableSub_B4XPage_Appear(this);
rsub.resume(ba, null);
}
public static class ResumableSub_B4XPage_Appear extends BA.ResumableSub {
public ResumableSub_B4XPage_Appear(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
anywheresoftware.b4a.objects.drawable.BitmapDrawable _bd = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = -1;
 //BA.debugLineNum = 289;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 1;
return;
case 1:
//C
this.state = -1;
;
 //BA.debugLineNum = 290;BA.debugLine="B4XPages.GetManager.ActionBar.RunMethod(\"setDispl";
parent._b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._actionbar /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("setDisplayHomeAsUpEnabled",new Object[]{(Object)(parent.__c.True)});
 //BA.debugLineNum = 291;BA.debugLine="Dim bd As BitmapDrawable";
_bd = new anywheresoftware.b4a.objects.drawable.BitmapDrawable();
 //BA.debugLineNum = 292;BA.debugLine="bd.Initialize(HamburgerIcon)";
_bd.Initialize((android.graphics.Bitmap)(parent._hamburgericon.getObject()));
 //BA.debugLineNum = 293;BA.debugLine="B4XPages.GetManager.ActionBar.RunMethod(\"setHomeA";
parent._b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._actionbar /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("setHomeAsUpIndicator",new Object[]{(Object)(_bd.getObject())});
 //BA.debugLineNum = 295;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _b4xpage_closerequest() throws Exception{
ResumableSub_B4XPage_CloseRequest rsub = new ResumableSub_B4XPage_CloseRequest(this);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_B4XPage_CloseRequest extends BA.ResumableSub {
public ResumableSub_B4XPage_CloseRequest(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;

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
 //BA.debugLineNum = 275;BA.debugLine="If Ppal.ActionBarHomeClicked Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._ppal._actionbarhomeclicked /*boolean*/ ) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 276;BA.debugLine="Drawer.LeftOpen = Not(Drawer.LeftOpen)";
parent._drawer._setleftopen /*boolean*/ (parent.__c.Not(parent._drawer._getleftopen /*boolean*/ ()));
 //BA.debugLineNum = 277;BA.debugLine="Return False";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.False));return;};
 if (true) break;
;
 //BA.debugLineNum = 280;BA.debugLine="If Drawer.LeftOpen Then";

case 4:
//if
this.state = 7;
if (parent._drawer._getleftopen /*boolean*/ ()) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 281;BA.debugLine="Drawer.LeftOpen = False";
parent._drawer._setleftopen /*boolean*/ (parent.__c.False);
 //BA.debugLineNum = 282;BA.debugLine="Return False";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.False));return;};
 if (true) break;

case 7:
//C
this.state = -1;
;
 //BA.debugLineNum = 285;BA.debugLine="Return True";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.True));return;};
 //BA.debugLineNum = 286;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
ResumableSub_B4XPage_Created rsub = new ResumableSub_B4XPage_Created(this,_root1);
rsub.resume(ba, null);
}
public static class ResumableSub_B4XPage_Created extends BA.ResumableSub {
public ResumableSub_B4XPage_Created(b4a.ldm.b4xmainpage parent,anywheresoftware.b4a.objects.B4XViewWrapper _root1) {
this.parent = parent;
this._root1 = _root1;
}
b4a.ldm.b4xmainpage parent;
anywheresoftware.b4a.objects.B4XViewWrapper _root1;
String[] _categorias = null;
int _i = 0;
String _permission = "";
boolean _result = false;
boolean _resultado = false;
anywheresoftware.b4a.objects.collections.List _lista = null;
int step21;
int limit21;
int step35;
int limit35;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 150;BA.debugLine="Root = Root1";
parent._root = _root1;
 //BA.debugLineNum = 152;BA.debugLine="Drawer.Initialize(Me, \"Drawer\", Root, 250dip)";
parent._drawer._initialize /*String*/ (ba,parent,"Drawer",parent._root,parent.__c.DipToCurrent((int) (250)));
 //BA.debugLineNum = 153;BA.debugLine="Drawer.CenterPanel.LoadLayout(\"Menu_Ppal\")";
parent._drawer._getcenterpanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().LoadLayout("Menu_Ppal",ba);
 //BA.debugLineNum = 154;BA.debugLine="Drawer.LeftPanel.LoadLayout(\"Menu_Lateral\")";
parent._drawer._getleftpanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().LoadLayout("Menu_Lateral",ba);
 //BA.debugLineNum = 155;BA.debugLine="HamburgerIcon = xui.LoadBitmapResize(File.DirAsse";
parent._hamburgericon = parent._xui.LoadBitmapResize(parent.__c.File.getDirAssets(),"hamburger.png",parent.__c.DipToCurrent((int) (32)),parent.__c.DipToCurrent((int) (32)),parent.__c.True);
 //BA.debugLineNum = 156;BA.debugLine="B4XPages.SetTitle(Me,\"Crear albarán\")";
parent._b4xpages._settitle /*String*/ (ba,parent,(Object)("Crear albarán"));
 //BA.debugLineNum = 157;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"LdM\",xui.LoadBitmap(F";
parent._as_tabmenuadvanced1._addtab /*String*/ ("LdM",parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"lista.png"),parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"lista.png"));
 //BA.debugLineNum = 158;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Articulos\",xui.LoadBi";
parent._as_tabmenuadvanced1._addtab /*String*/ ("Articulos",parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"almacen.png"),parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"almacen.png"));
 //BA.debugLineNum = 159;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Manual\",xui.LoadBitma";
parent._as_tabmenuadvanced1._addtab /*String*/ ("Manual",parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"mano.png"),parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"mano.png"));
 //BA.debugLineNum = 160;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Albaran\",xui.LoadBitm";
parent._as_tabmenuadvanced1._addtab /*String*/ ("Albaran",parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"lista_selec.png"),parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"lista_selec.png"));
 //BA.debugLineNum = 161;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Listado\",xui.LoadBitm";
parent._as_tabmenuadvanced1._addtab /*String*/ ("Listado",parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"Lista-Albaran.png"),parent._xui.LoadBitmap(parent.__c.File.getDirAssets(),"Lista-Albaran.png"));
 //BA.debugLineNum = 162;BA.debugLine="AS_TabMenuAdvanced1.GetTab(3).xBadgeProperties.Ba";
parent._as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xBadgeProperties /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_badgeproperties*/ .BackgroundColor /*int*/  = parent.__c.Colors.Red;
 //BA.debugLineNum = 163;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
parent._as_tabmenuadvanced1._refresh /*String*/ ();
 //BA.debugLineNum = 172;BA.debugLine="MenuPop_Config";
parent._menupop_config();
 //BA.debugLineNum = 173;BA.debugLine="Ppal_Num_Usuario.Text=Ppal.Num_Usuario";
parent._ppal_num_usuario.setText(BA.ObjectToCharSequence(parent._ppal._num_usuario /*String*/ ));
 //BA.debugLineNum = 176;BA.debugLine="LdM_Lineas_Ocultas.Initialize";
parent._ldm_lineas_ocultas.Initialize();
 //BA.debugLineNum = 177;BA.debugLine="Inicializar_Textos";
parent._inicializar_textos();
 //BA.debugLineNum = 181;BA.debugLine="Ppal_Categoria.ItemProperties.xFont=xui.CreateDef";
parent._ppal_categoria._getitemproperties /*b4a.ldm.as_selectionlist._as_selectionlist_itemproperties*/ ().xFont /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = parent._xui.CreateDefaultFont((float) (12));
 //BA.debugLineNum = 182;BA.debugLine="Ppal_Categoria.ItemProperties.Height=100";
parent._ppal_categoria._getitemproperties /*b4a.ldm.as_selectionlist._as_selectionlist_itemproperties*/ ().Height /*float*/  = (float) (100);
 //BA.debugLineNum = 183;BA.debugLine="Dim categorias() As String = Array As String(\"EQ\"";
_categorias = new String[]{"EQ","CORT.ESP","PERFILTUBO","MECANIZADO","CONT.PARTS","COMERCIAL","ST","TORN","AISLAMIENT","GOMAS","MADERA","MARCAS","PINTURA"};
 //BA.debugLineNum = 184;BA.debugLine="For i = 0 To categorias.Length - 1";
if (true) break;

case 1:
//for
this.state = 4;
step21 = 1;
limit21 = (int) (_categorias.length-1);
_i = (int) (0) ;
this.state = 13;
if (true) break;

case 13:
//C
this.state = 4;
if ((step21 > 0 && _i <= limit21) || (step21 < 0 && _i >= limit21)) this.state = 3;
if (true) break;

case 14:
//C
this.state = 13;
_i = ((int)(0 + _i + step21)) ;
if (true) break;

case 3:
//C
this.state = 14;
 //BA.debugLineNum = 185;BA.debugLine="Ppal_Categoria.AddItem(categorias(i),Null, i + 1";
parent._ppal_categoria._additem /*b4a.ldm.as_selectionlist._as_selectionlist_item*/ (_categorias[_i],(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper(), (android.graphics.Bitmap)(parent.__c.Null)),(Object)(_i+1));
 if (true) break;
if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 190;BA.debugLine="Ppal_Orden.AddAll(Array As String(\"LDM\",\"COD. PIE";
parent._ppal_orden.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"LDM","COD. PIEZA","DESCRIPCION","DESTINO","ESPESOR","MATERIAL"}));
 //BA.debugLineNum = 193;BA.debugLine="Ppal_Orden.SelectedIndex=0";
parent._ppal_orden.setSelectedIndex((int) (0));
 //BA.debugLineNum = 195;BA.debugLine="rp.CheckAndRequest(rp.PERMISSION_WRITE_EXTERNAL_S";
parent._rp.CheckAndRequest(ba,parent._rp.PERMISSION_WRITE_EXTERNAL_STORAGE);
 //BA.debugLineNum = 196;BA.debugLine="Wait For Activity_PermissionResult (Permission As";
parent.__c.WaitFor("activity_permissionresult", ba, this, null);
this.state = 15;
return;
case 15:
//C
this.state = 5;
_permission = (String) result[0];
_result = (Boolean) result[1];
;
 //BA.debugLineNum = 197;BA.debugLine="If Not(rp.Check(rp.PERMISSION_CAMERA)) Then";
if (true) break;

case 5:
//if
this.state = 8;
if (parent.__c.Not(parent._rp.Check(parent._rp.PERMISSION_CAMERA))) { 
this.state = 7;
}if (true) break;

case 7:
//C
this.state = 8;
 //BA.debugLineNum = 198;BA.debugLine="rp.CheckAndRequest(rp.PERMISSION_CAMERA)";
parent._rp.CheckAndRequest(ba,parent._rp.PERMISSION_CAMERA);
 //BA.debugLineNum = 199;BA.debugLine="Wait For Activity_PermissionResult (Permission A";
parent.__c.WaitFor("activity_permissionresult", ba, this, null);
this.state = 16;
return;
case 16:
//C
this.state = 8;
_permission = (String) result[0];
_resultado = (Boolean) result[1];
;
 if (true) break;

case 8:
//C
this.state = 9;
;
 //BA.debugLineNum = 203;BA.debugLine="Dim Lista As List";
_lista = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 204;BA.debugLine="Lista.Initialize";
_lista.Initialize();
 //BA.debugLineNum = 205;BA.debugLine="Lista = File.ListFiles(Starter.Provider.SharedFol";
_lista = parent.__c.File.ListFiles(parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ );
 //BA.debugLineNum = 206;BA.debugLine="For i=Lista.Size-1 To 0 Step -1";
if (true) break;

case 9:
//for
this.state = 12;
step35 = -1;
limit35 = (int) (0);
_i = (int) (_lista.getSize()-1) ;
this.state = 17;
if (true) break;

case 17:
//C
this.state = 12;
if ((step35 > 0 && _i <= limit35) || (step35 < 0 && _i >= limit35)) this.state = 11;
if (true) break;

case 18:
//C
this.state = 17;
_i = ((int)(0 + _i + step35)) ;
if (true) break;

case 11:
//C
this.state = 18;
 //BA.debugLineNum = 207;BA.debugLine="Log(Lista.Get(i))";
parent.__c.LogImpl("41703994",BA.ObjectToString(_lista.Get(_i)),0);
 //BA.debugLineNum = 208;BA.debugLine="File.Delete(Starter.Provider.SharedFolder,Lista.";
parent.__c.File.Delete(parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,BA.ObjectToString(_lista.Get(_i)));
 if (true) break;
if (true) break;

case 12:
//C
this.state = -1;
;
 //BA.debugLineNum = 210;BA.debugLine="Log(File.ListFiles(Starter.Provider.SharedFolder)";
parent.__c.LogImpl("41703997",BA.NumberToString(parent.__c.File.ListFiles(parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ).getSize()),0);
 //BA.debugLineNum = 213;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _activity_permissionresult(String _permission,boolean _result) throws Exception{
}
public String  _b4xpage_disappear() throws Exception{
 //BA.debugLineNum = 296;BA.debugLine="Private Sub B4XPage_Disappear";
 //BA.debugLineNum = 298;BA.debugLine="B4XPages.GetManager.ActionBar.RunMethod(\"setHomeA";
_b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._actionbar /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("setHomeAsUpIndicator",new Object[]{(Object)(0)});
 //BA.debugLineNum = 300;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_foreground() throws Exception{
 //BA.debugLineNum = 266;BA.debugLine="Private Sub B4XPage_Foreground";
 //BA.debugLineNum = 269;BA.debugLine="Ppal.Num_Usuario=Ppal.kvs.Get(\"Num_Usuario\")";
_ppal._num_usuario /*String*/  = BA.ObjectToString(_ppal._kvs /*b4a.ldm.keyvaluestore*/ ._get /*Object*/ ("Num_Usuario"));
 //BA.debugLineNum = 270;BA.debugLine="Ppal_Num_Usuario.Text=Ppal.kvs.Get(\"Num_Usuario\")";
_ppal_num_usuario.setText(BA.ObjectToCharSequence(_ppal._kvs /*b4a.ldm.keyvaluestore*/ ._get /*Object*/ ("Num_Usuario")));
 //BA.debugLineNum = 271;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_resize(int _width,int _height) throws Exception{
 //BA.debugLineNum = 301;BA.debugLine="Private Sub B4XPage_Resize (Width As Int, Height A";
 //BA.debugLineNum = 302;BA.debugLine="Drawer.Resize(Width, Height)";
_drawer._resize /*String*/ (_width,_height);
 //BA.debugLineNum = 303;BA.debugLine="End Sub";
return "";
}
public String  _btnsalir_click() throws Exception{
 //BA.debugLineNum = 632;BA.debugLine="Private Sub BtnSalir_Click";
 //BA.debugLineNum = 633;BA.debugLine="B4XPages.GetNativeParent(Me).Finish";
_b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,this).Finish();
 //BA.debugLineNum = 634;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 8;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 9;BA.debugLine="Private Root As B4XView";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 11;BA.debugLine="Private pop As ASPopupMenu";
_pop = new b4a.ldm.aspopupmenu();
 //BA.debugLineNum = 12;BA.debugLine="Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced";
_as_tabmenuadvanced1 = new b4a.ldm.as_tabmenuadvanced();
 //BA.debugLineNum = 14;BA.debugLine="Dim sf As StringFunctions";
_sf = new adr.stringfunctions.stringfunctions();
 //BA.debugLineNum = 15;BA.debugLine="Private Drawer As B4XDrawer";
_drawer = new b4a.ldm.b4xdrawer();
 //BA.debugLineNum = 17;BA.debugLine="Private HamburgerIcon As B4XBitmap";
_hamburgericon = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
 //BA.debugLineNum = 27;BA.debugLine="Dim phone As Phone";
_phone = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 28;BA.debugLine="Dim rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 31;BA.debugLine="Private Ppal_Num_Usuario As B4XView";
_ppal_num_usuario = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 32;BA.debugLine="Dim LdM_Lineas_Ocultas As List";
_ldm_lineas_ocultas = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 34;BA.debugLine="Private Panel_LdM As B4XView";
_panel_ldm = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 35;BA.debugLine="Private Panel_Albaran As B4XView";
_panel_albaran = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 37;BA.debugLine="Private Ppal_Obra As B4XView";
_ppal_obra = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 38;BA.debugLine="Private Ppal_Orden As Spinner";
_ppal_orden = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 39;BA.debugLine="Private Ppal_Categoria As AS_SelectionList";
_ppal_categoria = new b4a.ldm.as_selectionlist();
 //BA.debugLineNum = 40;BA.debugLine="Private Ppal_Destino As Spinner";
_ppal_destino = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 43;BA.debugLine="Private LLdM As CustomListView";
_lldm = new b4a.example3.customlistview();
 //BA.debugLineNum = 44;BA.debugLine="Private LL_Id As B4XView";
_ll_id = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 45;BA.debugLine="Private LL_Clasif As B4XView";
_ll_clasif = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 46;BA.debugLine="Private LL_Comentarios As B4XView";
_ll_comentarios = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 47;BA.debugLine="Private LL_Descripcion As B4XView";
_ll_descripcion = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 48;BA.debugLine="Private LL_Medidas As B4XView";
_ll_medidas = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 49;BA.debugLine="Private LL_Obra As B4XView";
_ll_obra = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 50;BA.debugLine="Private LL_Orden As B4XView";
_ll_orden = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 51;BA.debugLine="Private LL_Panel As B4XView";
_ll_panel = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 52;BA.debugLine="Private LL_Plano As B4XView";
_ll_plano = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 53;BA.debugLine="Private LL_Pos As B4XView";
_ll_pos = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 54;BA.debugLine="Private LL_Entregado As B4XView";
_ll_entregado = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 55;BA.debugLine="Private LL_Pendiente As B4XView";
_ll_pendiente = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 56;BA.debugLine="Private LL_Total As B4XView";
_ll_total = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 58;BA.debugLine="Dim LLdM_Lin_Selec As Int=0";
_lldm_lin_selec = (int) (0);
 //BA.debugLineNum = 61;BA.debugLine="Private L_Albaran As CustomListView";
_l_albaran = new b4a.example3.customlistview();
 //BA.debugLineNum = 62;BA.debugLine="Private Ppal_LdM_Filtrar As Button";
_ppal_ldm_filtrar = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 63;BA.debugLine="Private LAlbaran_Id As B4XView";
_lalbaran_id = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 64;BA.debugLine="Private Ppal_LdM_Selecionar As B4XView";
_ppal_ldm_selecionar = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 65;BA.debugLine="Private LAlbaran_Cantidad As B4XView";
_lalbaran_cantidad = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 66;BA.debugLine="Private LAlbaran_Clasif As B4XView";
_lalbaran_clasif = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 67;BA.debugLine="Private LAlbaran_Comentarios As B4XView";
_lalbaran_comentarios = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 68;BA.debugLine="Private LAlbaran_Descripcion As B4XView";
_lalbaran_descripcion = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 69;BA.debugLine="Private LAlbaran_Obra As B4XView";
_lalbaran_obra = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 70;BA.debugLine="Private LAlbaran_Orden As B4XView";
_lalbaran_orden = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 71;BA.debugLine="Private LAlbaran_Plano As B4XView";
_lalbaran_plano = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 72;BA.debugLine="Private LAlbaran_LL_Entregado As B4XView";
_lalbaran_ll_entregado = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 73;BA.debugLine="Private LAlbaran_LL_Pendiente As B4XView";
_lalbaran_ll_pendiente = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 74;BA.debugLine="Dim LAlbaran_Lin_Selec As Int=0";
_lalbaran_lin_selec = (int) (0);
 //BA.debugLineNum = 76;BA.debugLine="Private BtnSalir As B4XView";
_btnsalir = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 81;BA.debugLine="Private Albaran_Guardar As Button";
_albaran_guardar = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 82;BA.debugLine="Private Albaran_Destino As B4XView";
_albaran_destino = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 89;BA.debugLine="Private Manual_Obra As B4XView";
_manual_obra = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 90;BA.debugLine="Private Manual_Cod_Pieza As B4XView";
_manual_cod_pieza = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 91;BA.debugLine="Private Manual_Descripcion As B4XView";
_manual_descripcion = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 93;BA.debugLine="Private Manual_Notas As B4XView";
_manual_notas = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 94;BA.debugLine="Private Manual_Cantidad As B4XView";
_manual_cantidad = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 95;BA.debugLine="Private Manual_Guardar As B4XView";
_manual_guardar = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 96;BA.debugLine="Private Panel_Manual As B4XView";
_panel_manual = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 99;BA.debugLine="Private Listado_Filtrar_Destino As B4XView";
_listado_filtrar_destino = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 100;BA.debugLine="Private Listado_Filtrar_Obra As B4XView";
_listado_filtrar_obra = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 101;BA.debugLine="Private Listado_Filtrar As B4XView";
_listado_filtrar = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 102;BA.debugLine="Private Panel_Lista_Albaranes As B4XView";
_panel_lista_albaranes = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 103;BA.debugLine="Private LAlbaran_Cabecera As CustomListView";
_lalbaran_cabecera = new b4a.example3.customlistview();
 //BA.debugLineNum = 104;BA.debugLine="Private LAlbaran_Lineas As CustomListView";
_lalbaran_lineas = new b4a.example3.customlistview();
 //BA.debugLineNum = 106;BA.debugLine="Private LAlbaran_Cab_Destino As B4XView";
_lalbaran_cab_destino = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 107;BA.debugLine="Private LAlbaran_Cab_Num_Albaran As B4XView";
_lalbaran_cab_num_albaran = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 108;BA.debugLine="Private LAlbaran_Cab_Fecha As B4XView";
_lalbaran_cab_fecha = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 109;BA.debugLine="Private LAlbaran_Cab_Obra As B4XView";
_lalbaran_cab_obra = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 110;BA.debugLine="Dim LAlbaran_Cabecera_Lin_Selec As Int=0";
_lalbaran_cabecera_lin_selec = (int) (0);
 //BA.debugLineNum = 113;BA.debugLine="Private LAlbaran_Lin_Cantidad As B4XView";
_lalbaran_lin_cantidad = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 114;BA.debugLine="Private LAlbaran_Lin_Categoria As B4XView";
_lalbaran_lin_categoria = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 115;BA.debugLine="Private LAlbaran_Lin_Cod_Pieza As B4XView";
_lalbaran_lin_cod_pieza = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 116;BA.debugLine="Private LAlbaran_Lin_Descripcion As B4XView";
_lalbaran_lin_descripcion = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 117;BA.debugLine="Private Abrir_Plano As B4XView";
_abrir_plano = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 118;BA.debugLine="Private LL_Tiene_Plano As B4XView";
_ll_tiene_plano = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 121;BA.debugLine="Private LArticulos As CustomListView";
_larticulos = new b4a.example3.customlistview();
 //BA.debugLineNum = 122;BA.debugLine="Private LArticulos_Añadir As B4XView";
_larticulos_añadir = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 123;BA.debugLine="Private LArticulos_Descripcion As B4XView";
_larticulos_descripcion = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 124;BA.debugLine="Private LArticulos_Filtrar As B4XView";
_larticulos_filtrar = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 125;BA.debugLine="Private Panel_Articulos As B4XView";
_panel_articulos = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 126;BA.debugLine="Private LArticulos_Referencia As B4XView";
_larticulos_referencia = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 127;BA.debugLine="Private LAlbaran_Categoria As Spinner";
_lalbaran_categoria = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 128;BA.debugLine="Private LArticulos_Orden As Spinner";
_larticulos_orden = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 129;BA.debugLine="Private Ppal_Cod_Pieza As B4XView";
_ppal_cod_pieza = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 130;BA.debugLine="Private Ppal_Descripcion As B4XView";
_ppal_descripcion = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 131;BA.debugLine="Private LL_Cant_Recibida As B4XView";
_ll_cant_recibida = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 132;BA.debugLine="Private LL_Cant_Pendiente As B4XView";
_ll_cant_pendiente = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 133;BA.debugLine="Private LL_Cant_Un As B4XView";
_ll_cant_un = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 134;BA.debugLine="Private Ppal_Observ As B4XView";
_ppal_observ = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 135;BA.debugLine="Private ChkObserv As AS_CheckboxAdvanced";
_chkobserv = new b4a.ldm.as_checkboxadvanced();
 //BA.debugLineNum = 138;BA.debugLine="Private Ppal_Categ_Label As B4XView";
_ppal_categ_label = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 139;BA.debugLine="Private Ppal_Categoria As AS_SelectionList";
_ppal_categoria = new b4a.ldm.as_selectionlist();
 //BA.debugLineNum = 140;BA.debugLine="Private Panel_Ppal_Categoria As B4XView";
_panel_ppal_categoria = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 141;BA.debugLine="Private LL_Seleccionado As CheckBox";
_ll_seleccionado = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 142;BA.debugLine="End Sub";
return "";
}
public void  _filtrar_ldm() throws Exception{
ResumableSub_Filtrar_LdM rsub = new ResumableSub_Filtrar_LdM(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Filtrar_LdM extends BA.ResumableSub {
public ResumableSub_Filtrar_LdM(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
String _consulta = "";
boolean _primero = false;
Object _item = null;
b4a.ldm.httpjob _job = null;
anywheresoftware.b4a.objects.collections.JSONParser _jp = null;
anywheresoftware.b4a.objects.collections.List _lista = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _m = null;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _cantpendiente = 0;
int _cantrecibida = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl_ldm = null;
anywheresoftware.b4a.BA.IterableList group8;
int index8;
int groupLen8;
int step39;
int limit39;
int step91;
int limit91;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 310;BA.debugLine="phone.HideKeyboard(B4XPages.GetNativeParent(Me))";
parent._phone.HideKeyboard(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent));
 //BA.debugLineNum = 311;BA.debugLine="ProgressDialogShow(\"Procesando LdM...\")";
parent.__c.ProgressDialogShow(ba,BA.ObjectToCharSequence("Procesando LdM..."));
 //BA.debugLineNum = 312;BA.debugLine="Dim Consulta As String=\"Select * FROM \" & Starter";
_consulta = "Select * FROM "+parent._starter._hcon_ldm /*String*/ +" WHERE Obra<>'' ";
 //BA.debugLineNum = 313;BA.debugLine="If Ppal_Obra.Text<>\"\" Then Consulta= Consulta & \"";
if (true) break;

case 1:
//if
this.state = 6;
if ((parent._ppal_obra.getText()).equals("") == false) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_consulta = _consulta+" and Obra='"+parent._ppal_obra.getText()+"'";
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 325;BA.debugLine="If Ppal_Categoria.GetSelections.Size > 0 Then";
if (true) break;

case 7:
//if
this.state = 20;
if (parent._ppal_categoria._getselections /*anywheresoftware.b4a.objects.collections.List*/ ().getSize()>0) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 326;BA.debugLine="Consulta = Consulta & \" and Clasif IN (\"";
_consulta = _consulta+" and Clasif IN (";
 //BA.debugLineNum = 327;BA.debugLine="Dim primero As Boolean = True";
_primero = parent.__c.True;
 //BA.debugLineNum = 328;BA.debugLine="For Each Item As Object In Ppal_Categoria.GetSel";
if (true) break;

case 10:
//for
this.state = 19;
group8 = parent._ppal_categoria._getselections /*anywheresoftware.b4a.objects.collections.List*/ ();
index8 = 0;
groupLen8 = group8.getSize();
this.state = 162;
if (true) break;

case 162:
//C
this.state = 19;
if (index8 < groupLen8) {
this.state = 12;
_item = group8.Get(index8);}
if (true) break;

case 163:
//C
this.state = 162;
index8++;
if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 329;BA.debugLine="If primero Then";
if (true) break;

case 13:
//if
this.state = 18;
if (_primero) { 
this.state = 15;
}else {
this.state = 17;
}if (true) break;

case 15:
//C
this.state = 18;
 //BA.debugLineNum = 330;BA.debugLine="primero = False";
_primero = parent.__c.False;
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 332;BA.debugLine="Consulta = Consulta & \",\"";
_consulta = _consulta+",";
 if (true) break;

case 18:
//C
this.state = 163;
;
 //BA.debugLineNum = 334;BA.debugLine="Consulta = Consulta & \"'\" & Item.As(AS_Selectio";
_consulta = _consulta+"'"+((b4a.ldm.as_selectionlist._as_selectionlist_item)(_item)).Text /*String*/ +"'";
 if (true) break;
if (true) break;

case 19:
//C
this.state = 20;
;
 //BA.debugLineNum = 336;BA.debugLine="Consulta = Consulta & \")\"";
_consulta = _consulta+")";
 if (true) break;
;
 //BA.debugLineNum = 338;BA.debugLine="If Ppal_Destino.SelectedIndex>0 Then Consulta=Con";

case 20:
//if
this.state = 25;
if (parent._ppal_destino.getSelectedIndex()>0) { 
this.state = 22;
;}if (true) break;

case 22:
//C
this.state = 25;
_consulta = _consulta+" and Pos='"+parent._ppal_destino.getSelectedItem()+"'";
if (true) break;

case 25:
//C
this.state = 26;
;
 //BA.debugLineNum = 339;BA.debugLine="If Ppal_Cod_Pieza.Text<>\"\" Then Consulta=Consulta";
if (true) break;

case 26:
//if
this.state = 31;
if ((parent._ppal_cod_pieza.getText()).equals("") == false) { 
this.state = 28;
;}if (true) break;

case 28:
//C
this.state = 31;
_consulta = _consulta+" and Plano LIKE '%"+parent._ppal_cod_pieza.getText()+"%'";
if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 340;BA.debugLine="If Ppal_Descripcion.Text<>\"\" Then Consulta=Consul";
if (true) break;

case 32:
//if
this.state = 37;
if ((parent._ppal_descripcion.getText()).equals("") == false) { 
this.state = 34;
;}if (true) break;

case 34:
//C
this.state = 37;
_consulta = _consulta+" and (Denominacion LIKE '%"+parent._ppal_descripcion.getText()+"%' OR Denominacion2 LIKE '%"+parent._ppal_descripcion.getText()+"%')";
if (true) break;

case 37:
//C
this.state = 38;
;
 //BA.debugLineNum = 341;BA.debugLine="If Ppal_Observ.Text<>\"\" Then Consulta=Consulta &";
if (true) break;

case 38:
//if
this.state = 43;
if ((parent._ppal_observ.getText()).equals("") == false) { 
this.state = 40;
;}if (true) break;

case 40:
//C
this.state = 43;
_consulta = _consulta+" and (Comentarios LIKE '%"+parent._ppal_observ.getText()+"%' OR Ubicacion LIKE '%"+parent._ppal_observ.getText()+"%')";
if (true) break;

case 43:
//C
this.state = 44;
;
 //BA.debugLineNum = 343;BA.debugLine="If Ppal_Orden.SelectedItem=\"LDM\" Then Consulta=Co";
if (true) break;

case 44:
//if
this.state = 49;
if ((parent._ppal_orden.getSelectedItem()).equals("LDM")) { 
this.state = 46;
;}if (true) break;

case 46:
//C
this.state = 49;
_consulta = _consulta+" ORDER BY Orden";
if (true) break;

case 49:
//C
this.state = 50;
;
 //BA.debugLineNum = 344;BA.debugLine="If Ppal_Orden.SelectedItem=\"COD. PIEZA\" Then Cons";
if (true) break;

case 50:
//if
this.state = 55;
if ((parent._ppal_orden.getSelectedItem()).equals("COD. PIEZA")) { 
this.state = 52;
;}if (true) break;

case 52:
//C
this.state = 55;
_consulta = _consulta+" ORDER BY Plano";
if (true) break;

case 55:
//C
this.state = 56;
;
 //BA.debugLineNum = 345;BA.debugLine="If Ppal_Orden.SelectedItem=\"DESCRIPCION\" Then Con";
if (true) break;

case 56:
//if
this.state = 61;
if ((parent._ppal_orden.getSelectedItem()).equals("DESCRIPCION")) { 
this.state = 58;
;}if (true) break;

case 58:
//C
this.state = 61;
_consulta = _consulta+" ORDER BY Denominacion";
if (true) break;

case 61:
//C
this.state = 62;
;
 //BA.debugLineNum = 346;BA.debugLine="If Ppal_Orden.SelectedItem=\"DESTINO\" Then Consult";
if (true) break;

case 62:
//if
this.state = 67;
if ((parent._ppal_orden.getSelectedItem()).equals("DESTINO")) { 
this.state = 64;
;}if (true) break;

case 64:
//C
this.state = 67;
_consulta = _consulta+" ORDER BY Pos";
if (true) break;

case 67:
//C
this.state = 68;
;
 //BA.debugLineNum = 347;BA.debugLine="If Ppal_Orden.SelectedItem=\"ESPESOR\" Then Consult";
if (true) break;

case 68:
//if
this.state = 73;
if ((parent._ppal_orden.getSelectedItem()).equals("ESPESOR")) { 
this.state = 70;
;}if (true) break;

case 70:
//C
this.state = 73;
_consulta = _consulta+" ORDER BY Esp";
if (true) break;

case 73:
//C
this.state = 74;
;
 //BA.debugLineNum = 348;BA.debugLine="If Ppal_Orden.SelectedItem=\"MATERIAL\" Then 	Consu";
if (true) break;

case 74:
//if
this.state = 79;
if ((parent._ppal_orden.getSelectedItem()).equals("MATERIAL")) { 
this.state = 76;
;}if (true) break;

case 76:
//C
this.state = 79;
_consulta = _consulta+" ORDER BY Material";
if (true) break;

case 79:
//C
this.state = 80;
;
 //BA.debugLineNum = 349;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("42228264",_consulta,0);
 //BA.debugLineNum = 351;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 352;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 353;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", Con";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 354;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 164;
return;
case 164:
//C
this.state = 80;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 355;BA.debugLine="If job.Success Then";
if (true) break;

case 80:
//if
this.state = 151;
if (_job._success /*boolean*/ ) { 
this.state = 82;
}if (true) break;

case 82:
//C
this.state = 83;
 //BA.debugLineNum = 356;BA.debugLine="Dim jp As JSONParser";
_jp = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 357;BA.debugLine="jp.Initialize(job.GetString)";
_jp.Initialize(_job._getstring /*String*/ ());
 //BA.debugLineNum = 358;BA.debugLine="Dim Lista As List = jp.NextArray";
_lista = new anywheresoftware.b4a.objects.collections.List();
_lista = _jp.NextArray();
 //BA.debugLineNum = 359;BA.debugLine="Log(\"Response from server: \" & job.GetString)";
parent.__c.LogImpl("42228274","Response from server: "+_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 360;BA.debugLine="LLdM.Clear";
parent._lldm._clear();
 //BA.debugLineNum = 361;BA.debugLine="For i = 0 To Lista.Size - 1";
if (true) break;

case 83:
//for
this.state = 150;
step39 = 1;
limit39 = (int) (_lista.getSize()-1);
_i = (int) (0) ;
this.state = 165;
if (true) break;

case 165:
//C
this.state = 150;
if ((step39 > 0 && _i <= limit39) || (step39 < 0 && _i >= limit39)) this.state = 85;
if (true) break;

case 166:
//C
this.state = 165;
_i = ((int)(0 + _i + step39)) ;
if (true) break;

case 85:
//C
this.state = 86;
 //BA.debugLineNum = 362;BA.debugLine="Dim m As Map = Lista.Get(i)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lista.Get(_i)));
 //BA.debugLineNum = 363;BA.debugLine="Dim p As B4XView";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 364;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 365;BA.debugLine="If ChkObserv.Checked Then";
if (true) break;

case 86:
//if
this.state = 91;
if (parent._chkobserv._getchecked /*boolean*/ ()) { 
this.state = 88;
}else {
this.state = 90;
}if (true) break;

case 88:
//C
this.state = 91;
 //BA.debugLineNum = 366;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, LLdM.AsView.Width";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._lldm._asview().getWidth(),parent.__c.DipToCurrent((int) (60)));
 if (true) break;

case 90:
//C
this.state = 91;
 //BA.debugLineNum = 368;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, LLdM.AsView.Width";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._lldm._asview().getWidth(),parent.__c.DipToCurrent((int) (40)));
 if (true) break;

case 91:
//C
this.state = 92;
;
 //BA.debugLineNum = 371;BA.debugLine="p.LoadLayout(\"LLdM_Panel.bal\")";
_p.LoadLayout("LLdM_Panel.bal",ba);
 //BA.debugLineNum = 373;BA.debugLine="If m.Get(\"Clasif\")=\"ST\" Or m.Get(\"Clasif\")=\"CON";
if (true) break;

case 92:
//if
this.state = 107;
if ((_m.Get((Object)("Clasif"))).equals((Object)("ST")) || (_m.Get((Object)("Clasif"))).equals((Object)("CONTENEDOR"))) { 
this.state = 94;
}else if(_m.Get((Object)("Cant_Pendiente"))== null) { 
this.state = 96;
}else {
this.state = 98;
}if (true) break;

case 94:
//C
this.state = 107;
 //BA.debugLineNum = 374;BA.debugLine="p.Color = Colors.RGB(109, 217, 255)";
_p.setColor(parent.__c.Colors.RGB((int) (109),(int) (217),(int) (255)));
 if (true) break;

case 96:
//C
this.state = 107;
 //BA.debugLineNum = 376;BA.debugLine="p.Color = Colors.RGB(240, 240, 240)   'Gris";
_p.setColor(parent.__c.Colors.RGB((int) (240),(int) (240),(int) (240)));
 if (true) break;

case 98:
//C
this.state = 99;
 //BA.debugLineNum = 378;BA.debugLine="Dim cantPendiente As Int = m.Get(\"Cant_Pendien";
_cantpendiente = (int)(BA.ObjectToNumber(_m.Get((Object)("Cant_Pendiente"))));
 //BA.debugLineNum = 379;BA.debugLine="Dim cantRecibida As Int = m.Get(\"Cant_Recibida";
_cantrecibida = (int)(BA.ObjectToNumber(_m.Get((Object)("Cant_Recibida"))));
 //BA.debugLineNum = 380;BA.debugLine="If cantPendiente = 0 Then";
if (true) break;

case 99:
//if
this.state = 106;
if (_cantpendiente==0) { 
this.state = 101;
}else if(_cantrecibida==0) { 
this.state = 103;
}else if(_cantpendiente>0 && _cantrecibida>0) { 
this.state = 105;
}if (true) break;

case 101:
//C
this.state = 106;
 //BA.debugLineNum = 381;BA.debugLine="p.Color = Colors.RGB(225, 255, 192)	'Verde";
_p.setColor(parent.__c.Colors.RGB((int) (225),(int) (255),(int) (192)));
 if (true) break;

case 103:
//C
this.state = 106;
 //BA.debugLineNum = 383;BA.debugLine="p.Color = Colors.RGB(255, 192, 192)	'Rojo";
_p.setColor(parent.__c.Colors.RGB((int) (255),(int) (192),(int) (192)));
 if (true) break;

case 105:
//C
this.state = 106;
 //BA.debugLineNum = 385;BA.debugLine="p.Color = Colors.RGB(255, 255, 192)		'Amarill";
_p.setColor(parent.__c.Colors.RGB((int) (255),(int) (255),(int) (192)));
 if (true) break;

case 106:
//C
this.state = 107;
;
 if (true) break;

case 107:
//C
this.state = 108;
;
 //BA.debugLineNum = 388;BA.debugLine="LL_Id.text= m.Get(\"Id\")";
parent._ll_id.setText(BA.ObjectToCharSequence(_m.Get((Object)("Id"))));
 //BA.debugLineNum = 389;BA.debugLine="LL_Obra.text= m.Get(\"Obra\")";
parent._ll_obra.setText(BA.ObjectToCharSequence(_m.Get((Object)("Obra"))));
 //BA.debugLineNum = 390;BA.debugLine="LL_Clasif.text= m.Get(\"Clasif\")";
parent._ll_clasif.setText(BA.ObjectToCharSequence(_m.Get((Object)("Clasif"))));
 //BA.debugLineNum = 391;BA.debugLine="LL_Plano.text= m.Get(\"Plano\")";
parent._ll_plano.setText(BA.ObjectToCharSequence(_m.Get((Object)("Plano"))));
 //BA.debugLineNum = 392;BA.debugLine="LL_Orden.text= m.Get(\"Orden\")";
parent._ll_orden.setText(BA.ObjectToCharSequence(_m.Get((Object)("Orden"))));
 //BA.debugLineNum = 393;BA.debugLine="LL_Descripcion.text= m.Get(\"Denominacion\") & \"-";
parent._ll_descripcion.setText(BA.ObjectToCharSequence(BA.ObjectToString(_m.Get((Object)("Denominacion")))+"-"+BA.ObjectToString(_m.Get((Object)("Denominacion2")))+"("+BA.ObjectToString(_m.Get((Object)("Esp")))+"x"+BA.ObjectToString(_m.Get((Object)("Ancho")))+"x"+BA.ObjectToString(_m.Get((Object)("Long")))+")"));
 //BA.debugLineNum = 396;BA.debugLine="If m.Get(\"Pos\")<>Null Then LL_Pos.text= m.Get(\"";
if (true) break;

case 108:
//if
this.state = 113;
if (_m.Get((Object)("Pos"))!= null) { 
this.state = 110;
;}if (true) break;

case 110:
//C
this.state = 113;
parent._ll_pos.setText(BA.ObjectToCharSequence(_m.Get((Object)("Pos"))));
if (true) break;

case 113:
//C
this.state = 114;
;
 //BA.debugLineNum = 397;BA.debugLine="If m.Get(\"Total\")<>Null Then LL_Total.text= m.G";
if (true) break;

case 114:
//if
this.state = 119;
if (_m.Get((Object)("Total"))!= null) { 
this.state = 116;
;}if (true) break;

case 116:
//C
this.state = 119;
parent._ll_total.setText(BA.ObjectToCharSequence(_m.Get((Object)("Total"))));
if (true) break;

case 119:
//C
this.state = 120;
;
 //BA.debugLineNum = 398;BA.debugLine="If m.Get(\"Cant_Un\")<>Null Then LL_Cant_Un.text=";
if (true) break;

case 120:
//if
this.state = 125;
if (_m.Get((Object)("Cant_Un"))!= null) { 
this.state = 122;
;}if (true) break;

case 122:
//C
this.state = 125;
parent._ll_cant_un.setText(BA.ObjectToCharSequence(_m.Get((Object)("Cant_Un"))));
if (true) break;

case 125:
//C
this.state = 126;
;
 //BA.debugLineNum = 399;BA.debugLine="If m.Get(\"Cant_Recibida\")<>Null Then LL_Cant_Re";
if (true) break;

case 126:
//if
this.state = 131;
if (_m.Get((Object)("Cant_Recibida"))!= null) { 
this.state = 128;
;}if (true) break;

case 128:
//C
this.state = 131;
parent._ll_cant_recibida.setText(BA.ObjectToCharSequence(_m.Get((Object)("Cant_Recibida"))));
if (true) break;

case 131:
//C
this.state = 132;
;
 //BA.debugLineNum = 400;BA.debugLine="If m.Get(\"Cant_Pendiente\")<>Null Then LL_Cant_P";
if (true) break;

case 132:
//if
this.state = 137;
if (_m.Get((Object)("Cant_Pendiente"))!= null) { 
this.state = 134;
;}if (true) break;

case 134:
//C
this.state = 137;
parent._ll_cant_pendiente.setText(BA.ObjectToCharSequence(_m.Get((Object)("Cant_Pendiente"))));
if (true) break;

case 137:
//C
this.state = 138;
;
 //BA.debugLineNum = 406;BA.debugLine="LL_Entregado.text= m.Get(\"Entregado\")";
parent._ll_entregado.setText(BA.ObjectToCharSequence(_m.Get((Object)("Entregado"))));
 //BA.debugLineNum = 407;BA.debugLine="If m.Get(\"Entregado\")>0 Then LL_Pendiente.TextC";
if (true) break;

case 138:
//if
this.state = 143;
if ((double)(BA.ObjectToNumber(_m.Get((Object)("Entregado"))))>0) { 
this.state = 140;
;}if (true) break;

case 140:
//C
this.state = 143;
parent._ll_pendiente.setTextColor(parent.__c.Colors.Blue);
if (true) break;

case 143:
//C
this.state = 144;
;
 //BA.debugLineNum = 409;BA.debugLine="LL_Comentarios.text= m.Get(\"Comentarios\") & \"-\"";
parent._ll_comentarios.setText(BA.ObjectToCharSequence(BA.ObjectToString(_m.Get((Object)("Comentarios")))+"-"+BA.ObjectToString(_m.Get((Object)("Ubicacion")))));
 //BA.debugLineNum = 411;BA.debugLine="If m.Get(\"Enlace\")=Null Or m.Get(\"Enlace\")<>\"\"";
if (true) break;

case 144:
//if
this.state = 149;
if (_m.Get((Object)("Enlace"))== null || (_m.Get((Object)("Enlace"))).equals((Object)("")) == false) { 
this.state = 146;
}else {
this.state = 148;
}if (true) break;

case 146:
//C
this.state = 149;
 //BA.debugLineNum = 412;BA.debugLine="LL_Tiene_Plano.Text=1";
parent._ll_tiene_plano.setText(BA.ObjectToCharSequence(1));
 //BA.debugLineNum = 413;BA.debugLine="LL_Tiene_Plano.Visible=True";
parent._ll_tiene_plano.setVisible(parent.__c.True);
 if (true) break;

case 148:
//C
this.state = 149;
 //BA.debugLineNum = 415;BA.debugLine="LL_Tiene_Plano.Text=0";
parent._ll_tiene_plano.setText(BA.ObjectToCharSequence(0));
 //BA.debugLineNum = 416;BA.debugLine="LL_Tiene_Plano.Visible=False";
parent._ll_tiene_plano.setVisible(parent.__c.False);
 if (true) break;

case 149:
//C
this.state = 166;
;
 //BA.debugLineNum = 418;BA.debugLine="LLdM.Add(p,m.Get(\"Id\"))";
parent._lldm._add(_p,_m.Get((Object)("Id")));
 if (true) break;
if (true) break;

case 150:
//C
this.state = 151;
;
 if (true) break;

case 151:
//C
this.state = 152;
;
 //BA.debugLineNum = 422;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 423;BA.debugLine="ProgressDialogHide";
parent.__c.ProgressDialogHide();
 //BA.debugLineNum = 425;BA.debugLine="LLdM.AnimationDuration=0	'Hay que poner tiempo de";
parent._lldm._animationduration = (int) (0);
 //BA.debugLineNum = 426;BA.debugLine="For i=0 To LLdM.Size-1";
if (true) break;

case 152:
//for
this.state = 161;
step91 = 1;
limit91 = (int) (parent._lldm._getsize()-1);
_i = (int) (0) ;
this.state = 167;
if (true) break;

case 167:
//C
this.state = 161;
if ((step91 > 0 && _i <= limit91) || (step91 < 0 && _i >= limit91)) this.state = 154;
if (true) break;

case 168:
//C
this.state = 167;
_i = ((int)(0 + _i + step91)) ;
if (true) break;

case 154:
//C
this.state = 155;
 //BA.debugLineNum = 427;BA.debugLine="Dim pnl_LdM As B4XView = LLdM.GetPanel(i)";
_pnl_ldm = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl_ldm = parent._lldm._getpanel(_i);
 //BA.debugLineNum = 428;BA.debugLine="If LdM_Lineas_Ocultas.IndexOf(pnl_LdM.GetView(0)";
if (true) break;

case 155:
//if
this.state = 160;
if (parent._ldm_lineas_ocultas.IndexOf((Object)(_pnl_ldm.GetView((int) (0)).GetView((int) (9)).getText()))>=0) { 
this.state = 157;
;}if (true) break;

case 157:
//C
this.state = 160;
parent._lldm._resizeitem(_i,(int) (0));
if (true) break;

case 160:
//C
this.state = 168;
;
 if (true) break;
if (true) break;

case 161:
//C
this.state = -1;
;
 //BA.debugLineNum = 430;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _ftp_deletecompleted(String _serverpath,boolean _success) throws Exception{
 //BA.debugLineNum = 1050;BA.debugLine="Sub FTP_DeleteCompleted (ServerPath As String, Suc";
 //BA.debugLineNum = 1051;BA.debugLine="Log(\"Borrado terminado\")";
__c.LogImpl("43801089","Borrado terminado",0);
 //BA.debugLineNum = 1052;BA.debugLine="End Sub";
return "";
}
public String  _ftp_downloadcompleted(String _serverpath,boolean _success) throws Exception{
 //BA.debugLineNum = 1045;BA.debugLine="Sub ftp_DownloadCompleted (ServerPath As String, S";
 //BA.debugLineNum = 1046;BA.debugLine="Log(ServerPath & \", Success=\" & Success)";
__c.LogImpl("43735553",_serverpath+", Success="+BA.ObjectToString(_success),0);
 //BA.debugLineNum = 1047;BA.debugLine="If Success = False Then Log(LastException.Message";
if (_success==__c.False) { 
__c.LogImpl("43735554",__c.LastException(ba).getMessage(),0);};
 //BA.debugLineNum = 1049;BA.debugLine="End Sub";
return "";
}
public String  _ftp_downloadprogress(String _serverpath,long _totaldownloaded,long _total) throws Exception{
String _s = "";
 //BA.debugLineNum = 1039;BA.debugLine="Sub ftp_DownloadProgress (ServerPath As String, To";
 //BA.debugLineNum = 1040;BA.debugLine="Dim s As String";
_s = "";
 //BA.debugLineNum = 1041;BA.debugLine="s = \"Downloaded \" & Round(TotalDownloaded / 1000)";
_s = "Downloaded "+BA.NumberToString(__c.Round(_totaldownloaded/(double)1000))+"KB";
 //BA.debugLineNum = 1042;BA.debugLine="If Total > 0 Then s = s & \" out of \" & Round(Tota";
if (_total>0) { 
_s = _s+" out of "+BA.NumberToString(__c.Round(_total/(double)1000))+"KB";};
 //BA.debugLineNum = 1043;BA.debugLine="Log(s)";
__c.LogImpl("43670020",_s,0);
 //BA.debugLineNum = 1044;BA.debugLine="End Sub";
return "";
}
public String  _ftp_uploadcompleted(String _serverpath,boolean _success) throws Exception{
 //BA.debugLineNum = 1030;BA.debugLine="Sub FTP_UploadCompleted (ServerPath As String, Suc";
 //BA.debugLineNum = 1031;BA.debugLine="Log(ServerPath & \", Success=\" & Success)";
__c.LogImpl("43604481",_serverpath+", Success="+BA.ObjectToString(_success),0);
 //BA.debugLineNum = 1032;BA.debugLine="If Success = False Then";
if (_success==__c.False) { 
 //BA.debugLineNum = 1033;BA.debugLine="ToastMessageShow(\"No se ha transferido la imagen";
__c.ToastMessageShow(BA.ObjectToCharSequence("No se ha transferido la imagen. Ha habido un problema:"+__c.LastException(ba).getMessage()),__c.True);
 }else {
 //BA.debugLineNum = 1035;BA.debugLine="ToastMessageShow(\"Fichero transferido con éxito:";
__c.ToastMessageShow(BA.ObjectToCharSequence("Fichero transferido con éxito:"+_serverpath),__c.True);
 };
 //BA.debugLineNum = 1037;BA.debugLine="ProgressDialogHide";
__c.ProgressDialogHide();
 //BA.debugLineNum = 1038;BA.debugLine="End Sub";
return "";
}
public String  _inicializar_textos() throws Exception{
 //BA.debugLineNum = 214;BA.debugLine="Private Sub Inicializar_Textos";
 //BA.debugLineNum = 215;BA.debugLine="Ppal_Obra.Color=Colors.Transparent";
_ppal_obra.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 216;BA.debugLine="Albaran_Destino.Color=Colors.Transparent";
_albaran_destino.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 217;BA.debugLine="Manual_Obra.Color=Colors.Transparent";
_manual_obra.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 218;BA.debugLine="Manual_Cod_Pieza.Color=Colors.Transparent";
_manual_cod_pieza.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 219;BA.debugLine="Manual_Descripcion.Color=Colors.Transparent";
_manual_descripcion.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 220;BA.debugLine="Manual_Notas.Color=Colors.Transparent";
_manual_notas.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 221;BA.debugLine="Manual_Cantidad.Color=Colors.Transparent";
_manual_cantidad.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 222;BA.debugLine="Listado_Filtrar_Destino.Color=Colors.Transparent";
_listado_filtrar_destino.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 223;BA.debugLine="Listado_Filtrar_Obra.Color=Colors.Transparent";
_listado_filtrar_obra.setColor(__c.Colors.Transparent);
 //BA.debugLineNum = 224;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 143;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 144;BA.debugLine="B4XPages.GetManager.LogEvents = True";
_b4xpages._getmanager /*b4a.ldm.b4xpagesmanager*/ (ba)._logevents /*boolean*/  = __c.True;
 //BA.debugLineNum = 146;BA.debugLine="End Sub";
return "";
}
public String  _l_albaran_itemclick(int _index,Object _value) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
 //BA.debugLineNum = 647;BA.debugLine="Private Sub L_Albaran_ItemClick (Index As Int, Val";
 //BA.debugLineNum = 648;BA.debugLine="phone.HideKeyboard(B4XPages.GetNativeParent(Me))";
_phone.HideKeyboard(_b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,this));
 //BA.debugLineNum = 650;BA.debugLine="If LAlbaran_Lin_Selec >= 0 Then";
if (_lalbaran_lin_selec>=0) { 
 //BA.debugLineNum = 651;BA.debugLine="Dim p As B4XView = L_Albaran.GetPanel(LAlbaran_L";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _l_albaran._getpanel(_lalbaran_lin_selec);
 //BA.debugLineNum = 652;BA.debugLine="p.Color = Colors.White";
_p.setColor(__c.Colors.White);
 };
 //BA.debugLineNum = 656;BA.debugLine="LAlbaran_Lin_Selec=Index";
_lalbaran_lin_selec = _index;
 //BA.debugLineNum = 657;BA.debugLine="Dim pnl As B4XView = L_Albaran.GetPanel(Index)";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = _l_albaran._getpanel(_index);
 //BA.debugLineNum = 658;BA.debugLine="pnl.Color=Colors.ARGB(125, 161,243,255)";
_pnl.setColor(__c.Colors.ARGB((int) (125),(int) (161),(int) (243),(int) (255)));
 //BA.debugLineNum = 659;BA.debugLine="Log(LAlbaran_Lin_Selec)";
__c.LogImpl("42621452",BA.NumberToString(_lalbaran_lin_selec),0);
 //BA.debugLineNum = 661;BA.debugLine="End Sub";
return "";
}
public String  _l_albaran_itemlongclick(int _index,Object _value) throws Exception{
 //BA.debugLineNum = 766;BA.debugLine="Private Sub L_Albaran_ItemLongClick (Index As Int,";
 //BA.debugLineNum = 767;BA.debugLine="L_Albaran_ItemClick(Index,L_Albaran)";
_l_albaran_itemclick(_index,(Object)(_l_albaran));
 //BA.debugLineNum = 768;BA.debugLine="pop.OpenMenu2(Root,250dip)";
_pop._openmenu2 /*void*/ (_root,(float) (__c.DipToCurrent((int) (250))));
 //BA.debugLineNum = 769;BA.debugLine="End Sub";
return "";
}
public void  _lalbaran_cabecera_itemclick(int _index,Object _value) throws Exception{
ResumableSub_LAlbaran_Cabecera_ItemClick rsub = new ResumableSub_LAlbaran_Cabecera_ItemClick(this,_index,_value);
rsub.resume(ba, null);
}
public static class ResumableSub_LAlbaran_Cabecera_ItemClick extends BA.ResumableSub {
public ResumableSub_LAlbaran_Cabecera_ItemClick(b4a.ldm.b4xmainpage parent,int _index,Object _value) {
this.parent = parent;
this._index = _index;
this._value = _value;
}
b4a.ldm.b4xmainpage parent;
int _index;
Object _value;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
String _consulta = "";
b4a.ldm.httpjob _job = null;
anywheresoftware.b4a.objects.collections.JSONParser _jp = null;
anywheresoftware.b4a.objects.collections.List _lista = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _m = null;
int step22;
int limit22;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 939;BA.debugLine="phone.HideKeyboard(B4XPages.GetNativeParent(Me))";
parent._phone.HideKeyboard(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent));
 //BA.debugLineNum = 941;BA.debugLine="If LAlbaran_Cabecera_Lin_Selec >= 0 Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._lalbaran_cabecera_lin_selec>=0) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 942;BA.debugLine="Dim p As B4XView = LAlbaran_Cabecera.GetPanel(LA";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._lalbaran_cabecera._getpanel(parent._lalbaran_cabecera_lin_selec);
 //BA.debugLineNum = 943;BA.debugLine="p.Color = Colors.White";
_p.setColor(parent.__c.Colors.White);
 if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 947;BA.debugLine="LAlbaran_Cabecera_Lin_Selec=Index";
parent._lalbaran_cabecera_lin_selec = _index;
 //BA.debugLineNum = 948;BA.debugLine="Dim pnl As B4XView = LAlbaran_Cabecera.GetPanel(I";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._lalbaran_cabecera._getpanel(_index);
 //BA.debugLineNum = 949;BA.debugLine="pnl.Color=Colors.ARGB(125, 161,243,255)";
_pnl.setColor(parent.__c.Colors.ARGB((int) (125),(int) (161),(int) (243),(int) (255)));
 //BA.debugLineNum = 950;BA.debugLine="Log(LAlbaran_Cabecera_Lin_Selec)";
parent.__c.LogImpl("43473420",BA.NumberToString(parent._lalbaran_cabecera_lin_selec),0);
 //BA.debugLineNum = 952;BA.debugLine="Dim Consulta As String=\"Select * FROM \" & Starter";
_consulta = "Select * FROM "+parent._starter._bd_movs_lineas /*String*/ +" WHERE Num_Mov= "+_pnl.GetView((int) (0)).GetView((int) (3)).getText();
 //BA.debugLineNum = 955;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("43473425",_consulta,0);
 //BA.debugLineNum = 957;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 958;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 959;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", Con";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 960;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 13;
return;
case 13:
//C
this.state = 5;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 961;BA.debugLine="If job.Success Then";
if (true) break;

case 5:
//if
this.state = 12;
if (_job._success /*boolean*/ ) { 
this.state = 7;
}if (true) break;

case 7:
//C
this.state = 8;
 //BA.debugLineNum = 962;BA.debugLine="Dim jp As JSONParser";
_jp = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 963;BA.debugLine="jp.Initialize(job.GetString)";
_jp.Initialize(_job._getstring /*String*/ ());
 //BA.debugLineNum = 964;BA.debugLine="Dim Lista As List = jp.NextArray";
_lista = new anywheresoftware.b4a.objects.collections.List();
_lista = _jp.NextArray();
 //BA.debugLineNum = 965;BA.debugLine="Log(\"Response from server: \" & job.GetString)";
parent.__c.LogImpl("43473435","Response from server: "+_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 966;BA.debugLine="LAlbaran_Lineas.Clear";
parent._lalbaran_lineas._clear();
 //BA.debugLineNum = 967;BA.debugLine="For i = 0 To Lista.Size - 1";
if (true) break;

case 8:
//for
this.state = 11;
step22 = 1;
limit22 = (int) (_lista.getSize()-1);
_i = (int) (0) ;
this.state = 14;
if (true) break;

case 14:
//C
this.state = 11;
if ((step22 > 0 && _i <= limit22) || (step22 < 0 && _i >= limit22)) this.state = 10;
if (true) break;

case 15:
//C
this.state = 14;
_i = ((int)(0 + _i + step22)) ;
if (true) break;

case 10:
//C
this.state = 15;
 //BA.debugLineNum = 968;BA.debugLine="Dim m As Map = Lista.Get(i)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lista.Get(_i)));
 //BA.debugLineNum = 969;BA.debugLine="Dim p As B4XView";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 970;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 971;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, LAlbaran_Lineas.As";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._lalbaran_lineas._asview().getWidth(),parent.__c.DipToCurrent((int) (26)));
 //BA.debugLineNum = 972;BA.debugLine="p.LoadLayout(\"LAlbaran_Lineas_Panel.bal\")";
_p.LoadLayout("LAlbaran_Lineas_Panel.bal",ba);
 //BA.debugLineNum = 973;BA.debugLine="p.Color=Colors.White";
_p.setColor(parent.__c.Colors.White);
 //BA.debugLineNum = 975;BA.debugLine="LAlbaran_Lin_Cod_Pieza.Text= m.Get(\"Referencia\"";
parent._lalbaran_lin_cod_pieza.setText(BA.ObjectToCharSequence(_m.Get((Object)("Referencia"))));
 //BA.debugLineNum = 976;BA.debugLine="LAlbaran_Lin_Descripcion.text= m.Get(\"Descripci";
parent._lalbaran_lin_descripcion.setText(BA.ObjectToCharSequence(_m.Get((Object)("Descripcion"))));
 //BA.debugLineNum = 977;BA.debugLine="LAlbaran_Cab_Destino.text= m.Get(\"Destino\")";
parent._lalbaran_cab_destino.setText(BA.ObjectToCharSequence(_m.Get((Object)("Destino"))));
 //BA.debugLineNum = 978;BA.debugLine="LAlbaran_Lin_Cantidad.text= m.Get(\"Cantidad\")";
parent._lalbaran_lin_cantidad.setText(BA.ObjectToCharSequence(_m.Get((Object)("Cantidad"))));
 //BA.debugLineNum = 979;BA.debugLine="LAlbaran_Lineas.Add(p,m.Get(\"Cod_Pieza\"))";
parent._lalbaran_lineas._add(_p,_m.Get((Object)("Cod_Pieza")));
 if (true) break;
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
 //BA.debugLineNum = 985;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 986;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _listado_filtrar_click() throws Exception{
ResumableSub_Listado_Filtrar_Click rsub = new ResumableSub_Listado_Filtrar_Click(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Listado_Filtrar_Click extends BA.ResumableSub {
public ResumableSub_Listado_Filtrar_Click(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
String _consulta = "";
b4a.ldm.httpjob _job = null;
anywheresoftware.b4a.objects.collections.JSONParser _jp = null;
anywheresoftware.b4a.objects.collections.List _lista = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _m = null;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
long _fech = 0L;
int step17;
int limit17;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 896;BA.debugLine="phone.HideKeyboard(B4XPages.GetNativeParent(Me))";
parent._phone.HideKeyboard(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent));
 //BA.debugLineNum = 898;BA.debugLine="Dim Consulta As String=\"Select * FROM \" & Starter";
_consulta = "Select * FROM "+parent._starter._bd_movs_cabecera /*String*/ +" WHERE Obra<>'' ";
 //BA.debugLineNum = 899;BA.debugLine="If Listado_Filtrar_Obra.Text<>\"\" Then Consulta= C";
if (true) break;

case 1:
//if
this.state = 6;
if ((parent._listado_filtrar_obra.getText()).equals("") == false) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_consulta = _consulta+" and Obra='"+parent._listado_filtrar_obra.getText()+"'";
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 900;BA.debugLine="If Listado_Filtrar_Destino.Text<>\"\" Then Consulta";
if (true) break;

case 7:
//if
this.state = 12;
if ((parent._listado_filtrar_destino.getText()).equals("") == false) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_consulta = _consulta+" and Destino like '%"+parent._listado_filtrar_destino.getText()+"%'";
if (true) break;

case 12:
//C
this.state = 13;
;
 //BA.debugLineNum = 901;BA.debugLine="Consulta=Consulta & \" ORDER BY Fecha DESC\"";
_consulta = _consulta+" ORDER BY Fecha DESC";
 //BA.debugLineNum = 903;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("43407880",_consulta,0);
 //BA.debugLineNum = 905;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 906;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 907;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", Con";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 908;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 27;
return;
case 27:
//C
this.state = 13;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 909;BA.debugLine="If job.Success Then";
if (true) break;

case 13:
//if
this.state = 26;
if (_job._success /*boolean*/ ) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 910;BA.debugLine="Dim jp As JSONParser";
_jp = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 911;BA.debugLine="jp.Initialize(job.GetString)";
_jp.Initialize(_job._getstring /*String*/ ());
 //BA.debugLineNum = 912;BA.debugLine="Dim Lista As List = jp.NextArray";
_lista = new anywheresoftware.b4a.objects.collections.List();
_lista = _jp.NextArray();
 //BA.debugLineNum = 913;BA.debugLine="Log(\"Response from server: \" & job.GetString)";
parent.__c.LogImpl("43407890","Response from server: "+_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 914;BA.debugLine="LAlbaran_Cabecera.Clear";
parent._lalbaran_cabecera._clear();
 //BA.debugLineNum = 915;BA.debugLine="For i = 0 To Lista.Size - 1";
if (true) break;

case 16:
//for
this.state = 25;
step17 = 1;
limit17 = (int) (_lista.getSize()-1);
_i = (int) (0) ;
this.state = 28;
if (true) break;

case 28:
//C
this.state = 25;
if ((step17 > 0 && _i <= limit17) || (step17 < 0 && _i >= limit17)) this.state = 18;
if (true) break;

case 29:
//C
this.state = 28;
_i = ((int)(0 + _i + step17)) ;
if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 916;BA.debugLine="Dim m As Map = Lista.Get(i)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lista.Get(_i)));
 //BA.debugLineNum = 917;BA.debugLine="Dim p As B4XView";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 918;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 919;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, LAlbaran_Cabecera.";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._lalbaran_cabecera._asview().getWidth(),parent.__c.DipToCurrent((int) (26)));
 //BA.debugLineNum = 920;BA.debugLine="p.LoadLayout(\"LAlbaran_Cabecera_Panel.bal\")";
_p.LoadLayout("LAlbaran_Cabecera_Panel.bal",ba);
 //BA.debugLineNum = 921;BA.debugLine="p.Color=Colors.White";
_p.setColor(parent.__c.Colors.White);
 //BA.debugLineNum = 923;BA.debugLine="Dim Fech As Long";
_fech = 0L;
 //BA.debugLineNum = 924;BA.debugLine="DateTime.DateFormat=\"yyyy-MM-dd HH:mm:ss\"";
parent.__c.DateTime.setDateFormat("yyyy-MM-dd HH:mm:ss");
 //BA.debugLineNum = 925;BA.debugLine="If m.Get(\"Fecha\")<>\"\" Then Fech=DateTime.DatePa";
if (true) break;

case 19:
//if
this.state = 24;
if ((_m.Get((Object)("Fecha"))).equals((Object)("")) == false) { 
this.state = 21;
;}if (true) break;

case 21:
//C
this.state = 24;
_fech = parent.__c.DateTime.DateParse(BA.ObjectToString(_m.Get((Object)("Fecha"))));
if (true) break;

case 24:
//C
this.state = 29;
;
 //BA.debugLineNum = 926;BA.debugLine="DateTime.DateFormat=\"dd/MM/yyyy HH:mm:ss\"";
parent.__c.DateTime.setDateFormat("dd/MM/yyyy HH:mm:ss");
 //BA.debugLineNum = 927;BA.debugLine="LAlbaran_Cab_Fecha.Text= DateTime.Date(Fech)";
parent._lalbaran_cab_fecha.setText(BA.ObjectToCharSequence(parent.__c.DateTime.Date(_fech)));
 //BA.debugLineNum = 928;BA.debugLine="LAlbaran_Cab_Obra.text= m.Get(\"Obra\")";
parent._lalbaran_cab_obra.setText(BA.ObjectToCharSequence(_m.Get((Object)("Obra"))));
 //BA.debugLineNum = 929;BA.debugLine="LAlbaran_Cab_Destino.text= m.Get(\"Destino\")";
parent._lalbaran_cab_destino.setText(BA.ObjectToCharSequence(_m.Get((Object)("Destino"))));
 //BA.debugLineNum = 930;BA.debugLine="LAlbaran_Cab_Num_Albaran.text= m.Get(\"Num_Mov\")";
parent._lalbaran_cab_num_albaran.setText(BA.ObjectToCharSequence(_m.Get((Object)("Num_Mov"))));
 //BA.debugLineNum = 931;BA.debugLine="LAlbaran_Cabecera.Add(p,m.Get(\"Num_Mov\"))";
parent._lalbaran_cabecera._add(_p,_m.Get((Object)("Num_Mov")));
 if (true) break;
if (true) break;

case 25:
//C
this.state = 26;
;
 if (true) break;

case 26:
//C
this.state = -1;
;
 //BA.debugLineNum = 935;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 936;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _lldm_itemclick(int _index,Object _value) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
String _clasif = "";
String _cantpendiente = "";
String _cantrecibida = "";
int _cantpend = 0;
int _cantrec = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
 //BA.debugLineNum = 475;BA.debugLine="Private Sub LLdM_ItemClick (Index As Int, Value As";
 //BA.debugLineNum = 476;BA.debugLine="phone.HideKeyboard(B4XPages.GetNativeParent(Me))";
_phone.HideKeyboard(_b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,this));
 //BA.debugLineNum = 479;BA.debugLine="If LLdM_Lin_Selec >= 0 Then";
if (_lldm_lin_selec>=0) { 
 //BA.debugLineNum = 480;BA.debugLine="Dim p As B4XView = LLdM.GetPanel(LLdM_Lin_Selec)";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _lldm._getpanel(_lldm_lin_selec);
 //BA.debugLineNum = 481;BA.debugLine="Dim Clasif As String = p.GetView(0).GetView(3).T";
_clasif = _p.GetView((int) (0)).GetView((int) (3)).getText();
 //BA.debugLineNum = 482;BA.debugLine="Dim CantPendiente As String = p.GetView(0).GetVi";
_cantpendiente = _p.GetView((int) (0)).GetView((int) (13)).getText();
 //BA.debugLineNum = 483;BA.debugLine="Dim CantRecibida As String = p.GetView(0).GetVie";
_cantrecibida = _p.GetView((int) (0)).GetView((int) (14)).getText();
 //BA.debugLineNum = 484;BA.debugLine="Log(CantRecibida & \"-\" & CantPendiente)";
__c.LogImpl("42424841",_cantrecibida+"-"+_cantpendiente,0);
 //BA.debugLineNum = 485;BA.debugLine="If Clasif = \"ST\" Or Clasif = \"CONTENEDOR\" Then";
if ((_clasif).equals("ST") || (_clasif).equals("CONTENEDOR")) { 
 //BA.debugLineNum = 486;BA.debugLine="p.Color = Colors.RGB(109, 217, 255)";
_p.setColor(__c.Colors.RGB((int) (109),(int) (217),(int) (255)));
 }else if((_cantpendiente).equals("") || (_cantpendiente).equals("null")) { 
 //BA.debugLineNum = 488;BA.debugLine="p.Color = Colors.RGB(240, 240, 240)   'Gris";
_p.setColor(__c.Colors.RGB((int) (240),(int) (240),(int) (240)));
 }else {
 //BA.debugLineNum = 490;BA.debugLine="Dim cantPend As Int = CantPendiente";
_cantpend = (int)(Double.parseDouble(_cantpendiente));
 //BA.debugLineNum = 491;BA.debugLine="Dim cantRec As Int = CantRecibida";
_cantrec = (int)(Double.parseDouble(_cantrecibida));
 //BA.debugLineNum = 497;BA.debugLine="If cantPend = 0 Then";
if (_cantpend==0) { 
 //BA.debugLineNum = 498;BA.debugLine="p.Color = Colors.RGB(225, 255, 192)    'Verde";
_p.setColor(__c.Colors.RGB((int) (225),(int) (255),(int) (192)));
 }else if(_cantrec==0) { 
 //BA.debugLineNum = 500;BA.debugLine="p.Color = Colors.RGB(255, 192, 192)    'Rojo (";
_p.setColor(__c.Colors.RGB((int) (255),(int) (192),(int) (192)));
 }else if(_cantpend>0 && _cantrec>0) { 
 //BA.debugLineNum = 502;BA.debugLine="p.Color = Colors.RGB(255, 255, 192)    'Amaril";
_p.setColor(__c.Colors.RGB((int) (255),(int) (255),(int) (192)));
 };
 };
 };
 //BA.debugLineNum = 508;BA.debugLine="LLdM_Lin_Selec = Index";
_lldm_lin_selec = _index;
 //BA.debugLineNum = 509;BA.debugLine="Dim pnl As B4XView = LLdM.GetPanel(Index)";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = _lldm._getpanel(_index);
 //BA.debugLineNum = 510;BA.debugLine="pnl.Color = Colors.ARGB(125, 161, 243, 255)";
_pnl.setColor(__c.Colors.ARGB((int) (125),(int) (161),(int) (243),(int) (255)));
 //BA.debugLineNum = 511;BA.debugLine="Log(LLdM_Lin_Selec)";
__c.LogImpl("42424868",BA.NumberToString(_lldm_lin_selec),0);
 //BA.debugLineNum = 534;BA.debugLine="End Sub";
return "";
}
public String  _lldm_itemlongclick(int _index,Object _value) throws Exception{
 //BA.debugLineNum = 1058;BA.debugLine="Private Sub LLdM_ItemLongClick (Index As Int, Valu";
 //BA.debugLineNum = 1060;BA.debugLine="End Sub";
return "";
}
public String  _manual_guardar_click() throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
 //BA.debugLineNum = 870;BA.debugLine="Private Sub Manual_Guardar_Click";
 //BA.debugLineNum = 871;BA.debugLine="If Manual_Descripcion.text<>\"\" And IsNumber(Manua";
if ((_manual_descripcion.getText()).equals("") == false && __c.IsNumber(_manual_cantidad.getText())) { 
 //BA.debugLineNum = 872;BA.debugLine="Dim p As B4XView";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 873;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 874;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.Wi";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_l_albaran._asview().getWidth(),__c.DipToCurrent((int) (60)));
 //BA.debugLineNum = 875;BA.debugLine="p.LoadLayout(\"LAlbaran_Panel.bal\")";
_p.LoadLayout("LAlbaran_Panel.bal",ba);
 //BA.debugLineNum = 876;BA.debugLine="p.Color=Colors.White";
_p.setColor(__c.Colors.White);
 //BA.debugLineNum = 878;BA.debugLine="LAlbaran_Id.Text=0";
_lalbaran_id.setText(BA.ObjectToCharSequence(0));
 //BA.debugLineNum = 879;BA.debugLine="LAlbaran_Descripcion.Text=Manual_Descripcion.tex";
_lalbaran_descripcion.setText(BA.ObjectToCharSequence(_manual_descripcion.getText()));
 //BA.debugLineNum = 880;BA.debugLine="LAlbaran_Obra.Text=Ppal_Obra.text";
_lalbaran_obra.setText(BA.ObjectToCharSequence(_ppal_obra.getText()));
 //BA.debugLineNum = 881;BA.debugLine="LAlbaran_Plano.Text=Manual_Cod_Pieza.text";
_lalbaran_plano.setText(BA.ObjectToCharSequence(_manual_cod_pieza.getText()));
 //BA.debugLineNum = 882;BA.debugLine="LAlbaran_Cantidad.Text=Manual_Cantidad.Text";
_lalbaran_cantidad.setText(BA.ObjectToCharSequence(_manual_cantidad.getText()));
 //BA.debugLineNum = 883;BA.debugLine="LAlbaran_Comentarios.Text=Manual_Notas.text";
_lalbaran_comentarios.setText(BA.ObjectToCharSequence(_manual_notas.getText()));
 //BA.debugLineNum = 884;BA.debugLine="L_Albaran.Add(p,\"\")";
_l_albaran._add(_p,(Object)(""));
 //BA.debugLineNum = 886;BA.debugLine="AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue =";
_as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/  = BA.NumberToString((double)(Double.parseDouble(_as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/ ))+1);
 //BA.debugLineNum = 887;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
_as_tabmenuadvanced1._refresh /*String*/ ();
 }else {
 //BA.debugLineNum = 889;BA.debugLine="ToastMessageShow(\"Descripción debe estar rellena";
__c.ToastMessageShow(BA.ObjectToCharSequence("Descripción debe estar rellenado y cantidad debe ser un número"),__c.False);
 };
 //BA.debugLineNum = 893;BA.debugLine="End Sub";
return "";
}
public String  _manual_obra_textchanged(String _old,String _new) throws Exception{
 //BA.debugLineNum = 862;BA.debugLine="Private Sub Manual_Obra_TextChanged (Old As String";
 //BA.debugLineNum = 863;BA.debugLine="If New.Length>Old.Length Then";
if (_new.length()>_old.length()) { 
 //BA.debugLineNum = 864;BA.debugLine="If New.Length=2 Then";
if (_new.length()==2) { 
 //BA.debugLineNum = 865;BA.debugLine="Manual_Obra.Text=Ppal_Obra.Text & \"/\"";
_manual_obra.setText(BA.ObjectToCharSequence(_ppal_obra.getText()+"/"));
 //BA.debugLineNum = 866;BA.debugLine="Manual_Obra.SelectionStart=3";
_manual_obra.setSelectionStart((int) (3));
 };
 };
 //BA.debugLineNum = 869;BA.debugLine="End Sub";
return "";
}
public String  _menupop_config() throws Exception{
 //BA.debugLineNum = 770;BA.debugLine="Private Sub MenuPop_Config";
 //BA.debugLineNum = 771;BA.debugLine="pop.Initialize(Root,Me,\"pop\")";
_pop._initialize /*String*/ (ba,_root,this,"pop");
 //BA.debugLineNum = 772;BA.debugLine="pop.ActivityHasActionBar = True";
_pop._setactivityhasactionbar(__c.True);
 //BA.debugLineNum = 773;BA.debugLine="pop.OrientationVertical = pop.OrientationVertical";
_pop._setorientationvertical(_pop._getorientationvertical_bottom /*String*/ ());
 //BA.debugLineNum = 774;BA.debugLine="pop.ItemLabelProperties.BackgroundColor = xui.Col";
_pop._getitemlabelproperties /*b4a.ldm.aspopupmenu._aspm_itemlabelproperties*/ ().BackgroundColor /*int*/  = _xui.Color_ARGB((int) (152),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 775;BA.debugLine="pop.ItemBackgroundColor=xui.Color_White";
_pop._setitembackgroundcolor(_xui.Color_White);
 //BA.debugLineNum = 776;BA.debugLine="pop.ItemLabelProperties.TextColor=xui.Color_Black";
_pop._getitemlabelproperties /*b4a.ldm.aspopupmenu._aspm_itemlabelproperties*/ ().TextColor /*int*/  = _xui.Color_Black;
 //BA.debugLineNum = 777;BA.debugLine="pop.DividerEnabled = True";
_pop._setdividerenabled(__c.True);
 //BA.debugLineNum = 778;BA.debugLine="pop.DividerHeight = 1dip";
_pop._setdividerheight((float) (__c.DipToCurrent((int) (1))));
 //BA.debugLineNum = 779;BA.debugLine="pop.DividerColor = xui.Color_Black";
_pop._setdividercolor(_xui.Color_Black);
 //BA.debugLineNum = 780;BA.debugLine="pop.TitleLabelProperties.BackgroundColor = xui.Co";
_pop._gettitlelabelproperties /*b4a.ldm.aspopupmenu._aspm_titlelabelproperties*/ ().BackgroundColor /*int*/  = _xui.Color_ARGB((int) (255),(int) (3),(int) (155),(int) (229));
 //BA.debugLineNum = 781;BA.debugLine="pop.TitleLabelProperties.TextColor = xui.Color_Wh";
_pop._gettitlelabelproperties /*b4a.ldm.aspopupmenu._aspm_titlelabelproperties*/ ().TextColor /*int*/  = _xui.Color_White;
 //BA.debugLineNum = 782;BA.debugLine="pop.AddTitle(\"Opciones\",30dip)";
_pop._addtitle /*String*/ ("Opciones",(float) (__c.DipToCurrent((int) (30))));
 //BA.debugLineNum = 783;BA.debugLine="pop.MenuCornerRadius = 10dip";
_pop._setmenucornerradius(__c.DipToCurrent((int) (10)));
 //BA.debugLineNum = 784;BA.debugLine="pop.AddMenuItem(\"Cambiar la cantidad\",\"Cantidad\")";
_pop._addmenuitem /*String*/ ("Cambiar la cantidad",(Object)("Cantidad"));
 //BA.debugLineNum = 785;BA.debugLine="pop.AddMenuItem(\"Cambiar observaciones\",\"Observac";
_pop._addmenuitem /*String*/ ("Cambiar observaciones",(Object)("Observaciones"));
 //BA.debugLineNum = 786;BA.debugLine="pop.AddMenuItem(\"Eliminar linea\",\"Eliminar_Lin\")";
_pop._addmenuitem /*String*/ ("Eliminar linea",(Object)("Eliminar_Lin"));
 //BA.debugLineNum = 787;BA.debugLine="pop.AddMenuItem(\"Eliminar albaran\",\"Eliminar_Alb\"";
_pop._addmenuitem /*String*/ ("Eliminar albaran",(Object)("Eliminar_Alb"));
 //BA.debugLineNum = 788;BA.debugLine="End Sub";
return "";
}
public String  _panel_ppal_categoria_click() throws Exception{
 //BA.debugLineNum = 1067;BA.debugLine="Private Sub Panel_Ppal_Categoria_Click";
 //BA.debugLineNum = 1068;BA.debugLine="Panel_Ppal_Categoria.Visible=False";
_panel_ppal_categoria.setVisible(__c.False);
 //BA.debugLineNum = 1069;BA.debugLine="End Sub";
return "";
}
public String  _pop_itemclicked(int _index,Object _tag) throws Exception{
 //BA.debugLineNum = 789;BA.debugLine="Private Sub pop_ItemClicked(Index As Int,Tag As Ob";
 //BA.debugLineNum = 790;BA.debugLine="Log(Index)";
__c.LogImpl("42949121",BA.NumberToString(_index),0);
 //BA.debugLineNum = 791;BA.debugLine="Log(Tag)";
__c.LogImpl("42949122",BA.ObjectToString(_tag),0);
 //BA.debugLineNum = 792;BA.debugLine="If Tag=\"Cantidad\" Then Albaran_Editar";
if ((_tag).equals((Object)("Cantidad"))) { 
_albaran_editar();};
 //BA.debugLineNum = 793;BA.debugLine="If Tag=\"Observaciones\" Then Albaran_Comentarios";
if ((_tag).equals((Object)("Observaciones"))) { 
_albaran_comentarios();};
 //BA.debugLineNum = 794;BA.debugLine="If Tag=\"Eliminar_Lin\" Then Albaran_Borrar_Linea";
if ((_tag).equals((Object)("Eliminar_Lin"))) { 
_albaran_borrar_linea();};
 //BA.debugLineNum = 795;BA.debugLine="If Tag=\"Eliminar_Alb\" Then Albaran_Borrar";
if ((_tag).equals((Object)("Eliminar_Alb"))) { 
_albaran_borrar();};
 //BA.debugLineNum = 796;BA.debugLine="End Sub";
return "";
}
public String  _ppal_categ_label_click() throws Exception{
 //BA.debugLineNum = 1062;BA.debugLine="Private Sub Ppal_Categ_Label_Click";
 //BA.debugLineNum = 1063;BA.debugLine="Panel_Ppal_Categoria.BringToFront";
_panel_ppal_categoria.BringToFront();
 //BA.debugLineNum = 1064;BA.debugLine="Panel_Ppal_Categoria.Visible=True";
_panel_ppal_categoria.setVisible(__c.True);
 //BA.debugLineNum = 1065;BA.debugLine="End Sub";
return "";
}
public String  _ppal_destino_itemclick(int _position,Object _value) throws Exception{
 //BA.debugLineNum = 760;BA.debugLine="Private Sub Ppal_Destino_ItemClick (Position As In";
 //BA.debugLineNum = 761;BA.debugLine="If Ppal_Destino.SelectedIndex>0 Then";
if (_ppal_destino.getSelectedIndex()>0) { 
 //BA.debugLineNum = 762;BA.debugLine="Albaran_Destino.Text=Ppal_Destino.SelectedItem";
_albaran_destino.setText(BA.ObjectToCharSequence(_ppal_destino.getSelectedItem()));
 };
 //BA.debugLineNum = 764;BA.debugLine="End Sub";
return "";
}
public void  _ppal_enviar_click() throws Exception{
ResumableSub_Ppal_Enviar_Click rsub = new ResumableSub_Ppal_Enviar_Click(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Ppal_Enviar_Click extends BA.ResumableSub {
public ResumableSub_Ppal_Enviar_Click(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
String _resultado = "";
anywheresoftware.b4a.objects.collections.List _listarutas = null;
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
boolean _ll_selec = false;
String _plano = "";
String _descripcion = "";
boolean _tiene_plano = false;
String _fichero = "";
String _rutaremota = "";
String _serverpath = "";
boolean _success = false;
b4a.ldm.mailcreator _msg = null;
String _asunto = "";
int step4;
int limit4;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 1072;BA.debugLine="Dim resultado As String = \"\"";
_resultado = "";
 //BA.debugLineNum = 1073;BA.debugLine="Dim ListaRutas As List";
_listarutas = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1074;BA.debugLine="ListaRutas.Initialize";
_listarutas.Initialize();
 //BA.debugLineNum = 1075;BA.debugLine="For i = 0 To LLdM.Size - 1";
if (true) break;

case 1:
//for
this.state = 16;
step4 = 1;
limit4 = (int) (parent._lldm._getsize()-1);
_i = (int) (0) ;
this.state = 17;
if (true) break;

case 17:
//C
this.state = 16;
if ((step4 > 0 && _i <= limit4) || (step4 < 0 && _i >= limit4)) this.state = 3;
if (true) break;

case 18:
//C
this.state = 17;
_i = ((int)(0 + _i + step4)) ;
if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 1076;BA.debugLine="Dim pnl As B4XView = LLdM.GetPanel(i)";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._lldm._getpanel(_i);
 //BA.debugLineNum = 1077;BA.debugLine="Dim LL_Selec As Boolean = pnl.GetView(0).GetView";
_ll_selec = _pnl.GetView((int) (0)).GetView((int) (16)).getChecked();
 //BA.debugLineNum = 1078;BA.debugLine="Dim Plano As String =  pnl.GetView(0).GetView(4)";
_plano = _pnl.GetView((int) (0)).GetView((int) (4)).getText();
 //BA.debugLineNum = 1079;BA.debugLine="Dim Descripcion As String =  pnl.GetView(0).GetV";
_descripcion = _pnl.GetView((int) (0)).GetView((int) (1)).getText();
 //BA.debugLineNum = 1080;BA.debugLine="Dim Tiene_Plano As Boolean =pnl.GetView(0).GetVi";
_tiene_plano = _pnl.GetView((int) (0)).GetView((int) (12)).getVisible();
 //BA.debugLineNum = 1081;BA.debugLine="If LL_Selec Then";
if (true) break;

case 4:
//if
this.state = 15;
if (_ll_selec) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 1082;BA.debugLine="resultado = resultado & Plano & \" - \" & Descrip";
_resultado = _resultado+_plano+" - "+_descripcion+parent.__c.CRLF;
 //BA.debugLineNum = 1083;BA.debugLine="Dim Fichero As String = pnl.GetView(0).GetView(";
_fichero = _pnl.GetView((int) (0)).GetView((int) (4)).getText()+".PDF";
 //BA.debugLineNum = 1086;BA.debugLine="If File.Exists(Starter.Provider.SharedFolder, F";
if (true) break;

case 7:
//if
this.state = 14;
if (parent.__c.File.Exists(parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_fichero)==parent.__c.False && _tiene_plano==parent.__c.True) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 1087;BA.debugLine="Starter.ftp.Initialize(\"ftp\", Starter.ftp_Host";
parent._starter._ftp /*anywheresoftware.b4a.net.FTPWrapper*/ .Initialize(ba,"ftp",parent._starter._ftp_host /*String*/ ,(int) (21),parent._starter._ftp_usuario /*String*/ ,parent._starter._ftp_clave /*String*/ );
 //BA.debugLineNum = 1088;BA.debugLine="Starter.ftp.PassiveMode = True";
parent._starter._ftp /*anywheresoftware.b4a.net.FTPWrapper*/ .setPassiveMode(parent.__c.True);
 //BA.debugLineNum = 1089;BA.debugLine="Dim RutaRemota As String = Starter.ftp_Ruta_Pl";
_rutaremota = parent._starter._ftp_ruta_planos /*String*/ +parent._ppal_obra.getText().replace("/","-")+"/"+_fichero;
 //BA.debugLineNum = 1090;BA.debugLine="ProgressDialogShow(\"Descargando \" & Fichero)";
parent.__c.ProgressDialogShow(ba,BA.ObjectToCharSequence("Descargando "+_fichero));
 //BA.debugLineNum = 1091;BA.debugLine="Starter.ftp.DownloadFile(RutaRemota, False, St";
parent._starter._ftp /*anywheresoftware.b4a.net.FTPWrapper*/ .DownloadFile(ba,_rutaremota,parent.__c.False,parent._starter._provider /*b4a.ldm.fileprovider*/ ._sharedfolder /*String*/ ,_fichero);
 //BA.debugLineNum = 1092;BA.debugLine="Wait For ftp_DownloadCompleted(ServerPath As S";
parent.__c.WaitFor("ftp_downloadcompleted", ba, this, null);
this.state = 19;
return;
case 19:
//C
this.state = 10;
_serverpath = (String) result[0];
_success = (Boolean) result[1];
;
 //BA.debugLineNum = 1093;BA.debugLine="ProgressDialogHide";
parent.__c.ProgressDialogHide();
 //BA.debugLineNum = 1094;BA.debugLine="If Success = False Then";
if (true) break;

case 10:
//if
this.state = 13;
if (_success==parent.__c.False) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 1095;BA.debugLine="ToastMessageShow(\"Error descargando \" & Fiche";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Error descargando "+_fichero),parent.__c.False);
 //BA.debugLineNum = 1096;BA.debugLine="Continue";
this.state = 18;
if (true) break;;
 if (true) break;

case 13:
//C
this.state = 14;
;
 //BA.debugLineNum = 1098;BA.debugLine="ListaRutas.Add(Fichero)";
_listarutas.Add((Object)(_fichero));
 if (true) break;

case 14:
//C
this.state = 15;
;
 if (true) break;

case 15:
//C
this.state = 18;
;
 if (true) break;
if (true) break;

case 16:
//C
this.state = -1;
;
 //BA.debugLineNum = 1105;BA.debugLine="Log(resultado)";
parent.__c.LogImpl("44063266",_resultado,0);
 //BA.debugLineNum = 1160;BA.debugLine="Dim msg As MailCreator";
_msg = new b4a.ldm.mailcreator();
 //BA.debugLineNum = 1161;BA.debugLine="msg.Initialize";
_msg._initialize /*String*/ (ba);
 //BA.debugLineNum = 1162;BA.debugLine="msg.HtmlBody = True";
_msg._htmlbody /*boolean*/  = parent.__c.True;
 //BA.debugLineNum = 1163;BA.debugLine="Dim Asunto As String = LL_Obra.Text & \" - Necesi";
_asunto = parent._ll_obra.getText()+" - Necesito material";
 //BA.debugLineNum = 1165;BA.debugLine="msg.Subject = Asunto";
_msg._subject /*String*/  = _asunto;
 //BA.debugLineNum = 1167;BA.debugLine="msg.ToList.Add(\"d.perez@equimodal.com\")";
_msg._tolist /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)("d.perez@equimodal.com"));
 //BA.debugLineNum = 1183;BA.debugLine="Log(msg)";
parent.__c.LogImpl("44063344",BA.ObjectToString(_msg),0);
 //BA.debugLineNum = 1184;BA.debugLine="Starter.Send(msg)";
parent._starter._send /*void*/ (_msg);
 //BA.debugLineNum = 1187;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _ppal_ldm_filtrar_click() throws Exception{
 //BA.debugLineNum = 472;BA.debugLine="Private Sub Ppal_LdM_Filtrar_Click";
 //BA.debugLineNum = 473;BA.debugLine="Filtrar_LdM";
_filtrar_ldm();
 //BA.debugLineNum = 474;BA.debugLine="End Sub";
return "";
}
public void  _ppal_ldm_selecionar_click() throws Exception{
ResumableSub_Ppal_LdM_Selecionar_Click rsub = new ResumableSub_Ppal_LdM_Selecionar_Click(this);
rsub.resume(ba, null);
}
public static class ResumableSub_Ppal_LdM_Selecionar_Click extends BA.ResumableSub {
public ResumableSub_Ppal_LdM_Selecionar_Click(b4a.ldm.b4xmainpage parent) {
this.parent = parent;
}
b4a.ldm.b4xmainpage parent;
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
b4a.ldm.b4xdialog _dialog = null;
b4a.ldm.b4xinputtemplate _input = null;
int _result = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 536;BA.debugLine="If LLdM_Lin_Selec>=0 Then";
if (true) break;

case 1:
//if
this.state = 11;
if (parent._lldm_lin_selec>=0) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 537;BA.debugLine="Dim pnl As B4XView = LLdM.GetPanel(LLdM_Lin_Sele";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = parent._lldm._getpanel(parent._lldm_lin_selec);
 //BA.debugLineNum = 539;BA.debugLine="Private dialog As B4XDialog";
_dialog = new b4a.ldm.b4xdialog();
 //BA.debugLineNum = 540;BA.debugLine="dialog.Initialize(B4XPages.GetNativeParent(Me))";
_dialog._initialize /*String*/ (ba,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent).getObject())));
 //BA.debugLineNum = 541;BA.debugLine="dialog.Title = \"Cantidad\"";
_dialog._title /*Object*/  = (Object)("Cantidad");
 //BA.debugLineNum = 542;BA.debugLine="Dim input As B4XInputTemplate";
_input = new b4a.ldm.b4xinputtemplate();
 //BA.debugLineNum = 543;BA.debugLine="input.Initialize";
_input._initialize /*String*/ (ba);
 //BA.debugLineNum = 544;BA.debugLine="input.lblTitle.Text = \"Indica la cantidad que va";
_input._lbltitle /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setText(BA.ObjectToCharSequence("Indica la cantidad que vas a cargar"));
 //BA.debugLineNum = 545;BA.debugLine="input.Text=pnl.GetView(0).GetView(5).text";
_input._text /*String*/  = _pnl.GetView((int) (0)).GetView((int) (5)).getText();
 //BA.debugLineNum = 546;BA.debugLine="input.ConfigureForNumbers(False, False)";
_input._configurefornumbers /*String*/ (parent.__c.False,parent.__c.False);
 //BA.debugLineNum = 547;BA.debugLine="input.TextField1.SetSelection(0,0)";
_input._textfield1 /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .SetSelection((int) (0),(int) (0));
 //BA.debugLineNum = 548;BA.debugLine="Wait For (dialog.ShowTemplate(input, \"OK\", \"\", \"";
parent.__c.WaitFor("complete", ba, this, _dialog._showtemplate /*anywheresoftware.b4a.keywords.Common.ResumableSubWrapper*/ ((Object)(_input),(Object)("OK"),(Object)(""),(Object)("CANCEL")));
this.state = 12;
return;
case 12:
//C
this.state = 4;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 549;BA.debugLine="If Result = xui.DialogResponse_Positive Then";
if (true) break;

case 4:
//if
this.state = 7;
if (_result==parent._xui.DialogResponse_Positive) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 554;BA.debugLine="Dim p As B4XView";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 555;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 556;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.W";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._l_albaran._asview().getWidth(),parent.__c.DipToCurrent((int) (60)));
 //BA.debugLineNum = 557;BA.debugLine="p.LoadLayout(\"LAlbaran_Panel.bal\")";
_p.LoadLayout("LAlbaran_Panel.bal",ba);
 //BA.debugLineNum = 558;BA.debugLine="p.Color=Colors.White";
_p.setColor(parent.__c.Colors.White);
 //BA.debugLineNum = 560;BA.debugLine="LAlbaran_Id.Text=pnl.GetView(0).GetView(9).text";
parent._lalbaran_id.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (9)).getText()));
 //BA.debugLineNum = 561;BA.debugLine="LAlbaran_Descripcion.Text=pnl.GetView(0).GetVie";
parent._lalbaran_descripcion.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (1)).getText()));
 //BA.debugLineNum = 562;BA.debugLine="LAlbaran_Obra.Text=pnl.GetView(0).GetView(2).te";
parent._lalbaran_obra.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (2)).getText()));
 //BA.debugLineNum = 563;BA.debugLine="LAlbaran_Clasif.Text=pnl.GetView(0).GetView(3).";
parent._lalbaran_clasif.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (3)).getText()));
 //BA.debugLineNum = 564;BA.debugLine="LAlbaran_Plano.Text=pnl.GetView(0).GetView(4).t";
parent._lalbaran_plano.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (4)).getText()));
 //BA.debugLineNum = 565;BA.debugLine="LAlbaran_Cantidad.Text=input.Text";
parent._lalbaran_cantidad.setText(BA.ObjectToCharSequence(_input._text /*String*/ ));
 //BA.debugLineNum = 566;BA.debugLine="LAlbaran_Comentarios.Text=pnl.GetView(0).GetVie";
parent._lalbaran_comentarios.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (6)).getText()));
 //BA.debugLineNum = 567;BA.debugLine="LAlbaran_Orden.Text=pnl.GetView(0).GetView(7).t";
parent._lalbaran_orden.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (7)).getText()));
 //BA.debugLineNum = 568;BA.debugLine="LAlbaran_LL_Entregado.Text=pnl.GetView(0).GetVi";
parent._lalbaran_ll_entregado.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (11)).getText()));
 //BA.debugLineNum = 569;BA.debugLine="LAlbaran_LL_Pendiente.Text=pnl.GetView(0).GetVi";
parent._lalbaran_ll_pendiente.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (10)).getText()));
 //BA.debugLineNum = 570;BA.debugLine="L_Albaran.Add(p,LLdM_Lin_Selec)";
parent._l_albaran._add(_p,(Object)(parent._lldm_lin_selec));
 //BA.debugLineNum = 572;BA.debugLine="LdM_Lineas_Ocultas.Add(pnl.GetView(0).GetView(9";
parent._ldm_lineas_ocultas.Add((Object)(_pnl.GetView((int) (0)).GetView((int) (9)).getText()));
 //BA.debugLineNum = 574;BA.debugLine="AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue =";
parent._as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/  = BA.NumberToString((double)(Double.parseDouble(parent._as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/ ))+1);
 //BA.debugLineNum = 575;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
parent._as_tabmenuadvanced1._refresh /*String*/ ();
 //BA.debugLineNum = 578;BA.debugLine="LLdM.AnimationDuration=0	'Hay que poner tiempo";
parent._lldm._animationduration = (int) (0);
 //BA.debugLineNum = 579;BA.debugLine="LLdM.ResizeItem(LLdM_Lin_Selec,0)";
parent._lldm._resizeitem(parent._lldm_lin_selec,(int) (0));
 if (true) break;
;
 //BA.debugLineNum = 587;BA.debugLine="If pnl.GetView(0).GetView(4).text=\"HH64\" Then";

case 7:
//if
this.state = 10;
if ((_pnl.GetView((int) (0)).GetView((int) (4)).getText()).equals("HH64")) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 588;BA.debugLine="ToastMessageShow(\"Has seleccionado bisagras. Re";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Has seleccionado bisagras. Recuerda incluir el mismo número de varillas y de arandelas. Automáticamente se incluye en el albarán"),parent.__c.True);
 //BA.debugLineNum = 590;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 591;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.W";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._l_albaran._asview().getWidth(),parent.__c.DipToCurrent((int) (60)));
 //BA.debugLineNum = 592;BA.debugLine="p.LoadLayout(\"LAlbaran_Panel.bal\")";
_p.LoadLayout("LAlbaran_Panel.bal",ba);
 //BA.debugLineNum = 593;BA.debugLine="p.Color=Colors.White";
_p.setColor(parent.__c.Colors.White);
 //BA.debugLineNum = 594;BA.debugLine="LAlbaran_Id.Text=\"0\"";
parent._lalbaran_id.setText(BA.ObjectToCharSequence("0"));
 //BA.debugLineNum = 595;BA.debugLine="LAlbaran_Descripcion.Text=\"Bulón bisagra 60 L=9";
parent._lalbaran_descripcion.setText(BA.ObjectToCharSequence("Bulón bisagra 60 L=95"));
 //BA.debugLineNum = 596;BA.debugLine="LAlbaran_Obra.Text=pnl.GetView(0).GetView(2).te";
parent._lalbaran_obra.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (2)).getText()));
 //BA.debugLineNum = 597;BA.debugLine="LAlbaran_Clasif.Text=\"CONT.PARTS\"";
parent._lalbaran_clasif.setText(BA.ObjectToCharSequence("CONT.PARTS"));
 //BA.debugLineNum = 598;BA.debugLine="LAlbaran_Plano.Text=\"TINOXØ12L6000\"";
parent._lalbaran_plano.setText(BA.ObjectToCharSequence("TINOXØ12L6000"));
 //BA.debugLineNum = 599;BA.debugLine="LAlbaran_Cantidad.Text=input.Text";
parent._lalbaran_cantidad.setText(BA.ObjectToCharSequence(_input._text /*String*/ ));
 //BA.debugLineNum = 600;BA.debugLine="LAlbaran_Comentarios.Text=\"\"";
parent._lalbaran_comentarios.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 601;BA.debugLine="LAlbaran_Orden.Text=\"\"";
parent._lalbaran_orden.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 602;BA.debugLine="LAlbaran_LL_Entregado.Text=0";
parent._lalbaran_ll_entregado.setText(BA.ObjectToCharSequence(0));
 //BA.debugLineNum = 603;BA.debugLine="LAlbaran_LL_Pendiente.Text=0";
parent._lalbaran_ll_pendiente.setText(BA.ObjectToCharSequence(0));
 //BA.debugLineNum = 604;BA.debugLine="L_Albaran.Add(p,LLdM_Lin_Selec)";
parent._l_albaran._add(_p,(Object)(parent._lldm_lin_selec));
 //BA.debugLineNum = 606;BA.debugLine="p=xui.CreatePanel(\"\")";
_p = parent._xui.CreatePanel(ba,"");
 //BA.debugLineNum = 607;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, L_Albaran.AsView.W";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent._l_albaran._asview().getWidth(),parent.__c.DipToCurrent((int) (60)));
 //BA.debugLineNum = 608;BA.debugLine="p.LoadLayout(\"LAlbaran_Panel.bal\")";
_p.LoadLayout("LAlbaran_Panel.bal",ba);
 //BA.debugLineNum = 609;BA.debugLine="p.Color=Colors.White";
_p.setColor(parent.__c.Colors.White);
 //BA.debugLineNum = 610;BA.debugLine="LAlbaran_Id.Text=\"0\"";
parent._lalbaran_id.setText(BA.ObjectToCharSequence("0"));
 //BA.debugLineNum = 611;BA.debugLine="LAlbaran_Descripcion.Text=\"Arandela de bisagra";
parent._lalbaran_descripcion.setText(BA.ObjectToCharSequence("Arandela de bisagra china"));
 //BA.debugLineNum = 612;BA.debugLine="LAlbaran_Obra.Text=pnl.GetView(0).GetView(2).te";
parent._lalbaran_obra.setText(BA.ObjectToCharSequence(_pnl.GetView((int) (0)).GetView((int) (2)).getText()));
 //BA.debugLineNum = 613;BA.debugLine="LAlbaran_Clasif.Text=\"CONT.PARTS\"";
parent._lalbaran_clasif.setText(BA.ObjectToCharSequence("CONT.PARTS"));
 //BA.debugLineNum = 614;BA.debugLine="LAlbaran_Plano.Text=\"ARANDELA_BISAGRA\"";
parent._lalbaran_plano.setText(BA.ObjectToCharSequence("ARANDELA_BISAGRA"));
 //BA.debugLineNum = 615;BA.debugLine="LAlbaran_Cantidad.Text=input.Text";
parent._lalbaran_cantidad.setText(BA.ObjectToCharSequence(_input._text /*String*/ ));
 //BA.debugLineNum = 616;BA.debugLine="LAlbaran_Comentarios.Text=\"\"";
parent._lalbaran_comentarios.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 617;BA.debugLine="LAlbaran_Orden.Text=\"\"";
parent._lalbaran_orden.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 618;BA.debugLine="LAlbaran_LL_Entregado.Text=0";
parent._lalbaran_ll_entregado.setText(BA.ObjectToCharSequence(0));
 //BA.debugLineNum = 619;BA.debugLine="LAlbaran_LL_Pendiente.Text=0";
parent._lalbaran_ll_pendiente.setText(BA.ObjectToCharSequence(0));
 //BA.debugLineNum = 620;BA.debugLine="L_Albaran.Add(p,LLdM_Lin_Selec)";
parent._l_albaran._add(_p,(Object)(parent._lldm_lin_selec));
 //BA.debugLineNum = 621;BA.debugLine="AS_TabMenuAdvanced1.GetTab(3).xTab.BadgeValue =";
parent._as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/  = BA.NumberToString((double)(Double.parseDouble(parent._as_tabmenuadvanced1._gettab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tabintern*/ ((int) (3)).xTab /*b4a.ldm.as_tabmenuadvanced._astabmenuadvanced_tab*/ .BadgeValue /*String*/ ))+2);
 //BA.debugLineNum = 622;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
parent._as_tabmenuadvanced1._refresh /*String*/ ();
 if (true) break;

case 10:
//C
this.state = 11;
;
 if (true) break;

case 11:
//C
this.state = -1;
;
 //BA.debugLineNum = 628;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _ppal_obra_textchanged(String _old,String _new) throws Exception{
ResumableSub_Ppal_Obra_TextChanged rsub = new ResumableSub_Ppal_Obra_TextChanged(this,_old,_new);
rsub.resume(ba, null);
}
public static class ResumableSub_Ppal_Obra_TextChanged extends BA.ResumableSub {
public ResumableSub_Ppal_Obra_TextChanged(b4a.ldm.b4xmainpage parent,String _old,String _new) {
this.parent = parent;
this._old = _old;
this._new = _new;
}
b4a.ldm.b4xmainpage parent;
String _old;
String _new;
String _consulta = "";
b4a.ldm.httpjob _job = null;
anywheresoftware.b4a.objects.collections.JSONParser _jp = null;
anywheresoftware.b4a.objects.collections.List _lista = null;
String _ult_destino = "";
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _m = null;
int step25;
int limit25;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 432;BA.debugLine="If New.Length>Old.Length Then";
if (true) break;

case 1:
//if
this.state = 8;
if (_new.length()>_old.length()) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 433;BA.debugLine="If New.Length=2 Then";
if (true) break;

case 4:
//if
this.state = 7;
if (_new.length()==2) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 434;BA.debugLine="Ppal_Obra.Text=Ppal_Obra.Text & \"/\"";
parent._ppal_obra.setText(BA.ObjectToCharSequence(parent._ppal_obra.getText()+"/"));
 //BA.debugLineNum = 437;BA.debugLine="Ppal_Obra.SelectionStart=3";
parent._ppal_obra.setSelectionStart((int) (3));
 if (true) break;

case 7:
//C
this.state = 8;
;
 if (true) break;
;
 //BA.debugLineNum = 440;BA.debugLine="If New.Length>=7 Then		'Revisa todos los destinos";

case 8:
//if
this.state = 35;
if (_new.length()>=7) { 
this.state = 10;
}if (true) break;

case 10:
//C
this.state = 11;
 //BA.debugLineNum = 441;BA.debugLine="phone.HideKeyboard(B4XPages.GetNativeParent(Me))";
parent._phone.HideKeyboard(parent._b4xpages._getnativeparent /*anywheresoftware.b4a.objects.ActivityWrapper*/ (ba,parent));
 //BA.debugLineNum = 442;BA.debugLine="Dim Consulta As String=\"Select * FROM \" & Starte";
_consulta = "Select * FROM "+parent._starter._bd_ldm /*String*/ +" WHERE Obra<>'' ";
 //BA.debugLineNum = 443;BA.debugLine="If Ppal_Obra.Text<>\"\" Then Consulta= Consulta &";
if (true) break;

case 11:
//if
this.state = 16;
if ((parent._ppal_obra.getText()).equals("") == false) { 
this.state = 13;
;}if (true) break;

case 13:
//C
this.state = 16;
_consulta = _consulta+" and Obra='"+parent._ppal_obra.getText()+"'";
if (true) break;

case 16:
//C
this.state = 17;
;
 //BA.debugLineNum = 444;BA.debugLine="Consulta=Consulta & \" ORDER BY Pos\"";
_consulta = _consulta+" ORDER BY Pos";
 //BA.debugLineNum = 445;BA.debugLine="Log(Consulta)";
parent.__c.LogImpl("42293774",_consulta,0);
 //BA.debugLineNum = 446;BA.debugLine="Dim job As HttpJob";
_job = new b4a.ldm.httpjob();
 //BA.debugLineNum = 447;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (ba,"",parent);
 //BA.debugLineNum = 448;BA.debugLine="job.PostString(\"equimodal.cloud/Almacen.php\", Co";
_job._poststring /*String*/ ("equimodal.cloud/Almacen.php",_consulta);
 //BA.debugLineNum = 449;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
parent.__c.WaitFor("jobdone", ba, this, (Object)(_job));
this.state = 36;
return;
case 36:
//C
this.state = 17;
_job = (b4a.ldm.httpjob) result[0];
;
 //BA.debugLineNum = 450;BA.debugLine="If job.Success Then";
if (true) break;

case 17:
//if
this.state = 34;
if (_job._success /*boolean*/ ) { 
this.state = 19;
}if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 451;BA.debugLine="Dim jp As JSONParser";
_jp = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 452;BA.debugLine="jp.Initialize(job.GetString)";
_jp.Initialize(_job._getstring /*String*/ ());
 //BA.debugLineNum = 453;BA.debugLine="Dim Lista As List = jp.NextArray";
_lista = new anywheresoftware.b4a.objects.collections.List();
_lista = _jp.NextArray();
 //BA.debugLineNum = 454;BA.debugLine="Log(\"Response from server: \" & job.GetString)";
parent.__c.LogImpl("42293783","Response from server: "+_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 456;BA.debugLine="Ppal_Destino.Clear";
parent._ppal_destino.Clear();
 //BA.debugLineNum = 457;BA.debugLine="Dim Ult_Destino As String=\"\"";
_ult_destino = "";
 //BA.debugLineNum = 458;BA.debugLine="Ppal_Destino.Add(\"DESTINO\")";
parent._ppal_destino.Add("DESTINO");
 //BA.debugLineNum = 460;BA.debugLine="For i = 0 To Lista.Size - 1";
if (true) break;

case 20:
//for
this.state = 33;
step25 = 1;
limit25 = (int) (_lista.getSize()-1);
_i = (int) (0) ;
this.state = 37;
if (true) break;

case 37:
//C
this.state = 33;
if ((step25 > 0 && _i <= limit25) || (step25 < 0 && _i >= limit25)) this.state = 22;
if (true) break;

case 38:
//C
this.state = 37;
_i = ((int)(0 + _i + step25)) ;
if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 462;BA.debugLine="Dim m As Map = Lista.Get(i)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lista.Get(_i)));
 //BA.debugLineNum = 463;BA.debugLine="If Ult_Destino<>m.Get(\"Pos\") Then";
if (true) break;

case 23:
//if
this.state = 32;
if ((_ult_destino).equals(BA.ObjectToString(_m.Get((Object)("Pos")))) == false) { 
this.state = 25;
}if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 464;BA.debugLine="If m.Get(\"Pos\")<>\"x\" And m.Get(\"Pos\")<>\"non\"";
if (true) break;

case 26:
//if
this.state = 31;
if ((_m.Get((Object)("Pos"))).equals((Object)("x")) == false && (_m.Get((Object)("Pos"))).equals((Object)("non")) == false) { 
this.state = 28;
;}if (true) break;

case 28:
//C
this.state = 31;
parent._ppal_destino.Add(BA.ObjectToString(_m.Get((Object)("Pos"))));
if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 465;BA.debugLine="Ult_Destino=m.Get(\"Pos\")";
_ult_destino = BA.ObjectToString(_m.Get((Object)("Pos")));
 if (true) break;

case 32:
//C
this.state = 38;
;
 if (true) break;
if (true) break;

case 33:
//C
this.state = 34;
;
 //BA.debugLineNum = 468;BA.debugLine="Ppal_Destino.SelectedIndex=0";
parent._ppal_destino.setSelectedIndex((int) (0));
 if (true) break;

case 34:
//C
this.state = 35;
;
 if (true) break;

case 35:
//C
this.state = -1;
;
 //BA.debugLineNum = 471;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
