B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=9.85
@EndOfDesignText@
#Region  Service Attributes 
	#StartAtBoot: False
	#ExcludeFromLibrary: True
#End Region

Sub Process_Globals
	'These global variables will be declared once when the application starts.
	'These variables can be accessed from all modules.
	'These global variables will be declared once when the application starts.
	'These variables can be accessed from all modules.
	
	'Private ClientId As String = "214752618902-mi7odrcsg745q2m7mnp6k0rpsr18tfma.apps.googleusercontent.com"
	'Private ClientId As String = "700937037121-nn61s5crar39a54orq5u0gl5rju4jnp2.apps.googleusercontent.com"
	'Private ClientId As String = "700937037121-bfdl6d7i2s6bc2h8mdt6iiqposnq2b01.apps.googleusercontent.com"
	Private Provider As FileProvider
	Public GoogleAuth As GoogleAuthorization	'Novedad GMAIL
	Public oauth2 As GoogleOAuth2
	Public ClientId As String = "986980711708-vkbfr74a1c60g0liocpb0a81atsf7eec.apps.googleusercontent.com"
	Public rp As RuntimePermissions
	Public Provider As FileProvider
	Dim ftp As FTP
		#If EQUIMODAL
	Dim Nombre_Aplicacion As String="LdM"
	Dim Vers As String="1.00"
	Dim Empresa As String="Equimodal"
	Dim Enlace_Php As String="https://equimodal.cloud/Almacen.php"
	Dim BD_LdM As String="LdM"
	Dim BD_Empleados As String="Empleados"
	Dim HCon_LdM As String="HCon_LdM"
	'Dim BD_Albaranes As String="Albaranes"
	'Dim BD_Albaranes_Cabecera As String="HCon_Albaranes_Cabecera"
	Dim BD_Movs_Cabecera As String="Movs_Cabecera"
	Dim BD_Movs_Lineas As String="Movs_Lineas"
	'Dim Grupo_Notif As String="general"
	Dim ftp_Host As String="equimodal.cloud"
	Dim ftp_Usuario As String="u466957278.dapesan"
	Dim ftp_Clave As String="Equimodal1975"
	'Dim ftp_Ruta_Planos As String="/public_html/Planos/"
	Dim ftp_Ruta_Planos As String="/Planos/"
	#End If
	#If CEN
	Dim Empresa As String="CEN"
		Dim Nombre_Aplicacion As String="FotoDoc-CEN"
		Dim Vers As String="1.02"
		Dim Enlace_Php As String="https://dapesan.tk/Almacen.php"
		Dim BD_Empleados As String="Empleados_CEN"
		Dim BD_Incidencias As String="Incidencias_CEN"
		Dim BD_Obras As String="Obras_CEN"
		Dim Grupo_Notif As String="general_CEN"
		Dim ftp_Host As String="dapesan.tk"
		Dim ftp_Usuario As String="u466957278.dapesan"
		Dim ftp_Clave As String="Equimodal1975"
		Dim ftp_Ruta As String="/Fotos_CEN/"
	#End If
End Sub

Sub Service_Create
	'This is the program entry point.
	'This is a good place to load resources that are not specific to a single activity.
	GoogleAuth.Initialize	'Novedad GMAIL
	oauth2.Initialize(Ppal, "oauth2", ClientId, "https://www.googleapis.com/auth/gmail.send")
	Provider.Initialize
End Sub

Sub Service_Start (StartingIntent As Intent)
	Service.StopAutomaticForeground 'Starter service can start in the foreground state in some edge cases.
End Sub

Sub Service_TaskRemoved
	'This event will be raised when the user removes the app from the recent apps list.
End Sub

'Return true to allow the OS default exceptions handler to handle the uncaught exception.
Sub Application_Error (Error As Exception, StackTrace As String) As Boolean
	Return True
End Sub

Sub Service_Destroy

End Sub

Public Sub SetButtonTintList(View As View, Disabled As Int, Enabled As Int)	'Para cambiar los colores de un check list
	Dim States(2,1) As Int
	Dim sd As StateListDrawable 'ignore
	States(0, 0) = sd.State_Enabled
	States(1, 0) = sd.State_Disabled
	Dim Color(2) As Int = Array As Int(Enabled, Disabled)
	Dim CSL As JavaObject
	CSL.InitializeNewInstance("android.content.res.ColorStateList",Array(States,Color))
	Dim jo As JavaObject
	jo.InitializeStatic("android.support.v4.widget.CompoundButtonCompat")
	jo.RunMethod("setButtonTintList", Array(View, CSL))
End Sub
Sub SetBackgroundTintList(View As View,Active As Int, Enabled As Int)
	Dim States(2,1) As Int
	States(0,0) = 16842908     'Active
	States(1,0) = 16842910    'Enabled
	Dim Color(2) As Int = Array As Int(Active,Enabled)
	Dim CSL As JavaObject
	CSL.InitializeNewInstance("android.content.res.ColorStateList",Array As Object(States,Color))
	Dim jo As JavaObject
	jo.InitializeStatic("android.support.v4.view.ViewCompat")
	jo.RunMethod("setBackgroundTintList", Array(View, CSL))
End Sub

