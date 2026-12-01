package com.idenfyreactnative

import com.facebook.react.bridge.*
import com.idenfy.idenfySdk.CoreSdkInitialization.IdenfyController
import com.idenfy.idenfySdk.api.initialization.IdenfySettingsV2.IdenfyBuilderV2
import com.idenfy.idenfySdk.faceauthentication.api.FaceAuthenticationInitialization
import com.idenfy.idenfySdk.api.initialization.BankCardVerificationInitialization
import com.idenfy.idenfySdk.api.ui.IdenfyBankCardVerificationUISettings
import com.idenfyreactnative.di.DIProvider
import com.idenfyreactnative.domain.IdenfyReactNativeCallbacksUseCase
import com.idenfyreactnative.domain.IdenfySdkActivityEventListener
import com.idenfyreactnative.domain.utils.GetSdkDataFromConfig

class IdenfyReactNativeModule(reactContext: ReactApplicationContext) :
  ReactContextBaseJavaModule(reactContext) {
  private val diProvider = DIProvider()
  private val idenfyReactNativeCallbacksUseCase: IdenfyReactNativeCallbacksUseCase
  private val idenfySdkActivityEventListener: IdenfySdkActivityEventListener

  init {
    idenfyReactNativeCallbacksUseCase = diProvider.idenfyReactNativeCallbacksUseCase
    idenfySdkActivityEventListener = diProvider.idenfySdkActivityEventListener
    reactContext.addActivityEventListener(idenfySdkActivityEventListener)
  }

  override fun getName(): String {
    return "IdenfyReactNative"
  }

  // Example method
  // See https://reactnative.dev/docs/native-modules-android
  @ReactMethod
  fun multiply(a: Int, b: Int, promise: Promise) {
    promise.resolve(a * b)
  }

  @ReactMethod
  fun start(config: ReadableMap, promise: Promise) {
    idenfyReactNativeCallbacksUseCase.setCallbacksReceiver(promise)

    val currentActivity = getCurrentActivity()

    if (currentActivity == null) {
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()
        ?.reject("error", Exception("Android activity does not exist"))
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

    try {

      val authToken = GetSdkDataFromConfig.getSdkTokenFromConfig(config)
      val idenfySettingsV2 = GetSdkDataFromConfig.getIdenfySettingsFromConfig(config, currentActivity)
      idenfySettingsV2.authToken = authToken

      IdenfyController.getInstance().initializeIdenfySDKV2WithManual(
        currentActivity,
        IdenfyController.IDENFY_REQUEST_CODE,
        idenfySettingsV2
      )
    }

    //Unexpected exceptions
    catch (e: Throwable) {
      e.printStackTrace()
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()?.reject(
        "error",
        Exception("Unexpected error. Verify that config is structured correctly.")
      )
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

  }

  @ReactMethod
  fun startRequestUpdate(config: ReadableMap, promise: Promise) {
    idenfyReactNativeCallbacksUseCase.setCallbacksReceiver(promise)

    val currentActivity = getCurrentActivity()

    if (currentActivity == null) {
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()
        ?.reject("error", Exception("Android activity does not exist"))
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

    try {

      val authToken = GetSdkDataFromConfig.getSdkTokenFromConfig(config)
      val idenfySettingsV2 = GetSdkDataFromConfig.getIdenfySettingsFromConfig(config, currentActivity)
      idenfySettingsV2.authToken = authToken

      IdenfyController.getInstance().initializeIdenfySDKV2WithManual(
        currentActivity,
        IdenfyController.IDENFY_REQUEST_CODE,
        idenfySettingsV2
      )
    }

    //Unexpected exceptions
    catch (e: Throwable) {
      e.printStackTrace()
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()?.reject(
        "error",
        Exception("Unexpected error. Verify that config is structured correctly.")
      )
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

  }

  @ReactMethod
  fun startBankCardVerification(config: ReadableMap, promise: Promise) {
    idenfyReactNativeCallbacksUseCase.setCallbacksReceiver(promise)

    val currentActivity = getCurrentActivity()

    if (currentActivity == null) {
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()
        ?.reject("error", Exception("Android activity does not exist"))
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

    try {
      val authToken = GetSdkDataFromConfig.getSdkTokenFromConfig(config)
      val immediateRedirect = GetSdkDataFromConfig.getImmediateRedirectFromConfig(config)

      val idenfyBankCardVerificationUISettings = IdenfyBankCardVerificationUISettings()
      if (config.hasKey("idenfyBankCardVerificationUISettings") && !config.isNull("idenfyBankCardVerificationUISettings")) {
        val bcvUISettings = config.getMap("idenfyBankCardVerificationUISettings")
        if (bcvUISettings != null && bcvUISettings.hasKey("idenfyColorScheme") && !bcvUISettings.isNull("idenfyColorScheme")) {
          val colorSchemeMap = bcvUISettings.getMap("idenfyColorScheme")
          if (colorSchemeMap != null) {
            idenfyBankCardVerificationUISettings.idenfyColorScheme = GetSdkDataFromConfig.decodeColorScheme(colorSchemeMap)
          }
        }
        GetSdkDataFromConfig.decodeLogoSettings(
          GetSdkDataFromConfig.getMapOrNull(bcvUISettings, "idenfyLogoSettings"),
          currentActivity
        )?.let {
          idenfyBankCardVerificationUISettings.idenfyLogoSettings = it
        }
      }

      val bankCardVerificationInitialization = BankCardVerificationInitialization(
        authToken,
        immediateRedirect,
        idenfyBankCardVerificationUISettings
      )

      IdenfyController.getInstance().initializeBankCardVerificationSDK(
        currentActivity,
        IdenfyController.IDENFY_REQUEST_CODE,
        bankCardVerificationInitialization
      )
    }

    //Unexpected exceptions
    catch (e: Throwable) {
      e.printStackTrace()
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()?.reject(
        "error",
        Exception("Unexpected error. Verify that config is structured correctly.")
      )
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

  }

  @ReactMethod
  fun startFaceReAuth(config: ReadableMap, promise: Promise) {
    idenfyReactNativeCallbacksUseCase.setCallbacksReceiver(promise)

    val currentActivity = getCurrentActivity()

    if (currentActivity == null) {
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()
        ?.reject("error", Exception("Android activity does not exist"))
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

    try {

      val authToken = GetSdkDataFromConfig.getSdkTokenFromConfig(config)
      val immediateRedirect = GetSdkDataFromConfig.getImmediateRedirectFromConfig(config)
      val faceAuthUISettings = GetSdkDataFromConfig.getFaceAuthSettingsFromConfig(config, currentActivity)
      val faceReauthenticationInitialization =
        FaceAuthenticationInitialization(authToken, immediateRedirect, faceAuthUISettings)
      IdenfyController.getInstance().initializeFaceAuthenticationSDKV2(
        currentActivity,
        IdenfyController.IDENFY_REQUEST_CODE,
        faceReauthenticationInitialization
      )
    }

    //Unexpected exceptions
    catch (e: Throwable) {
      e.printStackTrace()
      idenfyReactNativeCallbacksUseCase.getCallbackReceiver()?.reject(
        "error",
        Exception("Unexpected error. Verify that config is structured correctly.")
      )
      idenfyReactNativeCallbacksUseCase.resetPromise()
      return
    }

  }

}
