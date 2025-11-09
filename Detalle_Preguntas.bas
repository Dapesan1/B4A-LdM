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
	'Camera intent
	Private ion As Object
	Private const tempImageFile As String = "tempimage.jpg"
	Private lastPicture As Bitmap
	Private Provider As FileProvider
	
	Dim Camara_Abierta As Boolean=False	'Para que cuando hay el evento Appear no cargue la pregunta si estaba sacando una foto
	Private Detalle_Adjuntar_Foto As B4XView
	Dim Detalle_Anterior As B4XView
	'Private Detalle_Id As B4XView
	'Private Detalle_Id_Max As B4XView
	'Private Detalle_Id_Min As B4XView
	
	
	Private Detalle_Orden As B4XView
	Dim Lista_Preg_Actual As Int=0
	Private Detalle_Sacar_Foto As B4XView
	Dim Detalle_Siguiente As B4XView
	Private LPR_Detalle_Descripcion As B4XView
	Private LPR_Detalle_Descripcion2 As B4XView
	Private LPR_Detalle_Subconjunto As B4XView

	Private LPR_Detalles_TipoResp As Spinner
	Private LPR_Detalle_Resp_Correcta As B4XView
	Private LPR_Detalle_Tolerancia As B4XView
	
	Private Detalle_Sacar_Foto As B4XView
	Private Detalle_Adjuntar_Foto As B4XView
	Private Borr_I1 As B4XView
	Private Borr_I2 As B4XView
	Private ImageView1 As ImageView
	Private ImageView2 As ImageView
	Private ImageView1_Zoom As B4XView
	Private ImageView2_Zoom As B4XView
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.Loadlayout("LPR_Panel_Detalles")
	B4XPages.SetTitle(Me,"Detalles de la pregunta")
	LPR_Detalles_TipoResp.AddAll(Array As String("Numero","OK-NOK"))
	Provider.Initialize
	LPR_Detalle_Descripcion.Color=xui.Color_Transparent
	LPR_Detalle_Descripcion2.Color=xui.Color_Transparent
	LPR_Detalle_Subconjunto.Color=xui.Color_Transparent
	LPR_Detalle_Resp_Correcta.Color=xui.Color_Transparent
	LPR_Detalle_Tolerancia.Color=xui.Color_Transparent
	Filtrar_Linea
End Sub
Private Sub B4XPage_Appear
	'Limpia_Detalles
	'Detalle_Id_Min.Text=1
	'Detalle_Id_Max.Text=Ppal.Lista_Preg.Size
	If Camara_Abierta=False Then
		Filtrar_Linea
	Else
		Camara_Abierta=False
	End If
End Sub
Private Sub B4XPage_Disappear
	Guardar
End Sub

Private Sub B4XPage_CloseRequest As ResumableSub
	Guardar
	Return True	'Return True to close, False to cancel
