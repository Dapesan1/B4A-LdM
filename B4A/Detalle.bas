B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=10.7
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Dim ftp As FTP
	Dim Chooser As ContentChooser
	Dim Lista As List
	Dim m As Map
	'Private ScrollView1 As ScrollView
	'Dim Orden_Lista As Int=0
	'Dim Filtrar_Id As Int=1
	'Dim Actualizar_Resp As Int=2
	Private Detalle_Subconjunto As B4XView
	Private Detalle_Descripcion As B4XView	
	Private Detalle_Respuesta_Numero As B4XView
	Private Detalle_Respuesta_OK_NOK As Spinner
	Private Detalle_Anterior As B4XView
	Private Detalle_Siguiente As B4XView
	Private Detalle_Id As B4XView
	Private Detalle_Orden As B4XView
	Private Detalle_Tipo_Resp As B4XView
	Private Detalle_Id_Min As B4XView
	Private Detalle_Id_Max As B4XView
	Private Detalle_Sacar_Foto As B4XView
	Private Detalle_Adjuntar_Foto As B4XView
	Private Detalles_Notas As B4XView
	
	Dim Seccion As String=""
	Dim Obra As String=""
	'Private Detalle_Foto1 As B4XView
	'Private Detalle_Foto2 As B4XView
	
	'Private imageFolder As String
	'Camera intent
	Private ion As Object
	Private const tempImageFile As String = "tempimage.jpg"
	Private lastPicture As Bitmap
	Private Provider As FileProvider

	Dim Camara_Abierta As Boolean=False	'Para que cuando hay el evento Appear no cargue la pregunta si estaba sacando una foto
	Private Borr_I1 As B4XView
	Private Borr_I2 As B4XView

	Private Panel_Ppal As B4XView

	Private ImageView2 As ImageView
	Private ImageView1 As ImageView
	'Dim Carpeta_Galeria As String
	Private LC_Hay_Foto As B4XView
	Private Detalle_Editar_Pregunta As B4XView

	Private ImageView3 As ImageView
	Private ImageView4 As ImageView

	
	Dim Ancho_Descripcion As Int
	Private Ver_Instruccion As B4XView
	
	Dim Resp_Original As String=""
	Dim Notas_Original As String=""
	Dim Imagen1_Original As String=""
	Dim Imagen2_Original As String=""
	
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.Loadlayout("Detalle")
	Ancho_Descripcion =Detalle_Descripcion.Width
	Detalle_Respuesta_OK_NOK.AddAll(Array As String("Sin inspeccionar","OK","NOK","Reparado","No lo puedo inspeccionar","No aplica"))
	Provider.Initialize

End Sub

Private Sub B4XPage_Appear 
	If Camara_Abierta=False Then		'Uso camara abierta para que cuando vuelva de la camara o de adjuntar una foto no se active el B4XPage_Appear
		Limpia_Detalles
		Detalle_Id_Min.Text=Ppal.Id_Resp_Min
		Detalle_Id_Max.Text=Ppal.Id_Resp_Max	
		Filtrar_Linea
	Else
		Camara_Abierta=False
	End If

End Sub

Private Sub B4XPage_CloseRequest As ResumableSub
	Guardar
	Return True	'Return True to close, False to cancel
End Sub
Private Sub B4XPage_Disappear
	Guardar
End Sub