' Evento que recibe el token
'Sub GoogleAuth_TokenAvailable(Success As Boolean, Token As String)
'	Log("=== Token Response ===")
'	Log("Success: " & Success)
'	If Success Then
'		Log("✅ Token: " & Token.SubString2(0, Min(50, Token.Length)))
'	Else
'		Log("❌ Error: " & Token)
'	End If
'	Log("====================")
'End Sub
'Sub Send(msg As MailCreator)
'	Log("=== Iniciando envío de correo ===")
'	
'	' Intentar autorización automática primero
'	Wait For (GoogleAuth.AuthorizeMaybeAutomatic(False)) Complete (Success As Boolean)
'	
'	Dim Token As String = ""
'	
'	If Success Then
'		' Si tiene éxito, obtener el token
'		Log("✅ Autorización automática exitosa")
'		Token = GoogleAuth.GetBA.SubExists("GetCachedToken") ' Intenta obtener token
'	Else
'		' Si falla, solicitar autorización manual
'		Log("⏳ No hay token, solicitando autorización manual...")
'		Wait For (GoogleAuth.AuthorizeRequestAccess(True)) Complete (Success2 As Boolean)
'		
'		If Not(Success2) Then
'			Log("❌ Error: Autorización cancelada o fallida")
'			ToastMessageShow("Autorización cancelada", True)
'			Return
'		End If
'		
'		Log("✅ Autorización manual exitosa")
'	End If
'	
'	' En este punto, GoogleAuth ya tiene el token internamente
'	' Necesitamos hacer una petición de prueba o usar directamente el envío
'	
'	' Enviar el correo (GoogleAuth maneja el token internamente)
'	Log("📧 Enviando correo a Gmail API...")
'	
'	' Crear la petición HTTP manualmente con el token que GoogleAuth tiene
'	Dim j As HttpJob
'	j.Initialize("", Me)
'	
'	' Obtener el token del objeto BA interno
'	Dim Token As String = GetTokenFromGoogleAuth
'	
'	If Token = "" Then
'		Log("❌ Error: No se pudo obtener el token")
'		ToastMessageShow("Error de autenticación", True)
'		Return
'	End If
'	
'	j.PostString("https://www.googleapis.com/upload/gmail/v1/users/me/messages/send?uploadType=multipart", msg.ToString)
'	j.GetRequest.SetHeader("Authorization", "Bearer " & Token)
'	j.GetRequest.SetContentType("message/rfc822")
'	
'	Wait For (j) JobDone(j As HttpJob)
'	
'	If j.Success Then
'		Log("✅ Email enviado correctamente")
'		Log("Response: " & j.GetString)
'		ToastMessageShow("Mensaje enviado", True)
'	Else
'		Log("❌ Error enviando email")
'		Log("Error: " & j.ErrorMessage)
'		Log("Response: " & j.GetString)
'		
'		' Si el token es inválido, solicitar nueva autorización
'		If j.GetString.Contains("invalid_token") Or j.GetString.Contains("401") Or j.GetString.Contains("Invalid Credentials") Then
'			Log("🔄 Token inválido, solicitando nueva autorización...")
'			
'			Wait For (GoogleAuth.AuthorizeRequestAccess(True)) Complete (Success3 As Boolean)
'			
'			If Success3 Then
'				Log("🔄 Reintentando envío...")
'				CallSubDelayed2(Me, "Send", msg)
'				j.Release
'				Return
'			End If
'		End If
'		
'		ToastMessageShow("Error al enviar: " & j.ErrorMessage, True)
'	End If
'	
'	j.Release
'	Log("=== Fin envío de correo ===")
'End Sub
'
'' Función auxiliar para obtener el token desde GoogleAuth
'Private Sub GetTokenFromGoogleAuth As String
'	Try
'		' El token se almacena internamente en GoogleAuth
'		' Necesitamos acceder a él mediante reflexión o métodos disponibles
'		Dim r As Reflector
'		r.Target = GoogleAuth
'		
'		' Intentar obtener el campo "mToken" o similar
'		Dim token As String = r.GetField("mToken")
'		
'		If token <> "" Then
'			Log("Token obtenido: " & token.SubString2(0, Min(50, token.Length)))
'			Return token
'		End If
'	Catch
'		Log("Error obteniendo token: " & LastException.Message)
'	End Try
'	
'	Return ""
'End Sub
Sub Send (msg As MailCreator)
	oauth2.GetAccessToken
	Wait For OAuth2_AccessTokenAvailable (Success As Boolean, Token As String)
	If Success = False Then
		Log("Error accessing account.")
		Return
	Else
		Log("Token success true")
	End If
	Dim j As HttpJob
	j.Initialize("", Me)
	j.PostString("https://www.googleapis.com/upload/gmail/v1/users/me/messages/send?uploadType=multipart", msg.ToString)
	j.GetRequest.SetHeader("Authorization", "Bearer " & Token)
	j.GetRequest.SetContentType("message/rfc822")
	'Log(Token)
	Wait For (j) JobDone(j As HttpJob)
	If j.Success Then
		Log("Mail sent successfully")
		Log(j.GetString)
		ToastMessageShow("Mensaje enviado", True)
		'Mensaje.Text=""
	Else
		Log("Failed to send mail.")
		ToastMessageShow("Algo ha fallado. No ha sido enviado el mensaje", True)
	End If
	j.Release
	Log("Done!!!")
End Sub