End Sub
Private Sub Filtrar_Linea
	Dim Consulta As String="Select * FROM " & Starter.BD_Check_Preguntas
	Consulta=Consulta & " WHERE Id=" & Ppal.Id_Selec
	Log(Consulta)
	'EjecutarConsulta(Consulta, Filtrar_Id)
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString("https://dapesan.tk/Almacen.php", Consulta)
		
	Wait for (job) JobDone (job As HttpJob)
	If job.Success Then
		Dim jp As JSONParser
		jp.Initialize(job.GetString)
		Dim Lista As List = jp.NextArray
		Log("Response from server: " & job.GetString)
		ProgressDialogShow("Descargando datos")
		Dim m As Map = Lista.Get(0)
		'Detalle_Id.Text= m.Get("Id")
		Dim x As String=Ppal.Id_Selec
		Lista_Preg_Actual=Ppal.Lista_Preg.IndexOf(x)+1
		Detalle_Orden.Text= Lista_Preg_Actual & "/" & Ppal.Lista_Preg.Size
		
		Log("Num:" & Lista_Preg_Actual)
		LPR_Detalle_Subconjunto.Text= m.Get("Subconjunto")
		LPR_Detalle_Descripcion.Text= m.Get("Descripcion")
		If m.Get("Descripcion2")<>Null Then	LPR_Detalle_Descripcion2.Text= m.Get("Descripcion2")
		LPR_Detalles_TipoResp.SelectedIndex=LPR_Detalles_TipoResp.IndexOf(m.Get("Tipo_Resp"))
		If m.Get("Resp_Correcta")<>Null Then LPR_Detalle_Resp_Correcta.text=m.Get("Resp_Correcta")
		If m.Get("Tolerancia")<>Null Then LPR_Detalle_Tolerancia=m.Get("Tolerancia")
		
		ftp.Initialize("FTP", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
		ftp.PassiveMode=True
		If m.Get("Imagen1Preg")=Null Or m.Get("Imagen1Preg")="" Then
			ImageView1.Bitmap=Null
			Borr_I1.Visible=False
			ImageView1.Tag=""
		Else
			ProgressDialogShow("Descargando imagen 1")
			ftp.DownloadFile(Starter.ftp_Ruta_Preguntas & m.Get("Imagen1Preg"), False, Provider.Initialize, m.Get("Imagen1Preg"))
			Wait for FTP_DownloadCompleted(ServerPath As String, Success As Boolean)
			If Success=True Then
				ImageView1.Bitmap=LoadBitmapResize(Provider.Initialize, m.Get("Imagen1Preg"), 100%x,100%y,True)
				ImageView1.Tag=m.Get("Imagen1Preg")
				Borr_I1.Visible=True
			Else
				ToastMessageShow("La imagen 1 no la encuentro en el servidor" & Starter.ftp_Ruta_Preguntas & m.Get("Imagen1Preg"),False)
				Log("La imagen 1 no la encuentro en el servidor" & Starter.ftp_Ruta_Preguntas & m.Get("Imagen1Preg"))
			End If
		End If
		If m.Get("Imagen2Preg")=Null Or m.Get("Imagen2Preg")="" Then
			ImageView2.Bitmap=Null
			Borr_I2.Visible=False
			ImageView2.Tag=""
		Else
			ProgressDialogShow("Descargando imagen 2")
			ftp.DownloadFile(Starter.ftp_Ruta_Preguntas & m.Get("Imagen2Preg"), False, Provider.Initialize, m.Get("Imagen2Preg"))
			Wait for FTP_DownloadCompleted(ServerPath As String, Success As Boolean)
			If Success=True Then
				ImageView2.Bitmap=LoadBitmapResize(Provider.Initialize, m.Get("Imagen2Preg"), 100%x,100%y,True)
				ImageView2.Tag=m.Get("Imagen2Preg")
				Borr_I2.Visible=True
			Else
				ToastMessageShow("La imagen 2 no la encuentro en el servidor",False)
			End If
		End If
		ProgressDialogHide
	End If
	job.release
End Sub
Private Sub Guardar
	ProgressDialogShow("Guardando datos")
	Dim Consulta As String
	Consulta="UPDATE " & Starter.BD_Check_Preguntas & " SET Descripcion='" & LPR_Detalle_Descripcion.Text
	Log(Consulta)
	Consulta=Consulta & "',Descripcion2='" & LPR_Detalle_Descripcion2.Text & "',Subconjunto='" & LPR_Detalle_Subconjunto.Text
	Log(Consulta)
	Consulta=Consulta & "',Tipo_Resp='" & LPR_Detalles_TipoResp.SelectedItem & "',Resp_Correcta='" & LPR_Detalle_Resp_Correcta.text
	Log(Consulta)
	Consulta=Consulta &  "' WHERE Id=" & Ppal.Id_Selec	'"',Tolerancia='" & LPR_Detalle_Tolerancia.Text &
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
End Sub
'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.
Private Sub Guardar_Imagen(Num_Imagen As Int)
	ProgressDialogShow("Guardando datos")
	Dim Consulta As String
	If Num_Imagen=1 Then Consulta="UPDATE " & Starter.BD_Check_Preguntas & " SET Imagen1Preg='" & ImageView1.Tag
	If Num_Imagen=2 Then Consulta="UPDATE " & Starter.BD_Check_Preguntas & " SET Imagen2Preg='" & ImageView2.Tag
	Consulta=Consulta & "' WHERE Id=" & Ppal.Id_Selec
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

Private Sub Detalle_Siguiente_Click
	If Lista_Preg_Actual<Ppal.Lista_Preg.Size Then
		Guardar
		Lista_Preg_Actual=Lista_Preg_Actual+1
		Ppal.Id_Selec=Ppal.Lista_Preg.Get(Lista_Preg_Actual-1)
		Log("Id. pregunta:" & Ppal.Id_Selec & "-Num:" & Lista_Preg_Actual)
		
		Filtrar_Linea
	Else
		ToastMessageShow("Ya estás en la última pregunta",False)
	End If
	
End Sub
Private Sub Detalle_Anterior_Click
	If Lista_Preg_Actual>1 Then
		Guardar
		Lista_Preg_Actual=Lista_Preg_Actual-1
		Ppal.Id_Selec=Ppal.Lista_Preg.Get(Lista_Preg_Actual-1)
		Log("Id. pregunta:" & Ppal.Id_Selec & "-Num:" & Lista_Preg_Actual)
		
		Filtrar_Linea
	Else
		ToastMessageShow("Ya estás en la primera pregunta",False)
	End If
End Sub

Private Sub Detalle_Sacar_Foto_Click
	Camara_Abierta=True
	TakePicture (1280, 1024)
	Wait For Image_Available(Success As Boolean, bmp As B4XBitmap)
	If Success Then

	End If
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
Sub FTP_DownloadProgress (ServerPath As String, TotalDownloaded As Long, Total As Long)
	Dim s As String
	s = "Downloaded " & Round(TotalDownloaded / 1000) & "KB"
	If Total > 0 Then s = s & " out of " & Round(Total / 1000) & "KB"
	Log(s)
End Sub
Sub FTP_DownloadCompleted (ServerPath As String, Success As Boolean) 'As Boolean
	Log(ServerPath & ", Success=" & Success)
	If Success = False Then Log(LastException.Message)
	'Return True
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
					'ToastMessageShow(Provider.SharedFolder & "/" &  filename,True)
					Dim out As OutputStream = File.OpenOutput(Provider.SharedFolder, filename, False)
					bmp.WriteToStream(out, 90, "JPEG")
					out.Close
'					

					If ImageView1.Tag="" Then
						ImageView1.Tag=filename
						Borr_I1.Visible=True
						AddBitmapToGallery(File.OpenInput(Provider.SharedFolder, filename), filename, "image/jpg")
						ImageView1.Bitmap=LoadBitmap(File.DirRootExternal & "/Pictures", ImageView1.Tag)
						ToastMessageShow("Foto guardada." & CRLF  & "File size: " & File.Size(Provider.SharedFolder, filename), True)
						Enviar_Imagen(ImageView1.Tag,1)
						'Guardar_Imagen(1)
					else if ImageView2.Tag="" Then
						ImageView2.Tag=filename
						Borr_I2.Visible=True
						AddBitmapToGallery(File.OpenInput(Provider.SharedFolder, filename), filename, "image/jpg")
						ImageView2.Bitmap=LoadBitmap(Provider.SharedFolder, ImageView2.Tag)
						ToastMessageShow("Foto guardada." & CRLF  & "File size: " & File.Size(Provider.SharedFolder, filename), True)
						Enviar_Imagen(ImageView2.Tag,2)
						'Guardar_Imagen(2)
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
			File.Copy2(In, out)
			out.Close
			Dim FilePath As String = File.Combine(File.DirRootExternal, "Pictures/" & TargetName)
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
Private Sub Enviar_Imagen (filename As String,Num_Foto As Int)
	ftp.Initialize("FTP", Starter.ftp_Host, 21, Starter.ftp_Usuario, Starter.ftp_Clave)
	ftp.PassiveMode=True
	ProgressDialogShow("Enviando la foto " & filename & " al servidor")
	Dim filenameftp As String= Starter.ftp_Ruta_Preguntas & filename
	ftp.UploadFile(Provider.SharedFolder, filename, False,  filenameftp)
	Wait for FTP_UploadCompleted(ServerPath As String, Success As Boolean)
	
	If Success=False Then
		For i=1 To 3
			If Success=False Then
				ftp.UploadFile(Provider.SharedFolder, filename, False,  filenameftp)
				Wait for FTP_UploadCompleted(ServerPath As String, Success As Boolean)
			End If
		Next
		If Success=False Then 
			ToastMessageShow("NO SE HA GRABADO LA FOTO EN EL SERVIDOR. APAGA y ENCIENDE LOS DATOS MOVILES Y VUELVE A DARLE AL BOTON DE GUARDAR",True)
		Else
			Guardar_Imagen(Num_Foto)
		End If
	Else
		'Si ha conseguido enviar la foto entonces graba el nombre en la base de datos
		Guardar_Imagen(Num_Foto)
	End If
	ProgressDialogHide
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
		Dim Dir As String = Provider.SharedFolder

		'Next
		'If Encontrado=False Then ToastMessageShow("Ya no puedes guardar más imágenes",False)
		Dim out As OutputStream
		out = File.OpenOutput(Dir, FileName, False)
		lastPicture.WriteToStream(out, 80, "JPEG")
		out.Close
		If ImageView1.Tag="" Then
			ImageView1.Bitmap = lastPicture
			ImageView1.Tag=FileName
			Enviar_Imagen(ImageView1.Tag,1)
			'Guardar_Imagen(1)
			Borr_I1.Visible=True
		else if ImageView2.Tag="" Then
			ImageView2.Bitmap = lastPicture
			ImageView2.Tag=FileName
			Enviar_Imagen(ImageView2.Tag,2)
			'Guardar_Imagen(2)
			Borr_I2.Visible=True
		Else
			ToastMessageShow("No queda ninguna imagen libre.Borra una antes de seguir",False)
		End If
		ToastMessageShow("Imagen adjuntada." & CRLF  & "Tamaño del fichero: " & File.Size(Dir, FileName), True)
	Else
		ToastMessageShow("Ninguna imagen seleccionada", True)
	End If
End Sub
Private Sub Borr_I1_Click
	ImageView1.Bitmap=Null
	ImageView1.Tag=""
	Borr_I1.Visible=False
	Guardar_Imagen(1)
End Sub
Private Sub Borr_I2_Click
	ImageView2.Bitmap=Null
	ImageView2.Tag=""
	Borr_I2.Visible=False
	Guardar_Imagen(2)
End Sub

Private Sub ImageView1_Zoom_Click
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
Private Sub ImageView2_Zoom_Click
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