'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.
Private Sub Filtrar_Linea
	Dim Consulta As String="Select * FROM " & Starter.BD_Check_Respuestas
	Consulta=Consulta & " WHERE Id=" & Ppal.Id_Resp_Selec
	Log(Consulta)
	'EjecutarConsulta(Consulta, Filtrar_Id)
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
		
	Wait for (job) JobDone (job As HttpJob)
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Lista= jp.NextArray
		Log("Response from server: " & job.GetString)
		ProgressDialogShow("Descargando datos")
		m = Lista.Get(0)
		Seccion=m.Get("Seccion")
		Obra=m.Get("Obra")
		Detalle_Id.Text= m.Get("Id")
		Detalle_Orden.Text= m.Get("Orden")
		Detalle_Subconjunto.Text= m.Get("Subconjunto")
		Detalle_Descripcion.Text= m.Get("Descripcion") & CRLF & m.Get("Descripcion2")
		Detalle_Tipo_Resp.Text=m.Get("Tipo_Resp")
		If m.Get("Notas")<>Null Then
			If m.Get("Notas")<>"Null" Then Detalles_Notas.Text=m.Get("Notas")
		End If
		
		If m.Get("Tipo_Resp")="Numero" Then
			Detalle_Respuesta_Numero.Visible=True
			If m.Get("Respuesta")<>Null Then 
				Detalle_Respuesta_Numero.Text=m.Get("Respuesta")
			Else
				Detalle_Respuesta_Numero.Text=""
			End If
		End If
		If m.Get("Tipo_Resp")="OK-NOK" Then
			Detalle_Respuesta_OK_NOK.Visible=True
			If m.Get("Respuesta")<>"" Then 
				Detalle_Respuesta_OK_NOK.SelectedIndex=Detalle_Respuesta_OK_NOK.IndexOf(m.Get("Respuesta"))
			Else
				Detalle_Respuesta_OK_NOK.SelectedIndex=0
			End If
		End If
		 'Guardo el estado de las respuestas inicial para detectar si hay modificaciones
		If m.Get("Respuesta")<>Null Then
			Resp_Original=m.Get("Respuesta")
		Else
			Resp_Original=""
		End If
		Notas_Original =Detalles_Notas.Text
		If m.Get("Imagen1Resp")<>Null Then
			Imagen1_Original =m.Get("Imagen1Resp")
		Else
			Imagen1_Original =""
		End If
		If m.Get("Imagen2Resp")<>Null Then 
			Imagen2_Original =m.Get("Imagen2Resp")
		Else
			Imagen2_Original =""
		End If
		
		ftp.Initialize("ftp", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
		ftp.PassiveMode=True
		'CARGA IMAGEN 1
		If m.Get("Imagen1Resp")=Null Or m.Get("Imagen1Resp")="" Then
			ImageView1.Bitmap=Null
		Else
			If Ppal.Precarga_Imagenes=True Then
				If File.Exists(Provider.SharedFolder, m.Get("Imagen1Resp")) Then	'Si ya se ha descargado el fichero no se vuelve a descargar
					ImageView1.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen1Resp"), 100%x,100%y,True)
					ImageView1.Tag=m.Get("Imagen1Resp")
					Borr_I1.Visible=True
				Else
					ProgressDialogShow("Descargando imagen 1")
					'ftp.DownloadFile(Starter.ftp_Ruta_Respuestas & m.Get("Imagen1Resp"), False, File.DirDefaultExternal, m.Get("Imagen1Resp"))
					ftp.DownloadFile(Starter.ftp_Ruta_Respuestas & m.Get("Imagen1Resp"), False, Provider.SharedFolder, m.Get("Imagen1Resp"))
					Wait for ftp_DownloadCompleted(ServerPath As String, Success As Boolean)
					If Success=True Then
						ImageView1.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen1Resp"), 100%x,100%y,True)
						ImageView1.Tag=m.Get("Imagen1Resp")
						Borr_I1.Visible=True
					Else
						ToastMessageShow("La imagen 1 no la encuentro en el servidor " & Starter.ftp_Ruta_Respuestas & m.Get("Imagen1Resp"),False)
						Log("La imagen 1 no la encuentro en el servidor " & Starter.ftp_Ruta_Respuestas & m.Get("Imagen1Resp"))
					End If					
				End If
			Else
				ImageView1.Tag=m.Get("Imagen1Resp")
				ImageView1.Bitmap=LoadBitmap(File.DirAssets, "camara azul.png")
			End If

		End If
		'CARGA IMAGEN 2
		If m.Get("Imagen2Resp")=Null Or m.Get("Imagen2Resp")="" Then
			ImageView2.Bitmap=Null
		Else
			If Ppal.Precarga_Imagenes=True Then
				If File.Exists(Provider.SharedFolder, m.Get("Imagen2Resp")) Then	'Si ya se ha descargado el fichero no se vuelve a descargar
					ImageView2.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen2Resp"), 100%x,100%y,True)
					ImageView2.Tag=m.Get("Imagen2Resp")
					Borr_I2.Visible=True
				Else
					ProgressDialogShow("Descargando imagen 2")
					ftp.DownloadFile(Starter.ftp_Ruta_Respuestas & m.Get("Imagen2Resp"), False, Provider.SharedFolder, m.Get("Imagen2Resp"))
					Wait for ftp_DownloadCompleted(ServerPath As String, Success As Boolean)
					If Success=True Then
						ImageView2.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen2Resp"), 100%x,100%y,True)
						ImageView2.Tag=m.Get("Imagen2Resp")
						Borr_I2.Visible=True
					Else
						ToastMessageShow("La imagen 2 no la encuentro en el servidor",False)
					End If
				End If
			Else
				ImageView2.Tag=m.Get("Imagen2Resp")
				ImageView2.Bitmap=LoadBitmap(File.DirAssets, "camara azul.png")
			End If
		End If
		'Fotos de las preguntas
		'CARGA IMAGEN 3
		If m.Get("Imagen1Preg")=Null Or m.Get("Imagen1Preg")="" Then
			ImageView3.Bitmap=Null
			Detalle_Descripcion.Width=Ancho_Descripcion+60dip
		Else
			If Ppal.Precarga_Imagenes=True Then
				Detalle_Descripcion.Width=Ancho_Descripcion
				If File.Exists(Provider.SharedFolder, m.Get("Imagen1Preg")) Then	'Si ya se ha descargado el fichero no se vuelve a descargar
					ImageView3.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen1Preg"), 100%x,100%y,True)
					ImageView3.Tag=m.Get("Imagen1Preg")
				Else				
					ProgressDialogShow("Descargando imagen 3")
					ftp.DownloadFile(Starter.ftp_Ruta_Preguntas & m.Get("Imagen1Preg"), False, Provider.SharedFolder, m.Get("Imagen1Preg"))
					Wait for ftp_DownloadCompleted(ServerPath As String, Success As Boolean)
					If Success=True Then
						ImageView3.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen1Preg"), 100%x,100%y,True)
						ImageView3.Tag=m.Get("Imagen1Preg")
					Else
						ToastMessageShow("La imagen 3 no la encuentro en el servidor",False)
					End If
				End If
			Else
				ImageView3.Tag=m.Get("Imagen1Preg")
				ImageView3.Bitmap=LoadBitmap(File.DirAssets, "camara azul.png")
			End If
		End If
		'CARGA IMAGEN 4
		
		If m.Get("Imagen2Preg")=Null Or m.Get("Imagen2Preg")="" Then
			ImageView4.Bitmap=Null
		Else
			If Ppal.Precarga_Imagenes=True Then
				If File.Exists(Provider.SharedFolder, m.Get("Imagen2Preg")) Then	'Si ya se ha descargado el fichero no se vuelve a descargar
					ImageView4.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen2Preg"), 100%x,100%y,True)
					ImageView4.Tag=m.Get("Imagen2Preg")
				Else
					ProgressDialogShow("Descargando imagen 4")
					ftp.DownloadFile(Starter.ftp_Ruta_Preguntas & m.Get("Imagen2Preg"), False, Provider.SharedFolder, m.Get("Imagen2Preg"))
					Wait for ftp_DownloadCompleted(ServerPath As String, Success As Boolean)
					If Success=True Then
						ImageView4.Bitmap=LoadBitmapResize(Provider.SharedFolder, m.Get("Imagen2Preg"), 100%x,100%y,True)
						ImageView4.Tag=m.Get("Imagen2Preg")
					Else
						ToastMessageShow("La imagen 4 no la encuentro en el servidor",False)
					End If
				End If
			Else
				ImageView4.Tag=m.Get("Imagen2Preg")
				ImageView4.Bitmap=LoadBitmap(File.DirAssets, "camara azul.png")
			End If
		End If
		
		ProgressDialogHide
	End If
	job.release
End Sub
Private Sub Guardar
	Dim Resp As String=""
	If Detalle_Tipo_Resp.Text="Numero" Then Resp=Detalle_Respuesta_Numero.Text
	If Detalle_Tipo_Resp.Text="OK-NOK" Then Resp=Detalle_Respuesta_OK_NOK.SelectedItem
	Log(Resp_Original & "-" & Resp)
	Log(Notas_Original & "-" & Detalles_Notas.Text)
	Log(Imagen1_Original & "-" & ImageView1.Tag)
	'Comprueba si ha habido algún cambio antes de guardar
	If Resp_Original<>Resp Or Notas_Original<>Detalles_Notas.Text Or Imagen1_Original<>ImageView1.Tag Or Imagen2_Original<>ImageView2.Tag Then
	
		'ProgressDialogShow("Guardando datos")
		DateTime.DateFormat="yyyy-MM-dd HH:mm:ss"
		Dim Ahora As String =DateTime.Date(DateTime.Now)
		Dim Consulta As String

		Consulta="UPDATE " & Starter.BD_Check_Respuestas & " SET Respuesta='" & Resp & "'"
		Consulta=Consulta & ",Realizado_por='" & Ppal.Num_Usuario & "'" 
		Consulta=Consulta & ",Fecha='" & Ahora & "'"
		If ImageView1.Tag<>"" Then Consulta=Consulta & ",Imagen1Resp='" & ImageView1.Tag & "',Imagen2Resp='" & ImageView2.Tag & "'"
		Consulta=Consulta & ",Notas='" & Detalles_Notas.Text & "' WHERE Id=" & Detalle_Id.Text
		Log(Consulta)
		'EjecutarConsulta(Consulta, Actualizar_Resp)
		Dim job As HttpJob
		job.Initialize("", Me)
		job.PostString("https://dapesan.tk/Almacen.php", Consulta)	
		Wait for (job) JobDone (job As HttpJob)
		If job.Success Then
			Log("Respuesta actualizada")
		End If
		ProgressDialogHide
		job.Release
	End If
End Sub
Private Sub Guardar_Imagen(Num_Imagen As Int)
	ProgressDialogShow("Guardando datos")
	Dim Consulta As String
	If Num_Imagen=1 Then Consulta="UPDATE " & Starter.BD_Check_Respuestas_Tabla & " SET Imagen1Resp='" & ImageView1.Tag
	If Num_Imagen=2 Then Consulta="UPDATE " & Starter.BD_Check_Respuestas_Tabla & " SET Imagen2Resp='" & ImageView2.Tag
	Consulta=Consulta & "' WHERE Id=" & Detalle_Id.Text
	Log(Consulta)
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
	Wait for (job) JobDone (job As HttpJob)
	If job.Success Then
		Log("Imagen actualizada")
	End If
	ProgressDialogHide
	job.Release
End Sub
Private Sub Limpia_Detalles
	Detalle_Respuesta_Numero.Visible=False
	Detalle_Respuesta_OK_NOK.Visible=False
	Detalle_Respuesta_Numero.Color=xui.Color_Transparent
	Detalles_Notas.Color=xui.Color_Transparent
	ImageView1.Tag=""
	Borr_I1.Visible=False
	ImageView2.Tag=""
	Borr_I2.Visible=False
	ImageView1.Gravity=Gravity.FILL
	ImageView2.Gravity=Gravity.FILL
End Sub
Private Sub Enviar_Imagen (filename As String)
	ftp.Initialize("FTP", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
	ftp.PassiveMode=True
	ProgressDialogShow("Enviando la foto " & filename & " al servidor")
	Dim filenameftp As String= Starter.ftp_Ruta_Respuestas & filename
	ftp.UploadFile(Provider.SharedFolder, filename, False,  filenameftp)
	Wait for FTP_UploadCompleted(ServerPath As String, Success As Boolean)
	
	If Success=False Then
		'Dim Fallo As Boolean=False
		For i=1 To 5
			If Success=False Then
				ftp.UploadFile(Provider.SharedFolder, filename, False,  filenameftp)
				Wait for FTP_UploadCompleted(ServerPath As String, Success As Boolean)
			End If
		Next
		If Success=False Then ToastMessageShow("NO SE HA GRABADO LA FOTO EN EL SERVIDOR. APAGA y ENCIENDE LOS DATOS MOVILES Y VUELVE A DARLE AL BOTON DE GUARDAR",True)
		'Fallo=True
	End If
	ProgressDialogHide
End Sub
Sub FTP_UploadCompleted (ServerPath As String, Success As Boolean)
	Log(ServerPath & ", Success=" & Success)
	If Success = False Then
		ToastMessageShow("No se ha transferido la imagen. Ha habido un problema:" & LastException.Message,True)
	Else
		ToastMessageShow("Fichero transferido con éxito:" & ServerPath,True)
	End If
	ProgressDialogHide
End Sub
Sub ftp_DownloadProgress (ServerPath As String, TotalDownloaded As Long, Total As Long)
	Dim s As String
	s = "Downloaded " & Round(TotalDownloaded / 1000) & "KB"
	If Total > 0 Then s = s & " out of " & Round(Total / 1000) & "KB"
	Log(s)
End Sub
Sub ftp_DownloadCompleted (ServerPath As String, Success As Boolean) 'As Boolean
	Log(ServerPath & ", Success=" & Success)
	If Success = False Then Log(LastException.Message)
	'Return True
End Sub
Sub FTP_DeleteCompleted (ServerPath As String, Success As Boolean)
	Log("Borrado terminado")
End Sub

Private Sub Detalle_Anterior_Click
	Guardar
	Limpia_Detalles
	Dim x As String=Ppal.Id_Resp_Selec
	Dim i As Int=Ppal.Lista_Resp.IndexOf(x)
	Log(i)
	If i>0 Then		'Si no estamos en la primera respuesta
		i=i-1
		Ppal.Id_Resp_Selec=Ppal.Lista_Resp.Get(i)
		Log(Ppal.Lista_Resp.Get(i) & "-" & i)
	Else
		ToastMessageShow("Estas en la primera pregunta",False)
	End If
	Filtrar_Linea
End Sub
Private Sub Detalle_Siguiente_Click
	Guardar
	Limpia_Detalles

	Dim x As String=Ppal.Id_Resp_Selec
	Dim i As Int=Ppal.Lista_Resp.IndexOf(x)
	Log(i)
	If i<Ppal.Lista_Resp.Size-1 Then		'Si no estamos en la primera respuesta
		i=i+1
		Ppal.Id_Resp_Selec=Ppal.Lista_Resp.Get(i)
		Log(Ppal.Lista_Resp.Get(i) & "-" & i)
	Else
		ToastMessageShow("Estas en la última pregunta",False)
	End If
	Filtrar_Linea
End Sub

Private Sub Detalle_Sacar_Foto_Click
	'TakePicture1
	'TakePicture (ImageView1.Width, ImageView1.Height)
	Camara_Abierta=True	
	TakePicture (1280, 1024)
	Wait For Image_Available(Success As Boolean, bmp As B4XBitmap)
	If Success Then

	End If
End Sub

Private Sub TakePicture (TargetWidth As Int, TargetHeight As Int)
	Dim i As Intent
	i.Initialize("android.media.action.IMAGE_CAPTURE", "")
	File.Delete(Provider.SharedFolder, tempImageFile)
	Dim u As Object = Provider.GetFileUri(tempImageFile)
	i.PutExtra("output", u) 'the image will be saved to this path
	Try
		StartActivityForResult(i)
		Wait For ion_Event (MethodName As String, Args() As Object)
		Dim bmp As B4XBitmap
		If -1 = Args(0) Then
			Try
				Dim in As Intent = Args(1)
				If File.Exists(Provider.SharedFolder, tempImageFile) Then
					Dim Exif As ExifData
					Exif.Initialize(Provider.SharedFolder, tempImageFile)
					bmp = LoadBitmapSample(Provider.SharedFolder, tempImageFile, Max(TargetWidth, TargetHeight), Max(TargetWidth, TargetHeight))
					Log("Orientation: " & Exif.getAttribute(Exif.TAG_ORIENTATION))
					Select Exif.getAttribute(Exif.TAG_ORIENTATION)
						Case Exif.ORIENTATION_ROTATE_180 '3
							bmp = bmp.Rotate(180)
						Case Exif.ORIENTATION_ROTATE_90 '6
							bmp = bmp.Rotate(90)
						Case Exif.ORIENTATION_ROTATE_270 '8
							bmp = bmp.Rotate(270)
					End Select
					bmp = bmp.Resize(TargetWidth, TargetHeight, True)
					Dim filename As String=GetFileName
					If Obra<>"" Then filename=Obra.Replace("/",".") & "-" & filename
					'ToastMessageShow(Provider.SharedFolder & "/" &  filename,True)
					Dim out As OutputStream = File.OpenOutput(Provider.SharedFolder, filename, False)
					bmp.WriteToStream(out, 90, "JPEG")
					out.Close
'					

					If ImageView1.Tag="" Then
						ImageView1.Tag=filename
						Borr_I1.Visible=True
						AddBitmapToGallery(File.OpenInput(Provider.SharedFolder, filename), filename, "image/jpg")
						ImageView1.Bitmap=LoadBitmapResize(Provider.SharedFolder, ImageView1.Tag, 30%x,30%y,True)
						ToastMessageShow("Foto guardada." & CRLF  & "File size: " & File.Size(Provider.SharedFolder, filename), True)
						Enviar_Imagen(ImageView1.Tag)
						Guardar_Imagen(1)
					else if ImageView2.Tag="" Then
						ImageView2.Tag=filename
						Borr_I2.Visible=True
						AddBitmapToGallery(File.OpenInput(Provider.SharedFolder, filename), filename, "image/jpg")
						ImageView2.Bitmap=LoadBitmapResize(Provider.SharedFolder, ImageView2.Tag, 30%x,30%y,True)
						ToastMessageShow("Foto guardada." & CRLF  & "File size: " & File.Size(Provider.SharedFolder, filename), True)
						Enviar_Imagen(ImageView2.Tag)
						Guardar_Imagen(2)
					Else
						ToastMessageShow("Elimina una de las fotos",False)
					End If				
				Else If in.HasExtra("data") Then 'try to get thumbnail instead
					Dim jo As JavaObject = in
					bmp = jo.RunMethodJO("getExtras", Null).RunMethod("get", Array("data"))
				End If
			Catch
				Log(LastException)
			End Try
		End If
		CallSubDelayed3(Me, "Image_Available", bmp.IsInitialized, bmp)
	Catch
		ToastMessageShow("Camera is not available.", True)
		Log(LastException)
		CallSubDelayed3(Me, "Image_Available", False, Null)
	End Try
End Sub
Sub StartActivityForResult(i As Intent)
	Dim jo As JavaObject = Me
	jo = jo.RunMethod("getBA", Null)
	ion = jo.CreateEvent("anywheresoftware.b4a.IOnActivityResult", "ion", Null)
	jo.RunMethod("startActivityForResult", Array(ion, i))
End Sub

Private Sub GetFileName As String
	DateTime.TimeFormat = "yyyyMMdd_HHmmss"
	Private timestamps As String = DateTime.Time(DateTime.Now)
	Private imageFileName As String = timestamps  &".jpg"
	Return imageFileName
End Sub
Sub AddBitmapToGallery (In As InputStream, TargetName As String, MimeType As String)
	Dim p As Phone
	Dim ctxt As JavaObject
	ctxt.InitializeContext
	If p.SdkVersion >= 29 Then
		Dim cr As ContentResolver
		cr.Initialize("cr")
		Dim values As ContentValues
		values.Initialize
		values.PutString("_display_name", TargetName)
		values.PutString("mime_type", MimeType)
		Dim MediaStoreImagesMedia As JavaObject
		MediaStoreImagesMedia.InitializeStatic("android.provider.MediaStore.Images$Media")
		Dim EXTERNAL_CONTENT_URI As Uri = MediaStoreImagesMedia.GetField("EXTERNAL_CONTENT_URI")
		cr.Delete(EXTERNAL_CONTENT_URI, "_display_name = ?", Array As String(TargetName))
		Dim imageuri As JavaObject = cr.Insert(EXTERNAL_CONTENT_URI, values)
		Dim out As OutputStream = ctxt.RunMethodJO("getContentResolver", Null).RunMethod("openOutputStream", Array(imageuri))
		File.Copy2(In, out)
		out.Close
	Else
		Dim rp As RuntimePermissions
		rp.CheckAndRequest(rp.PERMISSION_WRITE_EXTERNAL_STORAGE)
		Wait For B4XPage_PermissionResult (Permission As String, Result As Boolean) 'change to Activity if not using B4XPages
		If Result Then
			Dim out As OutputStream = File.OpenOutput(File.DirRootExternal, "Pictures/" & TargetName, False)
			'Dim out As OutputStream = File.OpenOutput(File.DirRootExternal, "DCIM/Camera/" & TargetName, False)
			File.Copy2(In, out)
			out.Close
			Dim FilePath As String = File.Combine(File.DirRootExternal, "Pictures/" & TargetName)
			'Dim FilePath As String = File.Combine(File.DirRootExternal, "DCIM/Camera/" & TargetName)
			Dim MediaScannerConnection As JavaObject
			MediaScannerConnection.InitializeStatic("android.media.MediaScannerConnection")
			Dim interface As Object = MediaScannerConnection.CreateEventFromUI("android.media.MediaScannerConnection.OnScanCompletedListener", "ScanCompleted", _
                   Null)
			MediaScannerConnection.RunMethod("scanFile", Array(ctxt, Array As String(FilePath), Array As String(MimeType), interface))
			Wait For ScanCompleted_Event (MethodName As String, Args() As Object)
			Log(Args(0))
			Log(Args(1))
		End If
	End If
End Sub
Public Sub Pasar_a_Galeria(dir As String,filename As String)
	'Para pasar a la galeria
	Dim Phone As Phone
	If Phone.SdkVersion <= 18 Then           ' min - 4.3.1
		Dim in As Intent
		in.Initialize("android.intent.action.MEDIA_SCANNER_SCAN_FILE", "file://" & dir & "/" & filename)
		Phone.SendBroadcastIntent(in)
	Else
		Dim ctxt As JavaObject
		ctxt.InitializeContext
		Dim MediaScannerConnection As JavaObject
		MediaScannerConnection.InitializeStatic("android.media.MediaScannerConnection")
		Dim interface As Object = MediaScannerConnection.CreateEventFromUI("android.media.MediaScannerConnection.OnScanCompletedListener", "ScanCompleted", Null)
		MediaScannerConnection.RunMethod("scanFile", Array(ctxt, Array As String(dir & "/" & filename), Array As String("image/jpeg"), interface))
	End If
End Sub







Private Sub Borr_I1_Click
	ftp.Initialize("FTP", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
	ftp.PassiveMode=True
	Dim filenameftp As String= Starter.ftp_Ruta_Respuestas & ImageView1.Tag
	ftp.DeleteFile(filenameftp)
	Wait for FTP_DeleteCompleted(ServerPath As String, Success As Boolean)
	ImageView1.Bitmap=Null
	ImageView1.Tag=""
	Borr_I1.Visible=False
	Guardar_Imagen(1)
End Sub
Private Sub Borr_I2_Click
	ftp.Initialize("FTP", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
	ftp.PassiveMode=True
	Dim filenameftp As String= Starter.ftp_Ruta_Respuestas & ImageView2.Tag
	ftp.DeleteFile(filenameftp)
	Wait for FTP_DeleteCompleted(ServerPath As String, Success As Boolean)
	ImageView2.Bitmap=Null
	ImageView2.Tag=""
	Borr_I2.Visible=False
	Guardar_Imagen(2)
End Sub

Private Sub Detalle_Adjuntar_Foto_Click
	'Basado en https://www.b4x.com/android/forum/threads/open-the-image-gallery.51086/
	Camara_Abierta=True
	Chooser.Initialize("chooser")
	Chooser.Show("*/*", "Select an image")
End Sub
Sub chooser_Result (Success As Boolean, Dir1 As String, FileName As String)
	If Success Then
		lastPicture = LoadBitmapResize(Dir1, FileName, 100%x,100%y,True)
		Dim FileName As String=GetFileName
		'Dim Dir As String = Provider.SharedFolder
		Dim out As OutputStream
		out = File.OpenOutput(Provider.SharedFolder, FileName, False)
		lastPicture.WriteToStream(out, 80, "JPEG")
		out.Close
		lastPicture = LoadBitmapResize(Provider.SharedFolder, FileName, 30%x,30%y,True)	'Muestro en pantalla la imagen con un 30% de la resolución para que no ocupe tanta memoria
		If ImageView1.Tag="" Then
			Borr_I1.Visible=True
			ImageView1.Bitmap = lastPicture
			Log(FileName)
			ImageView1.Tag=FileName
			Enviar_Imagen(ImageView1.Tag)
			Guardar_Imagen(1)		
		else if ImageView2.Tag="" Then
			Borr_I2.Visible=True
			ImageView2.Bitmap = lastPicture
			ImageView2.Tag=FileName
			Log(FileName)
			Enviar_Imagen(ImageView2.Tag)
			Guardar_Imagen(2)
			
		Else
			ToastMessageShow("No queda ninguna imagen libre.Borra una antes de seguir",False)
		End If
		ToastMessageShow("Imagen adjuntada." & CRLF  & "Tamaño del fichero: " & File.Size(Provider.SharedFolder, FileName), True)
	Else
		ToastMessageShow("Ninguna imagen seleccionada", True)
	End If
End Sub

Private Sub Detalle_Editar_Pregunta_Click
	Ppal.Id_Selec=m.Get("Id_Pregunta")

	Ppal.Lista_Preg.Initialize
	Ppal.Lista_Preg.Add(m.Get("Id_Pregunta"))


	B4XPages.ShowPage("Detalle_Preguntas")
	B4XPages.MainPage.p5.Detalle_Anterior.Visible=False
	B4XPages.MainPage.p5.Detalle_Siguiente.Visible=False

	

End Sub


Private Sub ImageView1_Click
	If ImageView1.Tag<>"" Then
		'File.Copy(File.DirDefaultExternal, ImageView1.Tag, Provider.SharedFolder, ImageView1.Tag)
		
		Dim in As Intent
		in.Initialize(in.ACTION_VIEW, "")
		Provider.SetFileUriAsIntentData(in, ImageView1.Tag)
		'Type must be set after calling SetFileUriAsIntentData
		in.SetType("image/*")
		StartActivity(in)
	End If
End Sub
Private Sub ImageView2_Click
	If ImageView2.Tag<>"" Then
		'File.Copy(File.DirDefaultExternal, ImageView2.Tag, Provider.SharedFolder, ImageView2.Tag)
		Dim in As Intent
		in.Initialize(in.ACTION_VIEW, "")
		Provider.SetFileUriAsIntentData(in, ImageView2.Tag)
		'Type must be set after calling SetFileUriAsIntentData
		in.SetType("image/*")
		StartActivity(in)
	End If
End Sub
Private Sub ImageView3_Click
	If ImageView3.Tag<>"" Then
		'File.Copy(File.DirDefaultExternal, ImageView3.Tag, Provider.SharedFolder, ImageView3.Tag)
		Dim in As Intent
		in.Initialize(in.ACTION_VIEW, "")
		Provider.SetFileUriAsIntentData(in, ImageView3.Tag)
		'Type must be set after calling SetFileUriAsIntentData
		in.SetType("image/*")
		StartActivity(in)
	End If
End Sub
Private Sub ImageView4_Click
	If ImageView4.Tag<>"" Then
		'File.Copy(File.DirDefaultExternal, ImageView4.Tag, Provider.SharedFolder, ImageView4.Tag)
		Dim in As Intent
		in.Initialize(in.ACTION_VIEW, "")
		Provider.SetFileUriAsIntentData(in, ImageView4.Tag)
		'Type must be set after calling SetFileUriAsIntentData
		in.SetType("image/*")
		StartActivity(in)
	End If
End Sub


Private Sub Ver_Instruccion_Click
	Dim FileName As String=""
	If Seccion="TERM" Then
		FileName = "Instrucciones_TERM.pdf"
	End If
	If File.Exists(File.DirAssets, FileName) Then
		Try
			File.Copy(File.DirAssets, FileName, Provider.SharedFolder, FileName)
			Dim in As Intent
			in.Initialize(in.ACTION_VIEW, "")
			Provider.SetFileUriAsIntentData(in, FileName)
			'Type must be set after calling SetFileUriAsIntentData
			'in.SetType("application/" & T & "*")
			in.SetType("application/pdf")
			StartActivity(in)
		Catch
			Log(LastException.Message)
		End Try
	Else
		ToastMessageShow("No encuentro el fichero de ayuda",False)
	End If
End Sub
