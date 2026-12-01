package com.idenfyreactnative.domain.utils

import android.content.Context
import android.util.Log
import com.facebook.react.bridge.ReadableMap
import com.idenfy.idenfySdk.api.ui.IdenfyFaceAuthUISettings
import com.idenfy.idenfySdk.api.initialization.IdenfySettingsV2
import com.idenfy.idenfySdk.api.models.DocumentCameraFrameVisibility
import com.idenfy.idenfySdk.api.models.IdenfyLogoPlacementEnum
import com.idenfy.idenfySdk.api.models.IdenfyOnBoardingViewTypeEnum
import com.idenfy.idenfySdk.api.models.ImmediateRedirectEnum
import com.idenfy.idenfySdk.api.ui.IdenfyIdentificationResultsUISettingsV2
import com.idenfy.idenfySdk.api.ui.IdenfyUISettingsV2
import com.idenfy.idenfySdk.api.ui.colors.IdenfyColorScheme
import com.idenfy.idenfySdk.api.ui.logo.IdenfyLogo
import com.idenfy.idenfySdk.api.ui.logo.IdenfyLogoSettings
import com.idenfy.idenfySdk.idenfycore.models.documentTypeData.DocumentTypeEnum
import com.idenfy.idenfySdk.CoreSdkInitialization.IdenfyLocaleEnum

internal object GetSdkDataFromConfig {
  fun getSdkTokenFromConfig(config: ReadableMap): String {
    return config.getString("authToken")!!
  }


  fun getIdenfySettingsFromConfig(config: ReadableMap, context: Context): IdenfySettingsV2 {
    val idenfySettings = IdenfySettingsV2()

    if (config.hasKey("idenfySettings") && !config.isNull("idenfySettings")) {
      val map = config.getMap("idenfySettings")!!

      if (map.hasKey("sslPinning") && !map.isNull("sslPinning")) {
        idenfySettings.sslPinning = map.getBoolean("sslPinning")
      }

      if (map.hasKey("selectedLocale") && !map.isNull("selectedLocale")) {
        val locale = map.getString("selectedLocale") ?: ""
        idenfySettings.selectedLocale = IdenfyLocaleEnum.valueOf(locale).locale
      }

      if (map.hasKey("idenfyUISettings") && !map.isNull("idenfyUISettings")) {
        val uiSettingsMap = map.getMap("idenfyUISettings") ?: return idenfySettings
        val idenfyUISettingsV2 = IdenfyUISettingsV2()

        if (uiSettingsMap.hasKey("isAdditionalSupportEnabled") && !uiSettingsMap.isNull("isAdditionalSupportEnabled")) {
          idenfyUISettingsV2.isAdditionalSupportEnabled =
            uiSettingsMap.getBoolean("isAdditionalSupportEnabled")
        }

        if (uiSettingsMap.hasKey("idenfyDocumentSelectionType") && !uiSettingsMap.isNull("idenfyDocumentSelectionType")) {
          val enum =
            uiSettingsMap.getString("idenfyDocumentSelectionType")?.camelToSnakeCase() ?: ""
          idenfyUISettingsV2.idenfyDocumentSelectionType =
            com.idenfy.idenfySdk.api.models.IdenfyDocumentSelectionTypeEnum.valueOf(enum)
        }

        if (uiSettingsMap.hasKey("idenfyOnBoardingViewType") && !uiSettingsMap.isNull("idenfyOnBoardingViewType")) {
          val enum = uiSettingsMap.getString("idenfyOnBoardingViewType")?.camelToSnakeCase() ?: ""
          idenfyUISettingsV2.idenfyOnBoardingViewTypeEnum =
            IdenfyOnBoardingViewTypeEnum.valueOf(enum)
        }

        if (uiSettingsMap.hasKey("isLanguageSelectionNeeded") && !uiSettingsMap.isNull("isLanguageSelectionNeeded")) {
          idenfyUISettingsV2.isLanguageSelectionNeeded =
            uiSettingsMap.getBoolean("isLanguageSelectionNeeded")
        }

        if (uiSettingsMap.hasKey("idenfyInstructionsEnum") && !uiSettingsMap.isNull("idenfyInstructionsEnum")) {
          val enum = uiSettingsMap.getString("idenfyInstructionsEnum")?.uppercase() ?: ""
          idenfyUISettingsV2.idenfyInstructionsType =
            com.idenfy.idenfySdk.camerasession.commoncamerasession.presentation.model.IdenfyInstructionsType.valueOf(
              enum
            )
        }

        if (uiSettingsMap.hasKey("idenfyIdentificationResultsUISettingsV2") && !uiSettingsMap.isNull(
            "idenfyIdentificationResultsUISettingsV2"
          )
        ) {
          val resultsUISettingsMap =
            uiSettingsMap.getMap("idenfyIdentificationResultsUISettingsV2") ?: return idenfySettings
          val idenfyIdentificationResultsUISettingsV2 = IdenfyIdentificationResultsUISettingsV2()

          if (resultsUISettingsMap.hasKey("isShowErrorSpinnerImmediateRedirect") && !resultsUISettingsMap.isNull(
              "isShowErrorSpinnerImmediateRedirect"
            )
          ) {
            idenfyIdentificationResultsUISettingsV2.isShowErrorSpinnerImmediateRedirect =
              resultsUISettingsMap.getBoolean("isShowErrorSpinnerImmediateRedirect")
          }

          if (resultsUISettingsMap.hasKey("isAdditionalUploadingInformationVisible") && !resultsUISettingsMap.isNull(
              "isAdditionalUploadingInformationVisible"
            )
          ) {
            idenfyIdentificationResultsUISettingsV2.isAdditionalUploadingInformationVisible =
              resultsUISettingsMap.getBoolean("isAdditionalUploadingInformationVisible")
          }

          if (resultsUISettingsMap.hasKey("isShowSuccessSpinnerImmediateRedirect") && !resultsUISettingsMap.isNull(
              "isShowSuccessSpinnerImmediateRedirect"
            )
          ) {
            idenfyIdentificationResultsUISettingsV2.isShowSuccessSpinnerImmediateRedirect =
              resultsUISettingsMap.getBoolean("isShowSuccessSpinnerImmediateRedirect")
          }

          idenfyUISettingsV2.idenfyIdentificationResultsUISettingsV2 =
            idenfyIdentificationResultsUISettingsV2
        }

        if (uiSettingsMap.hasKey("immediateRedirectEnum") && !uiSettingsMap.isNull("immediateRedirectEnum")) {
          val enum = uiSettingsMap.getString("immediateRedirectEnum")?.camelToSnakeCase() ?: ""
          idenfyUISettingsV2.immediateRedirectEnum = ImmediateRedirectEnum.valueOf(enum)
        }

        if (uiSettingsMap.hasKey("mismatchTagsAlert") && !uiSettingsMap.isNull("mismatchTagsAlert")) {
          idenfyUISettingsV2.mismatchTagsAlert =
            uiSettingsMap.getBoolean("mismatchTagsAlert")
        }

        if (uiSettingsMap.hasKey("withCountryAndDocumentSelectionJoined") && !uiSettingsMap.isNull("withCountryAndDocumentSelectionJoined")) {
          idenfyUISettingsV2.withCountryAndDocumentSelectionJoined =
            uiSettingsMap.getBoolean("withCountryAndDocumentSelectionJoined")
        }

        if (uiSettingsMap.hasKey("useBottomSheetDialogs") && !uiSettingsMap.isNull("useBottomSheetDialogs")) {
          idenfyUISettingsV2.useBottomSheetDialogs =
            uiSettingsMap.getBoolean("useBottomSheetDialogs")
        }

        if (uiSettingsMap.hasKey("documentCameraFrameVisibility") && !uiSettingsMap.isNull("documentCameraFrameVisibility")) {
          val visibilityMap =
            uiSettingsMap.getMap("documentCameraFrameVisibility")!!
          val visibilityValue = visibilityMap.getString("value")

          idenfyUISettingsV2.documentFrameVisibility = when (visibilityValue) {
            "HiddenForAllCountriesAndDocumentTypes" -> DocumentCameraFrameVisibility.HiddenForAllCountriesAndDocumentTypes
            "HiddenForSpecificCountriesAndDocumentTypes" -> {
              val countriesAndDocuments: Map<String, List<String>> = visibilityMap.getMap("countriesAndDocuments")?.toHashMap() as? Map<String, List<String>>
                ?: emptyMap<String, List<String>>()
              val updatedMap: Map<String, List<DocumentTypeEnum>> = countriesAndDocuments.mapValues { entry ->
                entry.value.mapNotNull {
                  try {
                    DocumentTypeEnum.valueOf(it)
                  } catch (e: IllegalArgumentException) {
                    null
                  }
                }
              }
              DocumentCameraFrameVisibility.HiddenForSpecificCountriesAndDocumentTypes(updatedMap)
            }
            else -> null
          }
        }
        if (uiSettingsMap.hasKey("idenfyColorScheme") && !uiSettingsMap.isNull("idenfyColorScheme")) {
          val colorSchemeMap = uiSettingsMap.getMap("idenfyColorScheme")
          decodeColorScheme(colorSchemeMap)?.let {
            idenfyUISettingsV2.idenfyColorScheme = it
          }
        }
        decodeLogoSettings(getMapOrNull(uiSettingsMap, "idenfyLogoSettings"), context)?.let {
          idenfyUISettingsV2.idenfyLogoSettings = it
        }

        idenfySettings.idenfyUISettingsV2 = idenfyUISettingsV2
      }
    }
    return idenfySettings
  }

  fun getFaceAuthSettingsFromConfig(config: ReadableMap, context: Context): IdenfyFaceAuthUISettings {
    val faceAuthUISettings = IdenfyFaceAuthUISettings()
    val map = config.getMap("idenfyFaceAuthUISettings")

    if (map?.getBoolean("isLanguageSelectionNeeded") != null) {
      faceAuthUISettings.isLanguageSelectionNeeded = map.getBoolean("isLanguageSelectionNeeded")
    }
    if (map?.getBoolean("skipOnBoardingView") != null) {
      faceAuthUISettings.skipOnBoardingView = map.getBoolean("skipOnBoardingView")
    }
    if (map != null && map.hasKey("idenfyColorScheme") && !map.isNull("idenfyColorScheme")) {
      val colorSchemeMap = map.getMap("idenfyColorScheme")
      decodeColorScheme(colorSchemeMap)?.let {
        faceAuthUISettings.idenfyColorScheme = it
      }
    }
    decodeLogoSettings(getMapOrNull(map, "idenfyLogoSettings"), context)?.let {
      faceAuthUISettings.idenfyLogoSettings = it
    }
    return faceAuthUISettings
  }

  fun getMapOrNull(map: ReadableMap?, key: String): ReadableMap? {
    return if (map != null && map.hasKey(key) && !map.isNull(key)) map.getMap(key) else null
  }

  /**
   * Decodes custom logos by their placement. The logo image is resolved by name
   * from the drawable (or mipmap) resources of the app.
   */
  fun decodeLogoSettings(map: ReadableMap?, context: Context): IdenfyLogoSettings? {
    if (map == null) return null
    val settings = IdenfyLogoSettings()
    map.toHashMap().forEach { (placementKey, logoValue) ->
      val placement = try {
        IdenfyLogoPlacementEnum.valueOf(placementKey.uppercase())
      } catch (e: IllegalArgumentException) {
        return@forEach
      }
      val logoMap = logoValue as? Map<*, *> ?: return@forEach
      val imageName = logoMap["imageName"] as? String ?: return@forEach
      var drawableRes =
        context.resources.getIdentifier(imageName, "drawable", context.packageName)
      if (drawableRes == 0) {
        drawableRes =
          context.resources.getIdentifier(imageName, "mipmap", context.packageName)
      }
      if (drawableRes == 0) {
        Log.w("IdenfyReactNative", "Custom logo drawable '$imageName' was not found, the logo is skipped")
        return@forEach
      }
      settings.setLogo(
        IdenfyLogo(
          drawableRes,
          (logoMap["tint"] as? Number)?.toLong()?.toInt(),
          (logoMap["alpha"] as? Number)?.toFloat(),
          (logoMap["width"] as? Number)?.let { Math.round(it.toDouble()).toInt() },
          (logoMap["height"] as? Number)?.let { Math.round(it.toDouble()).toInt() }
        ),
        placement
      )
    }
    return if (settings.isEmpty()) null else settings
  }

  fun getImmediateRedirectFromConfig(config: ReadableMap): Boolean {
    return if (config.hasKey("withImmediateRedirect")) {
      config.getBoolean("withImmediateRedirect")
    } else {
      false
    }
  }


  fun decodeColorScheme(map: ReadableMap?): IdenfyColorScheme? {
    if (map == null) return null
    val scheme = IdenfyColorScheme()
    if (map.hasKey("idenfyBackgroundColorV2") && !map.isNull("idenfyBackgroundColorV2")) scheme.idenfyBackgroundColorV2 = map.getDouble("idenfyBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyMainColorV2") && !map.isNull("idenfyMainColorV2")) scheme.idenfyMainColorV2 = map.getDouble("idenfyMainColorV2").toLong().toInt()
    if (map.hasKey("idenfyMainDarkerColorV2") && !map.isNull("idenfyMainDarkerColorV2")) scheme.idenfyMainDarkerColorV2 = map.getDouble("idenfyMainDarkerColorV2").toLong().toInt()
    if (map.hasKey("idenfySecondColorV2") && !map.isNull("idenfySecondColorV2")) scheme.idenfySecondColorV2 = map.getDouble("idenfySecondColorV2").toLong().toInt()
    if (map.hasKey("idenfyMainColor50percentV2") && !map.isNull("idenfyMainColor50percentV2")) scheme.idenfyMainColor50percentV2 = map.getDouble("idenfyMainColor50percentV2").toLong().toInt()
    if (map.hasKey("idenfySecondColor6percentV2") && !map.isNull("idenfySecondColor6percentV2")) scheme.idenfySecondColor6percentV2 = map.getDouble("idenfySecondColor6percentV2").toLong().toInt()
    if (map.hasKey("idenfySecondColor20percentV2") && !map.isNull("idenfySecondColor20percentV2")) scheme.idenfySecondColor20percentV2 = map.getDouble("idenfySecondColor20percentV2").toLong().toInt()
    if (map.hasKey("idenfySecondColor50percentV2") && !map.isNull("idenfySecondColor50percentV2")) scheme.idenfySecondColor50percentV2 = map.getDouble("idenfySecondColor50percentV2").toLong().toInt()
    if (map.hasKey("idenfySecondColor80percentV2") && !map.isNull("idenfySecondColor80percentV2")) scheme.idenfySecondColor80percentV2 = map.getDouble("idenfySecondColor80percentV2").toLong().toInt()
    if (map.hasKey("idenfyInactiveColorV2") && !map.isNull("idenfyInactiveColorV2")) scheme.idenfyInactiveColorV2 = map.getDouble("idenfyInactiveColorV2").toLong().toInt()
    if (map.hasKey("idenfyStepSuccessColorV2") && !map.isNull("idenfyStepSuccessColorV2")) scheme.idenfyStepSuccessColorV2 = map.getDouble("idenfyStepSuccessColorV2").toLong().toInt()
    if (map.hasKey("idenfyStepErrorColorV2") && !map.isNull("idenfyStepErrorColorV2")) scheme.idenfyStepErrorColorV2 = map.getDouble("idenfyStepErrorColorV2").toLong().toInt()
    if (map.hasKey("idenfyFaceOvalStrokeColor") && !map.isNull("idenfyFaceOvalStrokeColor")) scheme.idenfyFaceOvalStrokeColor = map.getDouble("idenfyFaceOvalStrokeColor").toLong().toInt()
    if (map.hasKey("idenfyTakePhotoButtonBackgroundFocused") && !map.isNull("idenfyTakePhotoButtonBackgroundFocused")) scheme.idenfyTakePhotoButtonBackgroundFocused = map.getDouble("idenfyTakePhotoButtonBackgroundFocused").toLong().toInt()
    if (map.hasKey("idenfyTakePhotoButtonIconUnFocused") && !map.isNull("idenfyTakePhotoButtonIconUnFocused")) scheme.idenfyTakePhotoButtonIconUnFocused = map.getDouble("idenfyTakePhotoButtonIconUnFocused").toLong().toInt()
    if (map.hasKey("idenfyTransparentCameraOverlayV2") && !map.isNull("idenfyTransparentCameraOverlayV2")) scheme.idenfyTransparentCameraOverlayV2 = map.getDouble("idenfyTransparentCameraOverlayV2").toLong().toInt()
    if (map.hasKey("idenfyDrawerCurrentInstructionIndicatorColorV2") && !map.isNull("idenfyDrawerCurrentInstructionIndicatorColorV2")) scheme.idenfyDrawerCurrentInstructionIndicatorColorV2 = map.getDouble("idenfyDrawerCurrentInstructionIndicatorColorV2").toLong().toInt()
    if (map.hasKey("idenfyDrawerInstructionControlsTintColorV2") && !map.isNull("idenfyDrawerInstructionControlsTintColorV2")) scheme.idenfyDrawerInstructionControlsTintColorV2 = map.getDouble("idenfyDrawerInstructionControlsTintColorV2").toLong().toInt()
    if (map.hasKey("idenfyPhotoResultDetailsCardBackgroundColorV2") && !map.isNull("idenfyPhotoResultDetailsCardBackgroundColorV2")) scheme.idenfyPhotoResultDetailsCardBackgroundColorV2 = map.getDouble("idenfyPhotoResultDetailsCardBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyRedColorV2") && !map.isNull("idenfyRedColorV2")) scheme.idenfyRedColorV2 = map.getDouble("idenfyRedColorV2").toLong().toInt()
    if (map.hasKey("idenfyErrorRedColorV2") && !map.isNull("idenfyErrorRedColorV2")) scheme.idenfyErrorRedColorV2 = map.getDouble("idenfyErrorRedColorV2").toLong().toInt()
    if (map.hasKey("idenfyErrorLightRedColorV2") && !map.isNull("idenfyErrorLightRedColorV2")) scheme.idenfyErrorLightRedColorV2 = map.getDouble("idenfyErrorLightRedColorV2").toLong().toInt()
    if (map.hasKey("idenfyGrayColorV2") && !map.isNull("idenfyGrayColorV2")) scheme.idenfyGrayColorV2 = map.getDouble("idenfyGrayColorV2").toLong().toInt()
    if (map.hasKey("idenfyTransparentCameraOverlay") && !map.isNull("idenfyTransparentCameraOverlay")) scheme.idenfyTransparentCameraOverlay = map.getDouble("idenfyTransparentCameraOverlay").toLong().toInt()
    if (map.hasKey("idenfyHelpSheetOverlay") && !map.isNull("idenfyHelpSheetOverlay")) scheme.idenfyHelpSheetOverlay = map.getDouble("idenfyHelpSheetOverlay").toLong().toInt()
    if (map.hasKey("idenfyLivenessBackgroundColor") && !map.isNull("idenfyLivenessBackgroundColor")) scheme.idenfyLivenessBackgroundColor = map.getDouble("idenfyLivenessBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBlack") && !map.isNull("idenfyBlack")) scheme.idenfyBlack = map.getDouble("idenfyBlack").toLong().toInt()
    if (map.hasKey("idenfyWhite") && !map.isNull("idenfyWhite")) scheme.idenfyWhite = map.getDouble("idenfyWhite").toLong().toInt()
    if (map.hasKey("idenfyWarningLightYellowV2") && !map.isNull("idenfyWarningLightYellowV2")) scheme.idenfyWarningLightYellowV2 = map.getDouble("idenfyWarningLightYellowV2").toLong().toInt()
    if (map.hasKey("idenfyWarningYellowV2") && !map.isNull("idenfyWarningYellowV2")) scheme.idenfyWarningYellowV2 = map.getDouble("idenfyWarningYellowV2").toLong().toInt()
    if (map.hasKey("idenfyBackgroundGreenV2") && !map.isNull("idenfyBackgroundGreenV2")) scheme.idenfyBackgroundGreenV2 = map.getDouble("idenfyBackgroundGreenV2").toLong().toInt()
    if (map.hasKey("idenfyBorderGreenV2") && !map.isNull("idenfyBorderGreenV2")) scheme.idenfyBorderGreenV2 = map.getDouble("idenfyBorderGreenV2").toLong().toInt()
    if (map.hasKey("idenfyPurpleColor") && !map.isNull("idenfyPurpleColor")) scheme.idenfyPurpleColor = map.getDouble("idenfyPurpleColor").toLong().toInt()
    if (map.hasKey("idenfyPurpleTextColor") && !map.isNull("idenfyPurpleTextColor")) scheme.idenfyPurpleTextColor = map.getDouble("idenfyPurpleTextColor").toLong().toInt()
    if (map.hasKey("idenfyPurpleBackgroundColor") && !map.isNull("idenfyPurpleBackgroundColor")) scheme.idenfyPurpleBackgroundColor = map.getDouble("idenfyPurpleBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyLightBlueColor") && !map.isNull("idenfyLightBlueColor")) scheme.idenfyLightBlueColor = map.getDouble("idenfyLightBlueColor").toLong().toInt()
    if (map.hasKey("idenfyBlueColor") && !map.isNull("idenfyBlueColor")) scheme.idenfyBlueColor = map.getDouble("idenfyBlueColor").toLong().toInt()
    if (map.hasKey("idenfyLightGrayColor") && !map.isNull("idenfyLightGrayColor")) scheme.idenfyLightGrayColor = map.getDouble("idenfyLightGrayColor").toLong().toInt()
    if (map.hasKey("idenfyBlackV2") && !map.isNull("idenfyBlackV2")) scheme.idenfyBlackV2 = map.getDouble("idenfyBlackV2").toLong().toInt()
    if (map.hasKey("idenfyDefaultAppBarBackgroundColor") && !map.isNull("idenfyDefaultAppBarBackgroundColor")) scheme.idenfyDefaultAppBarBackgroundColor = map.getDouble("idenfyDefaultAppBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDefaultAppBarIconTintColor") && !map.isNull("idenfyDefaultAppBarIconTintColor")) scheme.idenfyDefaultAppBarIconTintColor = map.getDouble("idenfyDefaultAppBarIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPreviewSessionAppBarBackgroundColor") && !map.isNull("idenfyCameraPreviewSessionAppBarBackgroundColor")) scheme.idenfyCameraPreviewSessionAppBarBackgroundColor = map.getDouble("idenfyCameraPreviewSessionAppBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPreviewSessionAppBarBackButtonTintColor") && !map.isNull("idenfyCameraPreviewSessionAppBarBackButtonTintColor")) scheme.idenfyCameraPreviewSessionAppBarBackButtonTintColor = map.getDouble("idenfyCameraPreviewSessionAppBarBackButtonTintColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPreviewSessionAppBarCameraFlashButtonTintColor") && !map.isNull("idenfyCameraPreviewSessionAppBarCameraFlashButtonTintColor")) scheme.idenfyCameraPreviewSessionAppBarCameraFlashButtonTintColor = map.getDouble("idenfyCameraPreviewSessionAppBarCameraFlashButtonTintColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPreviewSessionAppBarBackButtonTextColor") && !map.isNull("idenfyCameraPreviewSessionAppBarBackButtonTextColor")) scheme.idenfyCameraPreviewSessionAppBarBackButtonTextColor = map.getDouble("idenfyCameraPreviewSessionAppBarBackButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceAuthenticationCameraPreviewSessionAppBarCameraLanguageSelectionTintColor") && !map.isNull("idenfyFaceAuthenticationCameraPreviewSessionAppBarCameraLanguageSelectionTintColor")) scheme.idenfyFaceAuthenticationCameraPreviewSessionAppBarCameraLanguageSelectionTintColor = map.getDouble("idenfyFaceAuthenticationCameraPreviewSessionAppBarCameraLanguageSelectionTintColor").toLong().toInt()
    if (map.hasKey("idenfyNoBackButtonAppBarBackgroundColor") && !map.isNull("idenfyNoBackButtonAppBarBackgroundColor")) scheme.idenfyNoBackButtonAppBarBackgroundColor = map.getDouble("idenfyNoBackButtonAppBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyPhotoResultAppBarBackgroundColor") && !map.isNull("idenfyPhotoResultAppBarBackgroundColor")) scheme.idenfyPhotoResultAppBarBackgroundColor = map.getDouble("idenfyPhotoResultAppBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyPhotoResultAppBarBackButtonTextColor") && !map.isNull("idenfyPhotoResultAppBarBackButtonTextColor")) scheme.idenfyPhotoResultAppBarBackButtonTextColor = map.getDouble("idenfyPhotoResultAppBarBackButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewInstructionsAlertBackgroundColorV2") && !map.isNull("idenfyIdentificationResultsViewInstructionsAlertBackgroundColorV2")) scheme.idenfyIdentificationResultsViewInstructionsAlertBackgroundColorV2 = map.getDouble("idenfyIdentificationResultsViewInstructionsAlertBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewInstructionsAlertLoadingSpinnerColor") && !map.isNull("idenfyIdentificationResultsViewInstructionsAlertLoadingSpinnerColor")) scheme.idenfyIdentificationResultsViewInstructionsAlertLoadingSpinnerColor = map.getDouble("idenfyIdentificationResultsViewInstructionsAlertLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewInstructionsAlertTitleTextColorV2") && !map.isNull("idenfyIdentificationResultsViewInstructionsAlertTitleTextColorV2")) scheme.idenfyIdentificationResultsViewInstructionsAlertTitleTextColorV2 = map.getDouble("idenfyIdentificationResultsViewInstructionsAlertTitleTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewInstructionsAlertContinueButtonTextColorV2") && !map.isNull("idenfyIdentificationResultsViewInstructionsAlertContinueButtonTextColorV2")) scheme.idenfyIdentificationResultsViewInstructionsAlertContinueButtonTextColorV2 = map.getDouble("idenfyIdentificationResultsViewInstructionsAlertContinueButtonTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewInstructionsAlertProgressBarProgressColorV2") && !map.isNull("idenfyIdentificationResultsViewInstructionsAlertProgressBarProgressColorV2")) scheme.idenfyIdentificationResultsViewInstructionsAlertProgressBarProgressColorV2 = map.getDouble("idenfyIdentificationResultsViewInstructionsAlertProgressBarProgressColorV2").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewBackgroundColor") && !map.isNull("idenfyDocumentSelectionViewBackgroundColor")) scheme.idenfyDocumentSelectionViewBackgroundColor = map.getDouble("idenfyDocumentSelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewTitleTextColor") && !map.isNull("idenfyDocumentSelectionViewTitleTextColor")) scheme.idenfyDocumentSelectionViewTitleTextColor = map.getDouble("idenfyDocumentSelectionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewDescriptionTextColor") && !map.isNull("idenfyDocumentSelectionViewDescriptionTextColor")) scheme.idenfyDocumentSelectionViewDescriptionTextColor = map.getDouble("idenfyDocumentSelectionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewBorderColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewBorderColor")) scheme.idenfyDocumentSelectionViewRecyclerViewBorderColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewBorderColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewBackgroundColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewBackgroundColor")) scheme.idenfyDocumentSelectionViewRecyclerViewBackgroundColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewItemBackgroundColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewItemBackgroundColor")) scheme.idenfyDocumentSelectionViewRecyclerViewItemBackgroundColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewItemBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewItemBorderColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewItemBorderColor")) scheme.idenfyDocumentSelectionViewRecyclerViewItemBorderColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewItemBorderColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewItemTitleTextColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewItemTitleTextColor")) scheme.idenfyDocumentSelectionViewRecyclerViewItemTitleTextColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewItemTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewItemHighlightedTextColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewItemHighlightedTextColor")) scheme.idenfyDocumentSelectionViewRecyclerViewItemHighlightedTextColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewItemHighlightedTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewRecyclerViewItemHighlightedBackgroundColor") && !map.isNull("idenfyDocumentSelectionViewRecyclerViewItemHighlightedBackgroundColor")) scheme.idenfyDocumentSelectionViewRecyclerViewItemHighlightedBackgroundColor = map.getDouble("idenfyDocumentSelectionViewRecyclerViewItemHighlightedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyDocumentSelectionViewContinueButtonDisabledBackgroundColor")) scheme.idenfyDocumentSelectionViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyDocumentSelectionViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewContinueButtonDisabledTextColor") && !map.isNull("idenfyDocumentSelectionViewContinueButtonDisabledTextColor")) scheme.idenfyDocumentSelectionViewContinueButtonDisabledTextColor = map.getDouble("idenfyDocumentSelectionViewContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentSelectionViewContinueButtonEnabledTextColor") && !map.isNull("idenfyDocumentSelectionViewContinueButtonEnabledTextColor")) scheme.idenfyDocumentSelectionViewContinueButtonEnabledTextColor = map.getDouble("idenfyDocumentSelectionViewContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceAuthenticationResultsViewBackgroundColor") && !map.isNull("idenfyFaceAuthenticationResultsViewBackgroundColor")) scheme.idenfyFaceAuthenticationResultsViewBackgroundColor = map.getDouble("idenfyFaceAuthenticationResultsViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyFaceAuthenticationResultsCommonInformationTitleTextColor") && !map.isNull("idenfyFaceAuthenticationResultsCommonInformationTitleTextColor")) scheme.idenfyFaceAuthenticationResultsCommonInformationTitleTextColor = map.getDouble("idenfyFaceAuthenticationResultsCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceAuthenticationResultsCommonInformationDescriptionTextColor") && !map.isNull("idenfyFaceAuthenticationResultsCommonInformationDescriptionTextColor")) scheme.idenfyFaceAuthenticationResultsCommonInformationDescriptionTextColor = map.getDouble("idenfyFaceAuthenticationResultsCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceAuthenticationResultsContinueButtonTextColor") && !map.isNull("idenfyFaceAuthenticationResultsContinueButtonTextColor")) scheme.idenfyFaceAuthenticationResultsContinueButtonTextColor = map.getDouble("idenfyFaceAuthenticationResultsContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionBackgroundColor") && !map.isNull("idenfyFaceCameraPreviewSessionBackgroundColor")) scheme.idenfyFaceCameraPreviewSessionBackgroundColor = map.getDouble("idenfyFaceCameraPreviewSessionBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionOvalOutsideColor") && !map.isNull("idenfyFaceCameraPreviewSessionOvalOutsideColor")) scheme.idenfyFaceCameraPreviewSessionOvalOutsideColor = map.getDouble("idenfyFaceCameraPreviewSessionOvalOutsideColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionBottomActionButtonsViewBackgroundColor") && !map.isNull("idenfyFaceCameraPreviewSessionBottomActionButtonsViewBackgroundColor")) scheme.idenfyFaceCameraPreviewSessionBottomActionButtonsViewBackgroundColor = map.getDouble("idenfyFaceCameraPreviewSessionBottomActionButtonsViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedTintColor") && !map.isNull("idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedTintColor")) scheme.idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedTintColor = map.getDouble("idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedTintColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedTintColor") && !map.isNull("idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedTintColor")) scheme.idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedTintColor = map.getDouble("idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedTintColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor") && !map.isNull("idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor")) scheme.idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor = map.getDouble("idenfyFaceCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor") && !map.isNull("idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor")) scheme.idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor = map.getDouble("idenfyFaceCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionFaceOvalColor") && !map.isNull("idenfyFaceCameraPreviewSessionFaceOvalColor")) scheme.idenfyFaceCameraPreviewSessionFaceOvalColor = map.getDouble("idenfyFaceCameraPreviewSessionFaceOvalColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionFaceOvalNotDetectedColor") && !map.isNull("idenfyFaceCameraPreviewSessionFaceOvalNotDetectedColor")) scheme.idenfyFaceCameraPreviewSessionFaceOvalNotDetectedColor = map.getDouble("idenfyFaceCameraPreviewSessionFaceOvalNotDetectedColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionFaceOvalWarningColor") && !map.isNull("idenfyFaceCameraPreviewSessionFaceOvalWarningColor")) scheme.idenfyFaceCameraPreviewSessionFaceOvalWarningColor = map.getDouble("idenfyFaceCameraPreviewSessionFaceOvalWarningColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionScanBandColor") && !map.isNull("idenfyFaceCameraPreviewSessionScanBandColor")) scheme.idenfyFaceCameraPreviewSessionScanBandColor = map.getDouble("idenfyFaceCameraPreviewSessionScanBandColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionFaceDetectedColor") && !map.isNull("idenfyFaceCameraPreviewSessionFaceDetectedColor")) scheme.idenfyFaceCameraPreviewSessionFaceDetectedColor = map.getDouble("idenfyFaceCameraPreviewSessionFaceDetectedColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewTitleTextColor") && !map.isNull("idenfyFaceCameraPreviewTitleTextColor")) scheme.idenfyFaceCameraPreviewTitleTextColor = map.getDouble("idenfyFaceCameraPreviewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewDescriptionTextColor") && !map.isNull("idenfyFaceCameraPreviewDescriptionTextColor")) scheme.idenfyFaceCameraPreviewDescriptionTextColor = map.getDouble("idenfyFaceCameraPreviewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyFaceCameraPreviewSessionLivenessAccentColor") && !map.isNull("idenfyFaceCameraPreviewSessionLivenessAccentColor")) scheme.idenfyFaceCameraPreviewSessionLivenessAccentColor = map.getDouble("idenfyFaceCameraPreviewSessionLivenessAccentColor").toLong().toInt()
    if (map.hasKey("idenfyGradientButtonColorStart") && !map.isNull("idenfyGradientButtonColorStart")) scheme.idenfyGradientButtonColorStart = map.getDouble("idenfyGradientButtonColorStart").toLong().toInt()
    if (map.hasKey("idenfyGradientButtonColorEnd") && !map.isNull("idenfyGradientButtonColorEnd")) scheme.idenfyGradientButtonColorEnd = map.getDouble("idenfyGradientButtonColorEnd").toLong().toInt()
    if (map.hasKey("idenfyRetakeButtonBackgroundColor") && !map.isNull("idenfyRetakeButtonBackgroundColor")) scheme.idenfyRetakeButtonBackgroundColor = map.getDouble("idenfyRetakeButtonBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyRetakeButtonBorderColor") && !map.isNull("idenfyRetakeButtonBorderColor")) scheme.idenfyRetakeButtonBorderColor = map.getDouble("idenfyRetakeButtonBorderColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewBackgroundColor") && !map.isNull("idenfyIdentificationResultsViewBackgroundColor")) scheme.idenfyIdentificationResultsViewBackgroundColor = map.getDouble("idenfyIdentificationResultsViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewTitleTextColor") && !map.isNull("idenfyIdentificationResultsViewTitleTextColor")) scheme.idenfyIdentificationResultsViewTitleTextColor = map.getDouble("idenfyIdentificationResultsViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDescriptionTextColor") && !map.isNull("idenfyIdentificationResultsViewDescriptionTextColor")) scheme.idenfyIdentificationResultsViewDescriptionTextColor = map.getDouble("idenfyIdentificationResultsViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDocumentStepTitleTextColor") && !map.isNull("idenfyIdentificationResultsViewDocumentStepTitleTextColor")) scheme.idenfyIdentificationResultsViewDocumentStepTitleTextColor = map.getDouble("idenfyIdentificationResultsViewDocumentStepTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerLoadingColor") && !map.isNull("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerLoadingColor")) scheme.idenfyIdentificationResultsViewDocumentStepLoadingStepDividerLoadingColor = map.getDouble("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerLoadingColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDocumentStepLoadingSpinnerAccentColor") && !map.isNull("idenfyIdentificationResultsViewDocumentStepLoadingSpinnerAccentColor")) scheme.idenfyIdentificationResultsViewDocumentStepLoadingSpinnerAccentColor = map.getDouble("idenfyIdentificationResultsViewDocumentStepLoadingSpinnerAccentColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerSuccessColor") && !map.isNull("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerSuccessColor")) scheme.idenfyIdentificationResultsViewDocumentStepLoadingStepDividerSuccessColor = map.getDouble("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerSuccessColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerErrorColor") && !map.isNull("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerErrorColor")) scheme.idenfyIdentificationResultsViewDocumentStepLoadingStepDividerErrorColor = map.getDouble("idenfyIdentificationResultsViewDocumentStepLoadingStepDividerErrorColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewDocumentStepScrollBarThumbColor") && !map.isNull("idenfyIdentificationResultsViewDocumentStepScrollBarThumbColor")) scheme.idenfyIdentificationResultsViewDocumentStepScrollBarThumbColor = map.getDouble("idenfyIdentificationResultsViewDocumentStepScrollBarThumbColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewRetakeButtonTextColor") && !map.isNull("idenfyIdentificationResultsViewRetakeButtonTextColor")) scheme.idenfyIdentificationResultsViewRetakeButtonTextColor = map.getDouble("idenfyIdentificationResultsViewRetakeButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewContentMaskForegroundColor") && !map.isNull("idenfyIdentificationResultsViewContentMaskForegroundColor")) scheme.idenfyIdentificationResultsViewContentMaskForegroundColor = map.getDouble("idenfyIdentificationResultsViewContentMaskForegroundColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewSuccessStepTextColor") && !map.isNull("idenfyIdentificationResultsViewSuccessStepTextColor")) scheme.idenfyIdentificationResultsViewSuccessStepTextColor = map.getDouble("idenfyIdentificationResultsViewSuccessStepTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewErrorStepTextColorV2") && !map.isNull("idenfyIdentificationResultsViewErrorStepTextColorV2")) scheme.idenfyIdentificationResultsViewErrorStepTextColorV2 = map.getDouble("idenfyIdentificationResultsViewErrorStepTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewCountryMismatchAlertBackgroundColorV2") && !map.isNull("idenfyIdentificationResultsViewCountryMismatchAlertBackgroundColorV2")) scheme.idenfyIdentificationResultsViewCountryMismatchAlertBackgroundColorV2 = map.getDouble("idenfyIdentificationResultsViewCountryMismatchAlertBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewCountryMismatchAlertTitleTextColorV2") && !map.isNull("idenfyIdentificationResultsViewCountryMismatchAlertTitleTextColorV2")) scheme.idenfyIdentificationResultsViewCountryMismatchAlertTitleTextColorV2 = map.getDouble("idenfyIdentificationResultsViewCountryMismatchAlertTitleTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewCountryMismatchAlertDescriptionTextColorV2") && !map.isNull("idenfyIdentificationResultsViewCountryMismatchAlertDescriptionTextColorV2")) scheme.idenfyIdentificationResultsViewCountryMismatchAlertDescriptionTextColorV2 = map.getDouble("idenfyIdentificationResultsViewCountryMismatchAlertDescriptionTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewCountryMismatchAlertContinueButtonTextColorV2") && !map.isNull("idenfyIdentificationResultsViewCountryMismatchAlertContinueButtonTextColorV2")) scheme.idenfyIdentificationResultsViewCountryMismatchAlertContinueButtonTextColorV2 = map.getDouble("idenfyIdentificationResultsViewCountryMismatchAlertContinueButtonTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewCountryMismatchAlertBackButtonTextColorV2") && !map.isNull("idenfyIdentificationResultsViewCountryMismatchAlertBackButtonTextColorV2")) scheme.idenfyIdentificationResultsViewCountryMismatchAlertBackButtonTextColorV2 = map.getDouble("idenfyIdentificationResultsViewCountryMismatchAlertBackButtonTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMrzNotFoundAlertBackgroundColorV2") && !map.isNull("idenfyIdentificationResultsViewMrzNotFoundAlertBackgroundColorV2")) scheme.idenfyIdentificationResultsViewMrzNotFoundAlertBackgroundColorV2 = map.getDouble("idenfyIdentificationResultsViewMrzNotFoundAlertBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMrzNotFoundAlertTitleTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMrzNotFoundAlertTitleTextColorV2")) scheme.idenfyIdentificationResultsViewMrzNotFoundAlertTitleTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMrzNotFoundAlertTitleTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMrzNotFoundAlertDescriptionTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMrzNotFoundAlertDescriptionTextColorV2")) scheme.idenfyIdentificationResultsViewMrzNotFoundAlertDescriptionTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMrzNotFoundAlertDescriptionTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMrzNotFoundAlertContinueButtonTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMrzNotFoundAlertContinueButtonTextColorV2")) scheme.idenfyIdentificationResultsViewMrzNotFoundAlertContinueButtonTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMrzNotFoundAlertContinueButtonTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMrzNotFoundAlertBackButtonTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMrzNotFoundAlertBackButtonTextColorV2")) scheme.idenfyIdentificationResultsViewMrzNotFoundAlertBackButtonTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMrzNotFoundAlertBackButtonTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMismatchTagsFoundAlertBackgroundColorV2") && !map.isNull("idenfyIdentificationResultsViewMismatchTagsFoundAlertBackgroundColorV2")) scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertBackgroundColorV2 = map.getDouble("idenfyIdentificationResultsViewMismatchTagsFoundAlertBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMismatchTagsFoundAlertTitleTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMismatchTagsFoundAlertTitleTextColorV2")) scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertTitleTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMismatchTagsFoundAlertTitleTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMismatchTagsFoundAlertDescriptionTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMismatchTagsFoundAlertDescriptionTextColorV2")) scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertDescriptionTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMismatchTagsFoundAlertDescriptionTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledTextColorV2")) scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledBackgroundColorV2") && !map.isNull("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledBackgroundColorV2")) scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledBackgroundColorV2 = map.getDouble("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledBackgroundColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonEnabledTextColorV2") && !map.isNull("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonEnabledTextColorV2")) scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonEnabledTextColorV2 = map.getDouble("idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonEnabledTextColorV2").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuccessResultsViewBackgroundColor") && !map.isNull("idenfyIdentificationSuccessResultsViewBackgroundColor")) scheme.idenfyIdentificationSuccessResultsViewBackgroundColor = map.getDouble("idenfyIdentificationSuccessResultsViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuccessResultsViewTitleTextColor") && !map.isNull("idenfyIdentificationSuccessResultsViewTitleTextColor")) scheme.idenfyIdentificationSuccessResultsViewTitleTextColor = map.getDouble("idenfyIdentificationSuccessResultsViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuccessResultsViewDescriptionTextColor") && !map.isNull("idenfyIdentificationSuccessResultsViewDescriptionTextColor")) scheme.idenfyIdentificationSuccessResultsViewDescriptionTextColor = map.getDouble("idenfyIdentificationSuccessResultsViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuccessResultsViewIdentifiedTextColor") && !map.isNull("idenfyIdentificationSuccessResultsViewIdentifiedTextColor")) scheme.idenfyIdentificationSuccessResultsViewIdentifiedTextColor = map.getDouble("idenfyIdentificationSuccessResultsViewIdentifiedTextColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuspectedResultsViewTitleColor") && !map.isNull("idenfyIdentificationSuspectedResultsViewTitleColor")) scheme.idenfyIdentificationSuspectedResultsViewTitleColor = map.getDouble("idenfyIdentificationSuspectedResultsViewTitleColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuspectedResultsViewDescriptionColor") && !map.isNull("idenfyIdentificationSuspectedResultsViewDescriptionColor")) scheme.idenfyIdentificationSuspectedResultsViewDescriptionColor = map.getDouble("idenfyIdentificationSuspectedResultsViewDescriptionColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuspectedResultsViewDescriptionEmailColor") && !map.isNull("idenfyIdentificationSuspectedResultsViewDescriptionEmailColor")) scheme.idenfyIdentificationSuspectedResultsViewDescriptionEmailColor = map.getDouble("idenfyIdentificationSuspectedResultsViewDescriptionEmailColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuspectedResultsViewContinueButtonBackgroundColor") && !map.isNull("idenfyIdentificationSuspectedResultsViewContinueButtonBackgroundColor")) scheme.idenfyIdentificationSuspectedResultsViewContinueButtonBackgroundColor = map.getDouble("idenfyIdentificationSuspectedResultsViewContinueButtonBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyIdentificationSuspectedResultsViewContinueButtonTitleColor") && !map.isNull("idenfyIdentificationSuspectedResultsViewContinueButtonTitleColor")) scheme.idenfyIdentificationSuspectedResultsViewContinueButtonTitleColor = map.getDouble("idenfyIdentificationSuspectedResultsViewContinueButtonTitleColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewBackgroundColor") && !map.isNull("idenfyLanguageSelectionViewBackgroundColor")) scheme.idenfyLanguageSelectionViewBackgroundColor = map.getDouble("idenfyLanguageSelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewTitleTextColor") && !map.isNull("idenfyLanguageSelectionViewTitleTextColor")) scheme.idenfyLanguageSelectionViewTitleTextColor = map.getDouble("idenfyLanguageSelectionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewLanguageRecyclerViewBackgroundColor") && !map.isNull("idenfyLanguageSelectionViewLanguageRecyclerViewBackgroundColor")) scheme.idenfyLanguageSelectionViewLanguageRecyclerViewBackgroundColor = map.getDouble("idenfyLanguageSelectionViewLanguageRecyclerViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewLanguageRecyclerViewBorderColor") && !map.isNull("idenfyLanguageSelectionViewLanguageRecyclerViewBorderColor")) scheme.idenfyLanguageSelectionViewLanguageRecyclerViewBorderColor = map.getDouble("idenfyLanguageSelectionViewLanguageRecyclerViewBorderColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewLanguageRecyclerViewItemBackgroundColor") && !map.isNull("idenfyLanguageSelectionViewLanguageRecyclerViewItemBackgroundColor")) scheme.idenfyLanguageSelectionViewLanguageRecyclerViewItemBackgroundColor = map.getDouble("idenfyLanguageSelectionViewLanguageRecyclerViewItemBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewLanguageRecyclerViewItemBorderColor") && !map.isNull("idenfyLanguageSelectionViewLanguageRecyclerViewItemBorderColor")) scheme.idenfyLanguageSelectionViewLanguageRecyclerViewItemBorderColor = map.getDouble("idenfyLanguageSelectionViewLanguageRecyclerViewItemBorderColor").toLong().toInt()
    if (map.hasKey("idenfyLanguageSelectionViewLanguageRecyclerViewItemTextColor") && !map.isNull("idenfyLanguageSelectionViewLanguageRecyclerViewItemTextColor")) scheme.idenfyLanguageSelectionViewLanguageRecyclerViewItemTextColor = map.getDouble("idenfyLanguageSelectionViewLanguageRecyclerViewItemTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusApprovedViewBackgroundColor") && !map.isNull("idenfyManualReviewingStatusApprovedViewBackgroundColor")) scheme.idenfyManualReviewingStatusApprovedViewBackgroundColor = map.getDouble("idenfyManualReviewingStatusApprovedViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusApprovedCommonInformationTitleTextColor") && !map.isNull("idenfyManualReviewingStatusApprovedCommonInformationTitleTextColor")) scheme.idenfyManualReviewingStatusApprovedCommonInformationTitleTextColor = map.getDouble("idenfyManualReviewingStatusApprovedCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusApprovedCommonInformationDescriptionTextColor") && !map.isNull("idenfyManualReviewingStatusApprovedCommonInformationDescriptionTextColor")) scheme.idenfyManualReviewingStatusApprovedCommonInformationDescriptionTextColor = map.getDouble("idenfyManualReviewingStatusApprovedCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusApprovedContinueButtonTextColor") && !map.isNull("idenfyManualReviewingStatusApprovedContinueButtonTextColor")) scheme.idenfyManualReviewingStatusApprovedContinueButtonTextColor = map.getDouble("idenfyManualReviewingStatusApprovedContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusFailedViewBackgroundColor") && !map.isNull("idenfyManualReviewingStatusFailedViewBackgroundColor")) scheme.idenfyManualReviewingStatusFailedViewBackgroundColor = map.getDouble("idenfyManualReviewingStatusFailedViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusFailedCommonInformationTitleTextColor") && !map.isNull("idenfyManualReviewingStatusFailedCommonInformationTitleTextColor")) scheme.idenfyManualReviewingStatusFailedCommonInformationTitleTextColor = map.getDouble("idenfyManualReviewingStatusFailedCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusFailedCommonInformationDescriptionTextColor") && !map.isNull("idenfyManualReviewingStatusFailedCommonInformationDescriptionTextColor")) scheme.idenfyManualReviewingStatusFailedCommonInformationDescriptionTextColor = map.getDouble("idenfyManualReviewingStatusFailedCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusFailedCommonInformationDescriptionSupportEmailTextColor") && !map.isNull("idenfyManualReviewingStatusFailedCommonInformationDescriptionSupportEmailTextColor")) scheme.idenfyManualReviewingStatusFailedCommonInformationDescriptionSupportEmailTextColor = map.getDouble("idenfyManualReviewingStatusFailedCommonInformationDescriptionSupportEmailTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusFailedContinueButtonTextColor") && !map.isNull("idenfyManualReviewingStatusFailedContinueButtonTextColor")) scheme.idenfyManualReviewingStatusFailedContinueButtonTextColor = map.getDouble("idenfyManualReviewingStatusFailedContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingViewBackgroundColor") && !map.isNull("idenfyManualReviewingStatusWaitingViewBackgroundColor")) scheme.idenfyManualReviewingStatusWaitingViewBackgroundColor = map.getDouble("idenfyManualReviewingStatusWaitingViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonInformationTitleTextColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonInformationTitleTextColor")) scheme.idenfyManualReviewingStatusWaitingCommonInformationTitleTextColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonInformationDescriptionTextColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonInformationDescriptionTextColor")) scheme.idenfyManualReviewingStatusWaitingCommonInformationDescriptionTextColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedBackgroundColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedBackgroundColor")) scheme.idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedBackgroundColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTitleColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTitleColor")) scheme.idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTitleColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTitleColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTickImageTintColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTickImageTintColor")) scheme.idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTickImageTintColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonReviewBoxFinishedTickImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingBackgroundColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingBackgroundColor")) scheme.idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingBackgroundColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingTitleColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingTitleColor")) scheme.idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingTitleColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingTitleColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingSpinnerColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingSpinnerColor")) scheme.idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingSpinnerColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonReviewBoxWaitingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonWaitingDurationTitleColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonWaitingDurationTitleColor")) scheme.idenfyManualReviewingStatusWaitingCommonWaitingDurationTitleColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonWaitingDurationTitleColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonWaitingTimerBoxBackgroundColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonWaitingTimerBoxBackgroundColor")) scheme.idenfyManualReviewingStatusWaitingCommonWaitingTimerBoxBackgroundColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonWaitingTimerBoxBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonWaitingTimerImageTintColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonWaitingTimerImageTintColor")) scheme.idenfyManualReviewingStatusWaitingCommonWaitingTimerImageTintColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonWaitingTimerImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingCommonWaitingTimerTitleColor") && !map.isNull("idenfyManualReviewingStatusWaitingCommonWaitingTimerTitleColor")) scheme.idenfyManualReviewingStatusWaitingCommonWaitingTimerTitleColor = map.getDouble("idenfyManualReviewingStatusWaitingCommonWaitingTimerTitleColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingBackToAccountButtonBackgroundColor") && !map.isNull("idenfyManualReviewingStatusWaitingBackToAccountButtonBackgroundColor")) scheme.idenfyManualReviewingStatusWaitingBackToAccountButtonBackgroundColor = map.getDouble("idenfyManualReviewingStatusWaitingBackToAccountButtonBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyManualReviewingStatusWaitingBackToAccountButtonTextColor") && !map.isNull("idenfyManualReviewingStatusWaitingBackToAccountButtonTextColor")) scheme.idenfyManualReviewingStatusWaitingBackToAccountButtonTextColor = map.getDouble("idenfyManualReviewingStatusWaitingBackToAccountButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingTimeOutViewBackgroundColor") && !map.isNull("idenfyNFCReadingTimeOutViewBackgroundColor")) scheme.idenfyNFCReadingTimeOutViewBackgroundColor = map.getDouble("idenfyNFCReadingTimeOutViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingTimeOutCommonInformationTitleTextColor") && !map.isNull("idenfyNFCReadingTimeOutCommonInformationTitleTextColor")) scheme.idenfyNFCReadingTimeOutCommonInformationTitleTextColor = map.getDouble("idenfyNFCReadingTimeOutCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingTimeOutCommonInformationDescriptionTextColor") && !map.isNull("idenfyNFCReadingTimeOutCommonInformationDescriptionTextColor")) scheme.idenfyNFCReadingTimeOutCommonInformationDescriptionTextColor = map.getDouble("idenfyNFCReadingTimeOutCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingTimeOutContinueButtonTextColor") && !map.isNull("idenfyNFCReadingTimeOutContinueButtonTextColor")) scheme.idenfyNFCReadingTimeOutContinueButtonTextColor = map.getDouble("idenfyNFCReadingTimeOutContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingViewBackgroundColor") && !map.isNull("idenfyNFCReadingViewBackgroundColor")) scheme.idenfyNFCReadingViewBackgroundColor = map.getDouble("idenfyNFCReadingViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingCommonInformationTitleTextColor") && !map.isNull("idenfyNFCReadingCommonInformationTitleTextColor")) scheme.idenfyNFCReadingCommonInformationTitleTextColor = map.getDouble("idenfyNFCReadingCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCReadingCommonInformationDescriptionTextColor") && !map.isNull("idenfyNFCReadingCommonInformationDescriptionTextColor")) scheme.idenfyNFCReadingCommonInformationDescriptionTextColor = map.getDouble("idenfyNFCReadingCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCRequiredViewBackgroundColor") && !map.isNull("idenfyNFCRequiredViewBackgroundColor")) scheme.idenfyNFCRequiredViewBackgroundColor = map.getDouble("idenfyNFCRequiredViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyNFCRequiredCommonInformationTitleTextColor") && !map.isNull("idenfyNFCRequiredCommonInformationTitleTextColor")) scheme.idenfyNFCRequiredCommonInformationTitleTextColor = map.getDouble("idenfyNFCRequiredCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCRequiredCommonInformationDescriptionTextColor") && !map.isNull("idenfyNFCRequiredCommonInformationDescriptionTextColor")) scheme.idenfyNFCRequiredCommonInformationDescriptionTextColor = map.getDouble("idenfyNFCRequiredCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyNFCRequiredContinueButtonTextColor") && !map.isNull("idenfyNFCRequiredContinueButtonTextColor")) scheme.idenfyNFCRequiredContinueButtonTextColor = map.getDouble("idenfyNFCRequiredContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewBackgroundColor") && !map.isNull("idenfyQuestionnaireViewBackgroundColor")) scheme.idenfyQuestionnaireViewBackgroundColor = map.getDouble("idenfyQuestionnaireViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewTitleTextColor") && !map.isNull("idenfyQuestionnaireViewTitleTextColor")) scheme.idenfyQuestionnaireViewTitleTextColor = map.getDouble("idenfyQuestionnaireViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewDescriptionTextColor") && !map.isNull("idenfyQuestionnaireViewDescriptionTextColor")) scheme.idenfyQuestionnaireViewDescriptionTextColor = map.getDouble("idenfyQuestionnaireViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewSectionTitleTextColor") && !map.isNull("idenfyQuestionnaireViewSectionTitleTextColor")) scheme.idenfyQuestionnaireViewSectionTitleTextColor = map.getDouble("idenfyQuestionnaireViewSectionTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewSectionDescriptionTextColor") && !map.isNull("idenfyQuestionnaireViewSectionDescriptionTextColor")) scheme.idenfyQuestionnaireViewSectionDescriptionTextColor = map.getDouble("idenfyQuestionnaireViewSectionDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyQuestionnaireViewContinueButtonDisabledBackgroundColor")) scheme.idenfyQuestionnaireViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyQuestionnaireViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewContinueButtonDisabledTextColor") && !map.isNull("idenfyQuestionnaireViewContinueButtonDisabledTextColor")) scheme.idenfyQuestionnaireViewContinueButtonDisabledTextColor = map.getDouble("idenfyQuestionnaireViewContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewContinueButtonEnabledTextColor") && !map.isNull("idenfyQuestionnaireViewContinueButtonEnabledTextColor")) scheme.idenfyQuestionnaireViewContinueButtonEnabledTextColor = map.getDouble("idenfyQuestionnaireViewContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewLoadingSpinnerTintColor") && !map.isNull("idenfyQuestionnaireViewLoadingSpinnerTintColor")) scheme.idenfyQuestionnaireViewLoadingSpinnerTintColor = map.getDouble("idenfyQuestionnaireViewLoadingSpinnerTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewQuestionItemTitleTextColor") && !map.isNull("idenfyQuestionnaireViewQuestionItemTitleTextColor")) scheme.idenfyQuestionnaireViewQuestionItemTitleTextColor = map.getDouble("idenfyQuestionnaireViewQuestionItemTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewQuestionItemDescriptionTextColor") && !map.isNull("idenfyQuestionnaireViewQuestionItemDescriptionTextColor")) scheme.idenfyQuestionnaireViewQuestionItemDescriptionTextColor = map.getDouble("idenfyQuestionnaireViewQuestionItemDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewTextQuestionItemEditTextTitleColor") && !map.isNull("idenfyQuestionnaireViewTextQuestionItemEditTextTitleColor")) scheme.idenfyQuestionnaireViewTextQuestionItemEditTextTitleColor = map.getDouble("idenfyQuestionnaireViewTextQuestionItemEditTextTitleColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewTextQuestionItemEditTextHintColor") && !map.isNull("idenfyQuestionnaireViewTextQuestionItemEditTextHintColor")) scheme.idenfyQuestionnaireViewTextQuestionItemEditTextHintColor = map.getDouble("idenfyQuestionnaireViewTextQuestionItemEditTextHintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewTextQuestionItemEditTextHighlightedBorderColor") && !map.isNull("idenfyQuestionnaireViewTextQuestionItemEditTextHighlightedBorderColor")) scheme.idenfyQuestionnaireViewTextQuestionItemEditTextHighlightedBorderColor = map.getDouble("idenfyQuestionnaireViewTextQuestionItemEditTextHighlightedBorderColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewTextQuestionItemEditTextBackgroundColor") && !map.isNull("idenfyQuestionnaireViewTextQuestionItemEditTextBackgroundColor")) scheme.idenfyQuestionnaireViewTextQuestionItemEditTextBackgroundColor = map.getDouble("idenfyQuestionnaireViewTextQuestionItemEditTextBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewTextQuestionItemEditTextBorderColor") && !map.isNull("idenfyQuestionnaireViewTextQuestionItemEditTextBorderColor")) scheme.idenfyQuestionnaireViewTextQuestionItemEditTextBorderColor = map.getDouble("idenfyQuestionnaireViewTextQuestionItemEditTextBorderColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxColor") && !map.isNull("idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxColor")) scheme.idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxColor = map.getDouble("idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxDescriptionColor") && !map.isNull("idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxDescriptionColor")) scheme.idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxDescriptionColor = map.getDouble("idenfyQuestionnaireViewCheckBoxQuestionItemCheckBoxDescriptionColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewCountryQuestionTrailingIconTintColor") && !map.isNull("idenfyQuestionnaireViewCountryQuestionTrailingIconTintColor")) scheme.idenfyQuestionnaireViewCountryQuestionTrailingIconTintColor = map.getDouble("idenfyQuestionnaireViewCountryQuestionTrailingIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewDateQuestionTrailingIconTintColor") && !map.isNull("idenfyQuestionnaireViewDateQuestionTrailingIconTintColor")) scheme.idenfyQuestionnaireViewDateQuestionTrailingIconTintColor = map.getDouble("idenfyQuestionnaireViewDateQuestionTrailingIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewFileQuestionUploadIconTintColor") && !map.isNull("idenfyQuestionnaireViewFileQuestionUploadIconTintColor")) scheme.idenfyQuestionnaireViewFileQuestionUploadIconTintColor = map.getDouble("idenfyQuestionnaireViewFileQuestionUploadIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewFileQuestionCancelIconTintColor") && !map.isNull("idenfyQuestionnaireViewFileQuestionCancelIconTintColor")) scheme.idenfyQuestionnaireViewFileQuestionCancelIconTintColor = map.getDouble("idenfyQuestionnaireViewFileQuestionCancelIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewFileQuestionFilePickerPlaceHolderTextColor") && !map.isNull("idenfyQuestionnaireViewFileQuestionFilePickerPlaceHolderTextColor")) scheme.idenfyQuestionnaireViewFileQuestionFilePickerPlaceHolderTextColor = map.getDouble("idenfyQuestionnaireViewFileQuestionFilePickerPlaceHolderTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewImageQuestionUploadIconTintColor") && !map.isNull("idenfyQuestionnaireViewImageQuestionUploadIconTintColor")) scheme.idenfyQuestionnaireViewImageQuestionUploadIconTintColor = map.getDouble("idenfyQuestionnaireViewImageQuestionUploadIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewImageQuestionCancelIconTintColor") && !map.isNull("idenfyQuestionnaireViewImageQuestionCancelIconTintColor")) scheme.idenfyQuestionnaireViewImageQuestionCancelIconTintColor = map.getDouble("idenfyQuestionnaireViewImageQuestionCancelIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewImageQuestionImagePickerPlaceHolderTextColor") && !map.isNull("idenfyQuestionnaireViewImageQuestionImagePickerPlaceHolderTextColor")) scheme.idenfyQuestionnaireViewImageQuestionImagePickerPlaceHolderTextColor = map.getDouble("idenfyQuestionnaireViewImageQuestionImagePickerPlaceHolderTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewPasswordQuestionTrailingIconTintColor") && !map.isNull("idenfyQuestionnaireViewPasswordQuestionTrailingIconTintColor")) scheme.idenfyQuestionnaireViewPasswordQuestionTrailingIconTintColor = map.getDouble("idenfyQuestionnaireViewPasswordQuestionTrailingIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewRadioQuestionRadioButtonTintColor") && !map.isNull("idenfyQuestionnaireViewRadioQuestionRadioButtonTintColor")) scheme.idenfyQuestionnaireViewRadioQuestionRadioButtonTintColor = map.getDouble("idenfyQuestionnaireViewRadioQuestionRadioButtonTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewRadioQuestionRadioButtonBackgroundColor") && !map.isNull("idenfyQuestionnaireViewRadioQuestionRadioButtonBackgroundColor")) scheme.idenfyQuestionnaireViewRadioQuestionRadioButtonBackgroundColor = map.getDouble("idenfyQuestionnaireViewRadioQuestionRadioButtonBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewRadioQuestionRadioButtonTextColor") && !map.isNull("idenfyQuestionnaireViewRadioQuestionRadioButtonTextColor")) scheme.idenfyQuestionnaireViewRadioQuestionRadioButtonTextColor = map.getDouble("idenfyQuestionnaireViewRadioQuestionRadioButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTintColor") && !map.isNull("idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTintColor")) scheme.idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTintColor = map.getDouble("idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTintColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTextColor") && !map.isNull("idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTextColor")) scheme.idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTextColor = map.getDouble("idenfyQuestionnaireViewSelectMultiQuestionCheckBoxTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewInputFieldErrorMessageTextColor") && !map.isNull("idenfyQuestionnaireViewInputFieldErrorMessageTextColor")) scheme.idenfyQuestionnaireViewInputFieldErrorMessageTextColor = map.getDouble("idenfyQuestionnaireViewInputFieldErrorMessageTextColor").toLong().toInt()
    if (map.hasKey("idenfyQuestionnaireViewCountryMultiQuestionCountryPickerPlaceHolderTextColor") && !map.isNull("idenfyQuestionnaireViewCountryMultiQuestionCountryPickerPlaceHolderTextColor")) scheme.idenfyQuestionnaireViewCountryMultiQuestionCountryPickerPlaceHolderTextColor = map.getDouble("idenfyQuestionnaireViewCountryMultiQuestionCountryPickerPlaceHolderTextColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewBackgroundColor") && !map.isNull("idenfyUploadPhotoViewBackgroundColor")) scheme.idenfyUploadPhotoViewBackgroundColor = map.getDouble("idenfyUploadPhotoViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewTitleTextColor") && !map.isNull("idenfyUploadPhotoViewTitleTextColor")) scheme.idenfyUploadPhotoViewTitleTextColor = map.getDouble("idenfyUploadPhotoViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewDescriptionTextColor") && !map.isNull("idenfyUploadPhotoViewDescriptionTextColor")) scheme.idenfyUploadPhotoViewDescriptionTextColor = map.getDouble("idenfyUploadPhotoViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewCroppingBorderColor") && !map.isNull("idenfyUploadPhotoViewCroppingBorderColor")) scheme.idenfyUploadPhotoViewCroppingBorderColor = map.getDouble("idenfyUploadPhotoViewCroppingBorderColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewCroppingBackgroundColor") && !map.isNull("idenfyUploadPhotoViewCroppingBackgroundColor")) scheme.idenfyUploadPhotoViewCroppingBackgroundColor = map.getDouble("idenfyUploadPhotoViewCroppingBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewCroppingPhotoLoadingSpinnerColor") && !map.isNull("idenfyUploadPhotoViewCroppingPhotoLoadingSpinnerColor")) scheme.idenfyUploadPhotoViewCroppingPhotoLoadingSpinnerColor = map.getDouble("idenfyUploadPhotoViewCroppingPhotoLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewChooseAnotherPhotoButtonTextColor") && !map.isNull("idenfyUploadPhotoViewChooseAnotherPhotoButtonTextColor")) scheme.idenfyUploadPhotoViewChooseAnotherPhotoButtonTextColor = map.getDouble("idenfyUploadPhotoViewChooseAnotherPhotoButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyUploadPhotoViewContinuePhotoButtonTextColor") && !map.isNull("idenfyUploadPhotoViewContinuePhotoButtonTextColor")) scheme.idenfyUploadPhotoViewContinuePhotoButtonTextColor = map.getDouble("idenfyUploadPhotoViewContinuePhotoButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewBackgroundColor") && !map.isNull("idenfyBankVerificationViewBackgroundColor")) scheme.idenfyBankVerificationViewBackgroundColor = map.getDouble("idenfyBankVerificationViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationCommonInformationTitleTextColor") && !map.isNull("idenfyBankVerificationCommonInformationTitleTextColor")) scheme.idenfyBankVerificationCommonInformationTitleTextColor = map.getDouble("idenfyBankVerificationCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationCommonInformationDescriptionTextColor") && !map.isNull("idenfyBankVerificationCommonInformationDescriptionTextColor")) scheme.idenfyBankVerificationCommonInformationDescriptionTextColor = map.getDouble("idenfyBankVerificationCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewItemSelectionBorderColor") && !map.isNull("idenfyBankVerificationViewItemSelectionBorderColor")) scheme.idenfyBankVerificationViewItemSelectionBorderColor = map.getDouble("idenfyBankVerificationViewItemSelectionBorderColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewItemSelectionBackgroundColor") && !map.isNull("idenfyBankVerificationViewItemSelectionBackgroundColor")) scheme.idenfyBankVerificationViewItemSelectionBackgroundColor = map.getDouble("idenfyBankVerificationViewItemSelectionBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewItemSelectionTextColor") && !map.isNull("idenfyBankVerificationViewItemSelectionTextColor")) scheme.idenfyBankVerificationViewItemSelectionTextColor = map.getDouble("idenfyBankVerificationViewItemSelectionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewItemSelectionTrailingIconTintColor") && !map.isNull("idenfyBankVerificationViewItemSelectionTrailingIconTintColor")) scheme.idenfyBankVerificationViewItemSelectionTrailingIconTintColor = map.getDouble("idenfyBankVerificationViewItemSelectionTrailingIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewCheckBoxColor") && !map.isNull("idenfyBankVerificationViewCheckBoxColor")) scheme.idenfyBankVerificationViewCheckBoxColor = map.getDouble("idenfyBankVerificationViewCheckBoxColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewCheckBoxDescriptionColor") && !map.isNull("idenfyBankVerificationViewCheckBoxDescriptionColor")) scheme.idenfyBankVerificationViewCheckBoxDescriptionColor = map.getDouble("idenfyBankVerificationViewCheckBoxDescriptionColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewCheckBoxInformationTrailingIconTintColor") && !map.isNull("idenfyBankVerificationViewCheckBoxInformationTrailingIconTintColor")) scheme.idenfyBankVerificationViewCheckBoxInformationTrailingIconTintColor = map.getDouble("idenfyBankVerificationViewCheckBoxInformationTrailingIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationContinueButtonTextColor") && !map.isNull("idenfyBankVerificationContinueButtonTextColor")) scheme.idenfyBankVerificationContinueButtonTextColor = map.getDouble("idenfyBankVerificationContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationContinueButtonDisabledTextColor") && !map.isNull("idenfyBankVerificationContinueButtonDisabledTextColor")) scheme.idenfyBankVerificationContinueButtonDisabledTextColor = map.getDouble("idenfyBankVerificationContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyBankVerificationViewContinueButtonDisabledBackgroundColor")) scheme.idenfyBankVerificationViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyBankVerificationViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationContinueButtonEnabledTextColor") && !map.isNull("idenfyBankVerificationContinueButtonEnabledTextColor")) scheme.idenfyBankVerificationContinueButtonEnabledTextColor = map.getDouble("idenfyBankVerificationContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewSuccessStatusContainerBackgroundColor") && !map.isNull("idenfyBankVerificationViewSuccessStatusContainerBackgroundColor")) scheme.idenfyBankVerificationViewSuccessStatusContainerBackgroundColor = map.getDouble("idenfyBankVerificationViewSuccessStatusContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewSuccessStatusContainerBorderColor") && !map.isNull("idenfyBankVerificationViewSuccessStatusContainerBorderColor")) scheme.idenfyBankVerificationViewSuccessStatusContainerBorderColor = map.getDouble("idenfyBankVerificationViewSuccessStatusContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewFailedStatusContainerBackgroundColor") && !map.isNull("idenfyBankVerificationViewFailedStatusContainerBackgroundColor")) scheme.idenfyBankVerificationViewFailedStatusContainerBackgroundColor = map.getDouble("idenfyBankVerificationViewFailedStatusContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewFailedStatusContainerBorderColor") && !map.isNull("idenfyBankVerificationViewFailedStatusContainerBorderColor")) scheme.idenfyBankVerificationViewFailedStatusContainerBorderColor = map.getDouble("idenfyBankVerificationViewFailedStatusContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewSuccessStatusDescriptionIconTintColor") && !map.isNull("idenfyBankVerificationViewSuccessStatusDescriptionIconTintColor")) scheme.idenfyBankVerificationViewSuccessStatusDescriptionIconTintColor = map.getDouble("idenfyBankVerificationViewSuccessStatusDescriptionIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewBanksRecyclerViewItemBorderColor") && !map.isNull("idenfyBankVerificationViewBanksRecyclerViewItemBorderColor")) scheme.idenfyBankVerificationViewBanksRecyclerViewItemBorderColor = map.getDouble("idenfyBankVerificationViewBanksRecyclerViewItemBorderColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewBanksRecyclerViewItemBackgroundColor") && !map.isNull("idenfyBankVerificationViewBanksRecyclerViewItemBackgroundColor")) scheme.idenfyBankVerificationViewBanksRecyclerViewItemBackgroundColor = map.getDouble("idenfyBankVerificationViewBanksRecyclerViewItemBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewBankRecyclerViewItemTextColor") && !map.isNull("idenfyBankVerificationViewBankRecyclerViewItemTextColor")) scheme.idenfyBankVerificationViewBankRecyclerViewItemTextColor = map.getDouble("idenfyBankVerificationViewBankRecyclerViewItemTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankVerificationViewLoadingSpinnerTintColor") && !map.isNull("idenfyBankVerificationViewLoadingSpinnerTintColor")) scheme.idenfyBankVerificationViewLoadingSpinnerTintColor = map.getDouble("idenfyBankVerificationViewLoadingSpinnerTintColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPermissionViewBackgroundColor") && !map.isNull("idenfyCameraPermissionViewBackgroundColor")) scheme.idenfyCameraPermissionViewBackgroundColor = map.getDouble("idenfyCameraPermissionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPermissionViewTitleTextColor") && !map.isNull("idenfyCameraPermissionViewTitleTextColor")) scheme.idenfyCameraPermissionViewTitleTextColor = map.getDouble("idenfyCameraPermissionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPermissionViewDescriptionTextColor") && !map.isNull("idenfyCameraPermissionViewDescriptionTextColor")) scheme.idenfyCameraPermissionViewDescriptionTextColor = map.getDouble("idenfyCameraPermissionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPermissionViewGuidanceDescriptionTextColor") && !map.isNull("idenfyCameraPermissionViewGuidanceDescriptionTextColor")) scheme.idenfyCameraPermissionViewGuidanceDescriptionTextColor = map.getDouble("idenfyCameraPermissionViewGuidanceDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyCameraPermissionViewGoToSettingsButtonTextColor") && !map.isNull("idenfyCameraPermissionViewGoToSettingsButtonTextColor")) scheme.idenfyCameraPermissionViewGoToSettingsButtonTextColor = map.getDouble("idenfyCameraPermissionViewGoToSettingsButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyCameraOnBoardingViewBackgroundColor") && !map.isNull("idenfyCameraOnBoardingViewBackgroundColor")) scheme.idenfyCameraOnBoardingViewBackgroundColor = map.getDouble("idenfyCameraOnBoardingViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCameraOnBoardingViewLoadingSpinnerColor") && !map.isNull("idenfyCameraOnBoardingViewLoadingSpinnerColor")) scheme.idenfyCameraOnBoardingViewLoadingSpinnerColor = map.getDouble("idenfyCameraOnBoardingViewLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewTitleColor") && !map.isNull("idenfyCameraStaticOnBoardingViewTitleColor")) scheme.idenfyCameraStaticOnBoardingViewTitleColor = map.getDouble("idenfyCameraStaticOnBoardingViewTitleColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewDescriptionColor") && !map.isNull("idenfyCameraStaticOnBoardingViewDescriptionColor")) scheme.idenfyCameraStaticOnBoardingViewDescriptionColor = map.getDouble("idenfyCameraStaticOnBoardingViewDescriptionColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewProgressBarBackgroundColor") && !map.isNull("idenfyCameraStaticOnBoardingViewProgressBarBackgroundColor")) scheme.idenfyCameraStaticOnBoardingViewProgressBarBackgroundColor = map.getDouble("idenfyCameraStaticOnBoardingViewProgressBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewProgressBarForegroundColor") && !map.isNull("idenfyCameraStaticOnBoardingViewProgressBarForegroundColor")) scheme.idenfyCameraStaticOnBoardingViewProgressBarForegroundColor = map.getDouble("idenfyCameraStaticOnBoardingViewProgressBarForegroundColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewVideoDescriptionsCircleImageTintColor") && !map.isNull("idenfyCameraStaticOnBoardingViewVideoDescriptionsCircleImageTintColor")) scheme.idenfyCameraStaticOnBoardingViewVideoDescriptionsCircleImageTintColor = map.getDouble("idenfyCameraStaticOnBoardingViewVideoDescriptionsCircleImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewVideoDescriptionsTextColor") && !map.isNull("idenfyCameraStaticOnBoardingViewVideoDescriptionsTextColor")) scheme.idenfyCameraStaticOnBoardingViewVideoDescriptionsTextColor = map.getDouble("idenfyCameraStaticOnBoardingViewVideoDescriptionsTextColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewVideoDescriptionsDescTextColor") && !map.isNull("idenfyCameraStaticOnBoardingViewVideoDescriptionsDescTextColor")) scheme.idenfyCameraStaticOnBoardingViewVideoDescriptionsDescTextColor = map.getDouble("idenfyCameraStaticOnBoardingViewVideoDescriptionsDescTextColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewEnabledButtonTitleColor") && !map.isNull("idenfyCameraStaticOnBoardingViewEnabledButtonTitleColor")) scheme.idenfyCameraStaticOnBoardingViewEnabledButtonTitleColor = map.getDouble("idenfyCameraStaticOnBoardingViewEnabledButtonTitleColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewDisabledButtonBackgroundColor") && !map.isNull("idenfyCameraStaticOnBoardingViewDisabledButtonBackgroundColor")) scheme.idenfyCameraStaticOnBoardingViewDisabledButtonBackgroundColor = map.getDouble("idenfyCameraStaticOnBoardingViewDisabledButtonBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewDisabledButtonTitleColor") && !map.isNull("idenfyCameraStaticOnBoardingViewDisabledButtonTitleColor")) scheme.idenfyCameraStaticOnBoardingViewDisabledButtonTitleColor = map.getDouble("idenfyCameraStaticOnBoardingViewDisabledButtonTitleColor").toLong().toInt()
    if (map.hasKey("idenfyCameraStaticOnBoardingViewLoadingSpinnerColor") && !map.isNull("idenfyCameraStaticOnBoardingViewLoadingSpinnerColor")) scheme.idenfyCameraStaticOnBoardingViewLoadingSpinnerColor = map.getDouble("idenfyCameraStaticOnBoardingViewLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewBackgroundColor") && !map.isNull("idenfyCountrySelectionViewBackgroundColor")) scheme.idenfyCountrySelectionViewBackgroundColor = map.getDouble("idenfyCountrySelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewTitleTextColor") && !map.isNull("idenfyCountrySelectionViewTitleTextColor")) scheme.idenfyCountrySelectionViewTitleTextColor = map.getDouble("idenfyCountrySelectionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewDescriptionTextColor") && !map.isNull("idenfyCountrySelectionViewDescriptionTextColor")) scheme.idenfyCountrySelectionViewDescriptionTextColor = map.getDouble("idenfyCountrySelectionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountrySearchBarBackgroundColor") && !map.isNull("idenfyCountrySelectionViewCountrySearchBarBackgroundColor")) scheme.idenfyCountrySelectionViewCountrySearchBarBackgroundColor = map.getDouble("idenfyCountrySelectionViewCountrySearchBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountrySearchBarHighlightedTextColor") && !map.isNull("idenfyCountrySelectionViewCountrySearchBarHighlightedTextColor")) scheme.idenfyCountrySelectionViewCountrySearchBarHighlightedTextColor = map.getDouble("idenfyCountrySelectionViewCountrySearchBarHighlightedTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountrySearchBarTextColor") && !map.isNull("idenfyCountrySelectionViewCountrySearchBarTextColor")) scheme.idenfyCountrySelectionViewCountrySearchBarTextColor = map.getDouble("idenfyCountrySelectionViewCountrySearchBarTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewBackgroundColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewBackgroundColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewBackgroundColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewBorderColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewBorderColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewBorderColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewBorderColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewItemBackgroundColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewItemBackgroundColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewItemBackgroundColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewItemBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewItemBorderColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewItemBorderColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewItemBorderColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewItemBorderColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewItemTextColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewItemTextColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewItemTextColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewItemTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedTextColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedTextColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedTextColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedBackgroundColor") && !map.isNull("idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedBackgroundColor")) scheme.idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedBackgroundColor = map.getDouble("idenfyCountrySelectionViewCountryRecyclerViewItemHighlightedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountryViewSelectionCountrySearchBarBorderColor") && !map.isNull("idenfyCountryViewSelectionCountrySearchBarBorderColor")) scheme.idenfyCountryViewSelectionCountrySearchBarBorderColor = map.getDouble("idenfyCountryViewSelectionCountrySearchBarBorderColor").toLong().toInt()
    if (map.hasKey("idenfyCountrySelectionViewPredefinedCountryContinueButtonTextColor") && !map.isNull("idenfyCountrySelectionViewPredefinedCountryContinueButtonTextColor")) scheme.idenfyCountrySelectionViewPredefinedCountryContinueButtonTextColor = map.getDouble("idenfyCountrySelectionViewPredefinedCountryContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewBackgroundColor") && !map.isNull("idenfyDocumentPhotoResultViewBackgroundColor")) scheme.idenfyDocumentPhotoResultViewBackgroundColor = map.getDouble("idenfyDocumentPhotoResultViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewTitleTextColor") && !map.isNull("idenfyDocumentPhotoResultViewTitleTextColor")) scheme.idenfyDocumentPhotoResultViewTitleTextColor = map.getDouble("idenfyDocumentPhotoResultViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewDescriptionTextColor") && !map.isNull("idenfyDocumentPhotoResultViewDescriptionTextColor")) scheme.idenfyDocumentPhotoResultViewDescriptionTextColor = map.getDouble("idenfyDocumentPhotoResultViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewRetakePhotoButtonTextColor") && !map.isNull("idenfyDocumentPhotoResultViewRetakePhotoButtonTextColor")) scheme.idenfyDocumentPhotoResultViewRetakePhotoButtonTextColor = map.getDouble("idenfyDocumentPhotoResultViewRetakePhotoButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewNextButtonTextColor") && !map.isNull("idenfyDocumentPhotoResultViewNextButtonTextColor")) scheme.idenfyDocumentPhotoResultViewNextButtonTextColor = map.getDouble("idenfyDocumentPhotoResultViewNextButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewPhotoLoadingSpinnerColor") && !map.isNull("idenfyDocumentPhotoResultViewPhotoLoadingSpinnerColor")) scheme.idenfyDocumentPhotoResultViewPhotoLoadingSpinnerColor = map.getDouble("idenfyDocumentPhotoResultViewPhotoLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewPhotoBorderColor") && !map.isNull("idenfyDocumentPhotoResultViewPhotoBorderColor")) scheme.idenfyDocumentPhotoResultViewPhotoBorderColor = map.getDouble("idenfyDocumentPhotoResultViewPhotoBorderColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewBlurGlareWarningCardImageColor") && !map.isNull("idenfyDocumentPhotoResultViewBlurGlareWarningCardImageColor")) scheme.idenfyDocumentPhotoResultViewBlurGlareWarningCardImageColor = map.getDouble("idenfyDocumentPhotoResultViewBlurGlareWarningCardImageColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewBlurGlareWarningCardTitleColor") && !map.isNull("idenfyDocumentPhotoResultViewBlurGlareWarningCardTitleColor")) scheme.idenfyDocumentPhotoResultViewBlurGlareWarningCardTitleColor = map.getDouble("idenfyDocumentPhotoResultViewBlurGlareWarningCardTitleColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentPhotoResultViewBlurGlareWarningCardBackgroundColor") && !map.isNull("idenfyDocumentPhotoResultViewBlurGlareWarningCardBackgroundColor")) scheme.idenfyDocumentPhotoResultViewBlurGlareWarningCardBackgroundColor = map.getDouble("idenfyDocumentPhotoResultViewBlurGlareWarningCardBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationViewBackgroundColor")) scheme.idenfyEmailSMSVerificationViewBackgroundColor = map.getDouble("idenfyEmailSMSVerificationViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCommonInformationTitleTextColor") && !map.isNull("idenfyEmailSMSVerificationCommonInformationTitleTextColor")) scheme.idenfyEmailSMSVerificationCommonInformationTitleTextColor = map.getDouble("idenfyEmailSMSVerificationCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCommonInformationDescriptionTextColor") && !map.isNull("idenfyEmailSMSVerificationCommonInformationDescriptionTextColor")) scheme.idenfyEmailSMSVerificationCommonInformationDescriptionTextColor = map.getDouble("idenfyEmailSMSVerificationCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationPinCodeTextColor") && !map.isNull("idenfyEmailSMSVerificationPinCodeTextColor")) scheme.idenfyEmailSMSVerificationPinCodeTextColor = map.getDouble("idenfyEmailSMSVerificationPinCodeTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCodeInputRetryContainerBorderColor") && !map.isNull("idenfyEmailSMSVerificationCodeInputRetryContainerBorderColor")) scheme.idenfyEmailSMSVerificationCodeInputRetryContainerBorderColor = map.getDouble("idenfyEmailSMSVerificationCodeInputRetryContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCodeInputRetryContainerBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationCodeInputRetryContainerBackgroundColor")) scheme.idenfyEmailSMSVerificationCodeInputRetryContainerBackgroundColor = map.getDouble("idenfyEmailSMSVerificationCodeInputRetryContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCodeInputFailedContainerBorderColor") && !map.isNull("idenfyEmailSMSVerificationCodeInputFailedContainerBorderColor")) scheme.idenfyEmailSMSVerificationCodeInputFailedContainerBorderColor = map.getDouble("idenfyEmailSMSVerificationCodeInputFailedContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCodeInputFailedContainerBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationCodeInputFailedContainerBackgroundColor")) scheme.idenfyEmailSMSVerificationCodeInputFailedContainerBackgroundColor = map.getDouble("idenfyEmailSMSVerificationCodeInputFailedContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCodeInputSuccessContainerBorderColor") && !map.isNull("idenfyEmailSMSVerificationCodeInputSuccessContainerBorderColor")) scheme.idenfyEmailSMSVerificationCodeInputSuccessContainerBorderColor = map.getDouble("idenfyEmailSMSVerificationCodeInputSuccessContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationCodeInputSuccessContainerBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationCodeInputSuccessContainerBackgroundColor")) scheme.idenfyEmailSMSVerificationCodeInputSuccessContainerBackgroundColor = map.getDouble("idenfyEmailSMSVerificationCodeInputSuccessContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewCodeStatusTitleTextColor") && !map.isNull("idenfyEmailSMSVerificationViewCodeStatusTitleTextColor")) scheme.idenfyEmailSMSVerificationViewCodeStatusTitleTextColor = map.getDouble("idenfyEmailSMSVerificationViewCodeStatusTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewCodeFailedStatusImageTintColor") && !map.isNull("idenfyEmailSMSVerificationViewCodeFailedStatusImageTintColor")) scheme.idenfyEmailSMSVerificationViewCodeFailedStatusImageTintColor = map.getDouble("idenfyEmailSMSVerificationViewCodeFailedStatusImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewCodeSuccessStatusImageTintColor") && !map.isNull("idenfyEmailSMSVerificationViewCodeSuccessStatusImageTintColor")) scheme.idenfyEmailSMSVerificationViewCodeSuccessStatusImageTintColor = map.getDouble("idenfyEmailSMSVerificationViewCodeSuccessStatusImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewCodeExpirationTitleTextColor") && !map.isNull("idenfyEmailSMSVerificationViewCodeExpirationTitleTextColor")) scheme.idenfyEmailSMSVerificationViewCodeExpirationTitleTextColor = map.getDouble("idenfyEmailSMSVerificationViewCodeExpirationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewResendCodeTitleTextColor") && !map.isNull("idenfyEmailSMSVerificationViewResendCodeTitleTextColor")) scheme.idenfyEmailSMSVerificationViewResendCodeTitleTextColor = map.getDouble("idenfyEmailSMSVerificationViewResendCodeTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewResendCodeTitleDisabledTextColor") && !map.isNull("idenfyEmailSMSVerificationViewResendCodeTitleDisabledTextColor")) scheme.idenfyEmailSMSVerificationViewResendCodeTitleDisabledTextColor = map.getDouble("idenfyEmailSMSVerificationViewResendCodeTitleDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBorderColor") && !map.isNull("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBorderColor")) scheme.idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBorderColor = map.getDouble("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBackgroundColor")) scheme.idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBackgroundColor = map.getDouble("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationVerifyEmailSMSContainerTitleTextColor") && !map.isNull("idenfyEmailSMSVerificationVerifyEmailSMSContainerTitleTextColor")) scheme.idenfyEmailSMSVerificationVerifyEmailSMSContainerTitleTextColor = map.getDouble("idenfyEmailSMSVerificationVerifyEmailSMSContainerTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationVerifyEmailSMSContainerDescriptionTextColor") && !map.isNull("idenfyEmailSMSVerificationVerifyEmailSMSContainerDescriptionTextColor")) scheme.idenfyEmailSMSVerificationVerifyEmailSMSContainerDescriptionTextColor = map.getDouble("idenfyEmailSMSVerificationVerifyEmailSMSContainerDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerImageTintColor") && !map.isNull("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerImageTintColor")) scheme.idenfyEmailSMSVerificationViewVerifyEmailSMSContainerImageTintColor = map.getDouble("idenfyEmailSMSVerificationViewVerifyEmailSMSContainerImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationEmailSMSInputEditTextBorderColor") && !map.isNull("idenfyEmailSMSVerificationEmailSMSInputEditTextBorderColor")) scheme.idenfyEmailSMSVerificationEmailSMSInputEditTextBorderColor = map.getDouble("idenfyEmailSMSVerificationEmailSMSInputEditTextBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationEmailSMSInputEditTextBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationEmailSMSInputEditTextBackgroundColor")) scheme.idenfyEmailSMSVerificationEmailSMSInputEditTextBackgroundColor = map.getDouble("idenfyEmailSMSVerificationEmailSMSInputEditTextBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewEmailSMSInputEditTextTitleColor") && !map.isNull("idenfyEmailSMSVerificationViewEmailSMSInputEditTextTitleColor")) scheme.idenfyEmailSMSVerificationViewEmailSMSInputEditTextTitleColor = map.getDouble("idenfyEmailSMSVerificationViewEmailSMSInputEditTextTitleColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewEmailSMSInputEditTextHintColor") && !map.isNull("idenfyEmailSMSVerificationViewEmailSMSInputEditTextHintColor")) scheme.idenfyEmailSMSVerificationViewEmailSMSInputEditTextHintColor = map.getDouble("idenfyEmailSMSVerificationViewEmailSMSInputEditTextHintColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewEmailSMSInputFieldErrorMessageTextColor") && !map.isNull("idenfyEmailSMSVerificationViewEmailSMSInputFieldErrorMessageTextColor")) scheme.idenfyEmailSMSVerificationViewEmailSMSInputFieldErrorMessageTextColor = map.getDouble("idenfyEmailSMSVerificationViewEmailSMSInputFieldErrorMessageTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationContinueButtonTextColor") && !map.isNull("idenfyEmailSMSVerificationContinueButtonTextColor")) scheme.idenfyEmailSMSVerificationContinueButtonTextColor = map.getDouble("idenfyEmailSMSVerificationContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationContinueButtonDisabledTextColor") && !map.isNull("idenfyEmailSMSVerificationContinueButtonDisabledTextColor")) scheme.idenfyEmailSMSVerificationContinueButtonDisabledTextColor = map.getDouble("idenfyEmailSMSVerificationContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyEmailSMSVerificationViewContinueButtonDisabledBackgroundColor")) scheme.idenfyEmailSMSVerificationViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyEmailSMSVerificationViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEmailSMSVerificationContinueButtonEnabledTextColor") && !map.isNull("idenfyEmailSMSVerificationContinueButtonEnabledTextColor")) scheme.idenfyEmailSMSVerificationContinueButtonEnabledTextColor = map.getDouble("idenfyEmailSMSVerificationContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewBackgroundColor") && !map.isNull("idenfyFacePhotoResultViewBackgroundColor")) scheme.idenfyFacePhotoResultViewBackgroundColor = map.getDouble("idenfyFacePhotoResultViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewTitleTextColor") && !map.isNull("idenfyFacePhotoResultViewTitleTextColor")) scheme.idenfyFacePhotoResultViewTitleTextColor = map.getDouble("idenfyFacePhotoResultViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewDescriptionTextColor") && !map.isNull("idenfyFacePhotoResultViewDescriptionTextColor")) scheme.idenfyFacePhotoResultViewDescriptionTextColor = map.getDouble("idenfyFacePhotoResultViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewRetakePhotoButtonTextColor") && !map.isNull("idenfyFacePhotoResultViewRetakePhotoButtonTextColor")) scheme.idenfyFacePhotoResultViewRetakePhotoButtonTextColor = map.getDouble("idenfyFacePhotoResultViewRetakePhotoButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewNextButtonTextColor") && !map.isNull("idenfyFacePhotoResultViewNextButtonTextColor")) scheme.idenfyFacePhotoResultViewNextButtonTextColor = map.getDouble("idenfyFacePhotoResultViewNextButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewPhotoLoadingSpinnerColor") && !map.isNull("idenfyFacePhotoResultViewPhotoLoadingSpinnerColor")) scheme.idenfyFacePhotoResultViewPhotoLoadingSpinnerColor = map.getDouble("idenfyFacePhotoResultViewPhotoLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyFacePhotoResultViewPhotoBorderColor") && !map.isNull("idenfyFacePhotoResultViewPhotoBorderColor")) scheme.idenfyFacePhotoResultViewPhotoBorderColor = map.getDouble("idenfyFacePhotoResultViewPhotoBorderColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewBackgroundColor") && !map.isNull("idenfyMFACaptchaMethodViewBackgroundColor")) scheme.idenfyMFACaptchaMethodViewBackgroundColor = map.getDouble("idenfyMFACaptchaMethodViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewTitleTextColor") && !map.isNull("idenfyMFACaptchaMethodViewTitleTextColor")) scheme.idenfyMFACaptchaMethodViewTitleTextColor = map.getDouble("idenfyMFACaptchaMethodViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewDescriptionTextColor") && !map.isNull("idenfyMFACaptchaMethodViewDescriptionTextColor")) scheme.idenfyMFACaptchaMethodViewDescriptionTextColor = map.getDouble("idenfyMFACaptchaMethodViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewCaptchaEditTextBackgroundColor") && !map.isNull("idenfyMFACaptchaMethodViewCaptchaEditTextBackgroundColor")) scheme.idenfyMFACaptchaMethodViewCaptchaEditTextBackgroundColor = map.getDouble("idenfyMFACaptchaMethodViewCaptchaEditTextBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewCaptchaEditTextTitleColor") && !map.isNull("idenfyMFACaptchaMethodViewCaptchaEditTextTitleColor")) scheme.idenfyMFACaptchaMethodViewCaptchaEditTextTitleColor = map.getDouble("idenfyMFACaptchaMethodViewCaptchaEditTextTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewCaptchaEditTextBorderColor") && !map.isNull("idenfyMFACaptchaMethodViewCaptchaEditTextBorderColor")) scheme.idenfyMFACaptchaMethodViewCaptchaEditTextBorderColor = map.getDouble("idenfyMFACaptchaMethodViewCaptchaEditTextBorderColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewCaptchaEditTextHighlightedBorderColor") && !map.isNull("idenfyMFACaptchaMethodViewCaptchaEditTextHighlightedBorderColor")) scheme.idenfyMFACaptchaMethodViewCaptchaEditTextHighlightedBorderColor = map.getDouble("idenfyMFACaptchaMethodViewCaptchaEditTextHighlightedBorderColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewCaptchaEditTextHintTitleColor") && !map.isNull("idenfyMFACaptchaMethodViewCaptchaEditTextHintTitleColor")) scheme.idenfyMFACaptchaMethodViewCaptchaEditTextHintTitleColor = map.getDouble("idenfyMFACaptchaMethodViewCaptchaEditTextHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewCaptchaEditTextTopHintTitleColor") && !map.isNull("idenfyMFACaptchaMethodViewCaptchaEditTextTopHintTitleColor")) scheme.idenfyMFACaptchaMethodViewCaptchaEditTextTopHintTitleColor = map.getDouble("idenfyMFACaptchaMethodViewCaptchaEditTextTopHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFACaptchaMethodViewContinueButtonTextColor") && !map.isNull("idenfyMFACaptchaMethodViewContinueButtonTextColor")) scheme.idenfyMFACaptchaMethodViewContinueButtonTextColor = map.getDouble("idenfyMFACaptchaMethodViewContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewBackgroundColor") && !map.isNull("idenfyMFAGeneralViewBackgroundColor")) scheme.idenfyMFAGeneralViewBackgroundColor = map.getDouble("idenfyMFAGeneralViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewTitleTextColor") && !map.isNull("idenfyMFAGeneralViewTitleTextColor")) scheme.idenfyMFAGeneralViewTitleTextColor = map.getDouble("idenfyMFAGeneralViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewDescriptionTextColor") && !map.isNull("idenfyMFAGeneralViewDescriptionTextColor")) scheme.idenfyMFAGeneralViewDescriptionTextColor = map.getDouble("idenfyMFAGeneralViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewEditTextBackgroundColor") && !map.isNull("idenfyMFAGeneralViewEditTextBackgroundColor")) scheme.idenfyMFAGeneralViewEditTextBackgroundColor = map.getDouble("idenfyMFAGeneralViewEditTextBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewEditTextTitleColor") && !map.isNull("idenfyMFAGeneralViewEditTextTitleColor")) scheme.idenfyMFAGeneralViewEditTextTitleColor = map.getDouble("idenfyMFAGeneralViewEditTextTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewEditTextBorderColor") && !map.isNull("idenfyMFAGeneralViewEditTextBorderColor")) scheme.idenfyMFAGeneralViewEditTextBorderColor = map.getDouble("idenfyMFAGeneralViewEditTextBorderColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewEditTextHighlightedBorderColor") && !map.isNull("idenfyMFAGeneralViewEditTextHighlightedBorderColor")) scheme.idenfyMFAGeneralViewEditTextHighlightedBorderColor = map.getDouble("idenfyMFAGeneralViewEditTextHighlightedBorderColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewEditTextHintTitleColor") && !map.isNull("idenfyMFAGeneralViewEditTextHintTitleColor")) scheme.idenfyMFAGeneralViewEditTextHintTitleColor = map.getDouble("idenfyMFAGeneralViewEditTextHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewEditTextTopHintTitleColor") && !map.isNull("idenfyMFAGeneralViewEditTextTopHintTitleColor")) scheme.idenfyMFAGeneralViewEditTextTopHintTitleColor = map.getDouble("idenfyMFAGeneralViewEditTextTopHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFAGeneralViewContinueButtonTextColor") && !map.isNull("idenfyMFAGeneralViewContinueButtonTextColor")) scheme.idenfyMFAGeneralViewContinueButtonTextColor = map.getDouble("idenfyMFAGeneralViewContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFAMethodSelectionViewBackgroundColor") && !map.isNull("idenfyMFAMethodSelectionViewBackgroundColor")) scheme.idenfyMFAMethodSelectionViewBackgroundColor = map.getDouble("idenfyMFAMethodSelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyMFAMethodSelectionViewTitleTextColor") && !map.isNull("idenfyMFAMethodSelectionViewTitleTextColor")) scheme.idenfyMFAMethodSelectionViewTitleTextColor = map.getDouble("idenfyMFAMethodSelectionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFAMethodSelectionViewDescriptionTextColor") && !map.isNull("idenfyMFAMethodSelectionViewDescriptionTextColor")) scheme.idenfyMFAMethodSelectionViewDescriptionTextColor = map.getDouble("idenfyMFAMethodSelectionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyMFAMethodSelectionViewTopHintTitleColor") && !map.isNull("idenfyMFAMethodSelectionViewTopHintTitleColor")) scheme.idenfyMFAMethodSelectionViewTopHintTitleColor = map.getDouble("idenfyMFAMethodSelectionViewTopHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyMFAMethodSelectionViewContinueButtonTextColor") && !map.isNull("idenfyMFAMethodSelectionViewContinueButtonTextColor")) scheme.idenfyMFAMethodSelectionViewContinueButtonTextColor = map.getDouble("idenfyMFAMethodSelectionViewContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewBackgroundColor") && !map.isNull("idenfyProviderLoginViewBackgroundColor")) scheme.idenfyProviderLoginViewBackgroundColor = map.getDouble("idenfyProviderLoginViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewTitleTextColor") && !map.isNull("idenfyProviderLoginViewTitleTextColor")) scheme.idenfyProviderLoginViewTitleTextColor = map.getDouble("idenfyProviderLoginViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewDescriptionTextColor") && !map.isNull("idenfyProviderLoginViewDescriptionTextColor")) scheme.idenfyProviderLoginViewDescriptionTextColor = map.getDouble("idenfyProviderLoginViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewUsernameAndPasswordEditTextBackgroundColor") && !map.isNull("idenfyProviderLoginViewUsernameAndPasswordEditTextBackgroundColor")) scheme.idenfyProviderLoginViewUsernameAndPasswordEditTextBackgroundColor = map.getDouble("idenfyProviderLoginViewUsernameAndPasswordEditTextBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewUsernameAndPasswordEditTextTitleColor") && !map.isNull("idenfyProviderLoginViewUsernameAndPasswordEditTextTitleColor")) scheme.idenfyProviderLoginViewUsernameAndPasswordEditTextTitleColor = map.getDouble("idenfyProviderLoginViewUsernameAndPasswordEditTextTitleColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewUsernameAndPasswordEditTextBorderColor") && !map.isNull("idenfyProviderLoginViewUsernameAndPasswordEditTextBorderColor")) scheme.idenfyProviderLoginViewUsernameAndPasswordEditTextBorderColor = map.getDouble("idenfyProviderLoginViewUsernameAndPasswordEditTextBorderColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewUsernameAndPasswordEditTextHighlightedBorderColor") && !map.isNull("idenfyProviderLoginViewUsernameAndPasswordEditTextHighlightedBorderColor")) scheme.idenfyProviderLoginViewUsernameAndPasswordEditTextHighlightedBorderColor = map.getDouble("idenfyProviderLoginViewUsernameAndPasswordEditTextHighlightedBorderColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewUsernameAndPasswordEditTextHintTitleColor") && !map.isNull("idenfyProviderLoginViewUsernameAndPasswordEditTextHintTitleColor")) scheme.idenfyProviderLoginViewUsernameAndPasswordEditTextHintTitleColor = map.getDouble("idenfyProviderLoginViewUsernameAndPasswordEditTextHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewUsernameAndPasswordEditTextTopHintTitleColor") && !map.isNull("idenfyProviderLoginViewUsernameAndPasswordEditTextTopHintTitleColor")) scheme.idenfyProviderLoginViewUsernameAndPasswordEditTextTopHintTitleColor = map.getDouble("idenfyProviderLoginViewUsernameAndPasswordEditTextTopHintTitleColor").toLong().toInt()
    if (map.hasKey("idenfyProviderLoginViewContinueButtonTextColor") && !map.isNull("idenfyProviderLoginViewContinueButtonTextColor")) scheme.idenfyProviderLoginViewContinueButtonTextColor = map.getDouble("idenfyProviderLoginViewContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewBackgroundColor") && !map.isNull("idenfyProviderSelectionViewBackgroundColor")) scheme.idenfyProviderSelectionViewBackgroundColor = map.getDouble("idenfyProviderSelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewTitleTextColor") && !map.isNull("idenfyProviderSelectionViewTitleTextColor")) scheme.idenfyProviderSelectionViewTitleTextColor = map.getDouble("idenfyProviderSelectionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewDescriptionTextColor") && !map.isNull("idenfyProviderSelectionViewDescriptionTextColor")) scheme.idenfyProviderSelectionViewDescriptionTextColor = map.getDouble("idenfyProviderSelectionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderSearchBarBackgroundColor") && !map.isNull("idenfyProviderSelectionViewProviderSearchBarBackgroundColor")) scheme.idenfyProviderSelectionViewProviderSearchBarBackgroundColor = map.getDouble("idenfyProviderSelectionViewProviderSearchBarBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderSearchBarHighlightedTextColor") && !map.isNull("idenfyProviderSelectionViewProviderSearchBarHighlightedTextColor")) scheme.idenfyProviderSelectionViewProviderSearchBarHighlightedTextColor = map.getDouble("idenfyProviderSelectionViewProviderSearchBarHighlightedTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderSearchBarTextColor") && !map.isNull("idenfyProviderSelectionViewProviderSearchBarTextColor")) scheme.idenfyProviderSelectionViewProviderSearchBarTextColor = map.getDouble("idenfyProviderSelectionViewProviderSearchBarTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewBackgroundColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewBackgroundColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewBackgroundColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewBorderColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewBorderColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewBorderColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewBorderColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewItemBackgroundColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewItemBackgroundColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewItemBackgroundColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewItemBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewItemBorderColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewItemBorderColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewItemBorderColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewItemBorderColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewItemTextColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewItemTextColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewItemTextColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewItemTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedTextColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedTextColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedTextColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedTextColor").toLong().toInt()
    if (map.hasKey("idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedBackgroundColor") && !map.isNull("idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedBackgroundColor")) scheme.idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedBackgroundColor = map.getDouble("idenfyProviderSelectionViewProviderRecyclerViewItemHighlightedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyProviderViewSelectionProviderSearchBarBorderColor") && !map.isNull("idenfyProviderViewSelectionProviderSearchBarBorderColor")) scheme.idenfyProviderViewSelectionProviderSearchBarBorderColor = map.getDouble("idenfyProviderViewSelectionProviderSearchBarBorderColor").toLong().toInt()
    if (map.hasKey("idenfyAdditionalSupportViewBackgroundColor") && !map.isNull("idenfyAdditionalSupportViewBackgroundColor")) scheme.idenfyAdditionalSupportViewBackgroundColor = map.getDouble("idenfyAdditionalSupportViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyAdditionalSupportCommonInformationTitleTextColor") && !map.isNull("idenfyAdditionalSupportCommonInformationTitleTextColor")) scheme.idenfyAdditionalSupportCommonInformationTitleTextColor = map.getDouble("idenfyAdditionalSupportCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyAdditionalSupportCommonInformationDescriptionTextColor") && !map.isNull("idenfyAdditionalSupportCommonInformationDescriptionTextColor")) scheme.idenfyAdditionalSupportCommonInformationDescriptionTextColor = map.getDouble("idenfyAdditionalSupportCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyAdditionalSupportContinueButtonTextColor") && !map.isNull("idenfyAdditionalSupportContinueButtonTextColor")) scheme.idenfyAdditionalSupportContinueButtonTextColor = map.getDouble("idenfyAdditionalSupportContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewBackgroundColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewBackgroundColor")) scheme.idenfyCountryAndDocumentSelectionViewBackgroundColor = map.getDouble("idenfyCountryAndDocumentSelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewTitleTextColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewTitleTextColor")) scheme.idenfyCountryAndDocumentSelectionViewTitleTextColor = map.getDouble("idenfyCountryAndDocumentSelectionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewDescriptionTextColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewDescriptionTextColor")) scheme.idenfyCountryAndDocumentSelectionViewDescriptionTextColor = map.getDouble("idenfyCountryAndDocumentSelectionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionBorderColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionBorderColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionBorderColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionBorderColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionBackgroundColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionBackgroundColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionBackgroundColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionTextColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionTextColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionTextColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionTrailingIconTintColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionTrailingIconTintColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionTrailingIconTintColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionTrailingIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBorderColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBorderColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBorderColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBorderColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBackgroundColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBackgroundColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBackgroundColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedTextColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedTextColor")) scheme.idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedTextColor = map.getDouble("idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewContinueButtonDisabledBackgroundColor")) scheme.idenfyCountryAndDocumentSelectionViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyCountryAndDocumentSelectionViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewContinueButtonDisabledTextColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewContinueButtonDisabledTextColor")) scheme.idenfyCountryAndDocumentSelectionViewContinueButtonDisabledTextColor = map.getDouble("idenfyCountryAndDocumentSelectionViewContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewContinueButtonEnabledTextColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewContinueButtonEnabledTextColor")) scheme.idenfyCountryAndDocumentSelectionViewContinueButtonEnabledTextColor = map.getDouble("idenfyCountryAndDocumentSelectionViewContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyCountryAndDocumentSelectionViewPhysicalDocumentTitleDividerColor") && !map.isNull("idenfyCountryAndDocumentSelectionViewPhysicalDocumentTitleDividerColor")) scheme.idenfyCountryAndDocumentSelectionViewPhysicalDocumentTitleDividerColor = map.getDouble("idenfyCountryAndDocumentSelectionViewPhysicalDocumentTitleDividerColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionBackgroundColor") && !map.isNull("idenfyDocumentCameraPreviewSessionBackgroundColor")) scheme.idenfyDocumentCameraPreviewSessionBackgroundColor = map.getDouble("idenfyDocumentCameraPreviewSessionBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionBottomActionButtonsViewBackgroundColor") && !map.isNull("idenfyDocumentCameraPreviewSessionBottomActionButtonsViewBackgroundColor")) scheme.idenfyDocumentCameraPreviewSessionBottomActionButtonsViewBackgroundColor = map.getDouble("idenfyDocumentCameraPreviewSessionBottomActionButtonsViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedTintColor") && !map.isNull("idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedTintColor")) scheme.idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedTintColor = map.getDouble("idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedTintColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedTintColor") && !map.isNull("idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedTintColor")) scheme.idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedTintColor = map.getDouble("idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedTintColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor") && !map.isNull("idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor")) scheme.idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor = map.getDouble("idenfyDocumentCameraPreviewSessionTakePhotoButtonUnFocusedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor") && !map.isNull("idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor")) scheme.idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor = map.getDouble("idenfyDocumentCameraPreviewSessionTakePhotoButtonFocusedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionAcceptedDocumentsSelectedCountryHighlightColor") && !map.isNull("idenfyDocumentCameraPreviewSessionAcceptedDocumentsSelectedCountryHighlightColor")) scheme.idenfyDocumentCameraPreviewSessionAcceptedDocumentsSelectedCountryHighlightColor = map.getDouble("idenfyDocumentCameraPreviewSessionAcceptedDocumentsSelectedCountryHighlightColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionScanBandColor") && !map.isNull("idenfyDocumentCameraPreviewSessionScanBandColor")) scheme.idenfyDocumentCameraPreviewSessionScanBandColor = map.getDouble("idenfyDocumentCameraPreviewSessionScanBandColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionRectangleDetectedColor") && !map.isNull("idenfyDocumentCameraPreviewSessionRectangleDetectedColor")) scheme.idenfyDocumentCameraPreviewSessionRectangleDetectedColor = map.getDouble("idenfyDocumentCameraPreviewSessionRectangleDetectedColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionRectangleWarningColor") && !map.isNull("idenfyDocumentCameraPreviewSessionRectangleWarningColor")) scheme.idenfyDocumentCameraPreviewSessionRectangleWarningColor = map.getDouble("idenfyDocumentCameraPreviewSessionRectangleWarningColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewTitleTextColor") && !map.isNull("idenfyDocumentCameraPreviewTitleTextColor")) scheme.idenfyDocumentCameraPreviewTitleTextColor = map.getDouble("idenfyDocumentCameraPreviewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewDescriptionTextColor") && !map.isNull("idenfyDocumentCameraPreviewDescriptionTextColor")) scheme.idenfyDocumentCameraPreviewDescriptionTextColor = map.getDouble("idenfyDocumentCameraPreviewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyDocumentCameraPreviewSessionFeedbackTextColor") && !map.isNull("idenfyDocumentCameraPreviewSessionFeedbackTextColor")) scheme.idenfyDocumentCameraPreviewSessionFeedbackTextColor = map.getDouble("idenfyDocumentCameraPreviewSessionFeedbackTextColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyViewBackgroundColor") && !map.isNull("idenfyPrivacyPolicyViewBackgroundColor")) scheme.idenfyPrivacyPolicyViewBackgroundColor = map.getDouble("idenfyPrivacyPolicyViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyCommonInformationTitleTextColor") && !map.isNull("idenfyPrivacyPolicyCommonInformationTitleTextColor")) scheme.idenfyPrivacyPolicyCommonInformationTitleTextColor = map.getDouble("idenfyPrivacyPolicyCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyCommonInformationDescriptionTextColor") && !map.isNull("idenfyPrivacyPolicyCommonInformationDescriptionTextColor")) scheme.idenfyPrivacyPolicyCommonInformationDescriptionTextColor = map.getDouble("idenfyPrivacyPolicyCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyCardViewTextColor") && !map.isNull("idenfyPrivacyPolicyCardViewTextColor")) scheme.idenfyPrivacyPolicyCardViewTextColor = map.getDouble("idenfyPrivacyPolicyCardViewTextColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyCardViewBackgroundColor") && !map.isNull("idenfyPrivacyPolicyCardViewBackgroundColor")) scheme.idenfyPrivacyPolicyCardViewBackgroundColor = map.getDouble("idenfyPrivacyPolicyCardViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyCardViewArrowIconTintColor") && !map.isNull("idenfyPrivacyPolicyCardViewArrowIconTintColor")) scheme.idenfyPrivacyPolicyCardViewArrowIconTintColor = map.getDouble("idenfyPrivacyPolicyCardViewArrowIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyCardViewIconTintColor") && !map.isNull("idenfyPrivacyPolicyCardViewIconTintColor")) scheme.idenfyPrivacyPolicyCardViewIconTintColor = map.getDouble("idenfyPrivacyPolicyCardViewIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyPrivacyPolicyContinueButtonTextColor") && !map.isNull("idenfyPrivacyPolicyContinueButtonTextColor")) scheme.idenfyPrivacyPolicyContinueButtonTextColor = map.getDouble("idenfyPrivacyPolicyContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyPartnerPrivacyPolicyDialogViewBackgroundColor") && !map.isNull("idenfyPartnerPrivacyPolicyDialogViewBackgroundColor")) scheme.idenfyPartnerPrivacyPolicyDialogViewBackgroundColor = map.getDouble("idenfyPartnerPrivacyPolicyDialogViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfySplashScreenViewTitleTextColor") && !map.isNull("idenfySplashScreenViewTitleTextColor")) scheme.idenfySplashScreenViewTitleTextColor = map.getDouble("idenfySplashScreenViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfySplashScreenViewDescriptionTextColor") && !map.isNull("idenfySplashScreenViewDescriptionTextColor")) scheme.idenfySplashScreenViewDescriptionTextColor = map.getDouble("idenfySplashScreenViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfySplashScreenViewLoadingSpinnerTintColor") && !map.isNull("idenfySplashScreenViewLoadingSpinnerTintColor")) scheme.idenfySplashScreenViewLoadingSpinnerTintColor = map.getDouble("idenfySplashScreenViewLoadingSpinnerTintColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetBackgroundColor") && !map.isNull("idenfyBottomSheetBackgroundColor")) scheme.idenfyBottomSheetBackgroundColor = map.getDouble("idenfyBottomSheetBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetDragHandleColor") && !map.isNull("idenfyBottomSheetDragHandleColor")) scheme.idenfyBottomSheetDragHandleColor = map.getDouble("idenfyBottomSheetDragHandleColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetButtonTextColor") && !map.isNull("idenfyBottomSheetButtonTextColor")) scheme.idenfyBottomSheetButtonTextColor = map.getDouble("idenfyBottomSheetButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetTitleTextColor") && !map.isNull("idenfyBottomSheetTitleTextColor")) scheme.idenfyBottomSheetTitleTextColor = map.getDouble("idenfyBottomSheetTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetDateTimePickerAccentColor") && !map.isNull("idenfyBottomSheetDateTimePickerAccentColor")) scheme.idenfyBottomSheetDateTimePickerAccentColor = map.getDouble("idenfyBottomSheetDateTimePickerAccentColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetDateTimePickerActivatedColor") && !map.isNull("idenfyBottomSheetDateTimePickerActivatedColor")) scheme.idenfyBottomSheetDateTimePickerActivatedColor = map.getDouble("idenfyBottomSheetDateTimePickerActivatedColor").toLong().toInt()
    if (map.hasKey("idenfyBottomSheetDateTimePickerHighlightColor") && !map.isNull("idenfyBottomSheetDateTimePickerHighlightColor")) scheme.idenfyBottomSheetDateTimePickerHighlightColor = map.getDouble("idenfyBottomSheetDateTimePickerHighlightColor").toLong().toInt()
    if (map.hasKey("idenfyCustomAlertDialogNegativeButtonColor") && !map.isNull("idenfyCustomAlertDialogNegativeButtonColor")) scheme.idenfyCustomAlertDialogNegativeButtonColor = map.getDouble("idenfyCustomAlertDialogNegativeButtonColor").toLong().toInt()
    if (map.hasKey("idenfyCustomAlertDialogBackgroundColor") && !map.isNull("idenfyCustomAlertDialogBackgroundColor")) scheme.idenfyCustomAlertDialogBackgroundColor = map.getDouble("idenfyCustomAlertDialogBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDefaultAlertDialogBackgroundColor") && !map.isNull("idenfyDefaultAlertDialogBackgroundColor")) scheme.idenfyDefaultAlertDialogBackgroundColor = map.getDouble("idenfyDefaultAlertDialogBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyDefaultAlertDialogTitleColor") && !map.isNull("idenfyDefaultAlertDialogTitleColor")) scheme.idenfyDefaultAlertDialogTitleColor = map.getDouble("idenfyDefaultAlertDialogTitleColor").toLong().toInt()
    if (map.hasKey("idenfyDefaultAlertDialogMessageColor") && !map.isNull("idenfyDefaultAlertDialogMessageColor")) scheme.idenfyDefaultAlertDialogMessageColor = map.getDouble("idenfyDefaultAlertDialogMessageColor").toLong().toInt()
    if (map.hasKey("idenfyDefaultAlertDialogPositiveButtonColor") && !map.isNull("idenfyDefaultAlertDialogPositiveButtonColor")) scheme.idenfyDefaultAlertDialogPositiveButtonColor = map.getDouble("idenfyDefaultAlertDialogPositiveButtonColor").toLong().toInt()
    if (map.hasKey("idenfyDefaultAlertDialogNegativeButtonColor") && !map.isNull("idenfyDefaultAlertDialogNegativeButtonColor")) scheme.idenfyDefaultAlertDialogNegativeButtonColor = map.getDouble("idenfyDefaultAlertDialogNegativeButtonColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewBackgroundColor") && !map.isNull("idenfyEIDSessionViewBackgroundColor")) scheme.idenfyEIDSessionViewBackgroundColor = map.getDouble("idenfyEIDSessionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewTitleTextColor") && !map.isNull("idenfyEIDSessionViewTitleTextColor")) scheme.idenfyEIDSessionViewTitleTextColor = map.getDouble("idenfyEIDSessionViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewDescriptionTextColor") && !map.isNull("idenfyEIDSessionViewDescriptionTextColor")) scheme.idenfyEIDSessionViewDescriptionTextColor = map.getDouble("idenfyEIDSessionViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewButtonTextColor") && !map.isNull("idenfyEIDSessionViewButtonTextColor")) scheme.idenfyEIDSessionViewButtonTextColor = map.getDouble("idenfyEIDSessionViewButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeInputEditTextTitleColor") && !map.isNull("idenfyEIDSessionViewCodeInputEditTextTitleColor")) scheme.idenfyEIDSessionViewCodeInputEditTextTitleColor = map.getDouble("idenfyEIDSessionViewCodeInputEditTextTitleColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeInputEditTextHintColor") && !map.isNull("idenfyEIDSessionViewCodeInputEditTextHintColor")) scheme.idenfyEIDSessionViewCodeInputEditTextHintColor = map.getDouble("idenfyEIDSessionViewCodeInputEditTextHintColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeInputFieldErrorMessageTextColor") && !map.isNull("idenfyEIDSessionViewCodeInputFieldErrorMessageTextColor")) scheme.idenfyEIDSessionViewCodeInputFieldErrorMessageTextColor = map.getDouble("idenfyEIDSessionViewCodeInputFieldErrorMessageTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeInputFailedContainerBorderColor") && !map.isNull("idenfyEIDSessionViewCodeInputFailedContainerBorderColor")) scheme.idenfyEIDSessionViewCodeInputFailedContainerBorderColor = map.getDouble("idenfyEIDSessionViewCodeInputFailedContainerBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeInputFailedContainerBackgroundColor") && !map.isNull("idenfyEIDSessionViewCodeInputFailedContainerBackgroundColor")) scheme.idenfyEIDSessionViewCodeInputFailedContainerBackgroundColor = map.getDouble("idenfyEIDSessionViewCodeInputFailedContainerBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeStatusTitleTextColor") && !map.isNull("idenfyEIDSessionViewCodeStatusTitleTextColor")) scheme.idenfyEIDSessionViewCodeStatusTitleTextColor = map.getDouble("idenfyEIDSessionViewCodeStatusTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeFailedStatusImageTintColor") && !map.isNull("idenfyEIDSessionViewCodeFailedStatusImageTintColor")) scheme.idenfyEIDSessionViewCodeFailedStatusImageTintColor = map.getDouble("idenfyEIDSessionViewCodeFailedStatusImageTintColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewCodeHintTextColor") && !map.isNull("idenfyEIDSessionViewCodeHintTextColor")) scheme.idenfyEIDSessionViewCodeHintTextColor = map.getDouble("idenfyEIDSessionViewCodeHintTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewContinueButtonEnabledTextColor") && !map.isNull("idenfyEIDSessionViewContinueButtonEnabledTextColor")) scheme.idenfyEIDSessionViewContinueButtonEnabledTextColor = map.getDouble("idenfyEIDSessionViewContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewContinueButtonDisabledTextColor") && !map.isNull("idenfyEIDSessionViewContinueButtonDisabledTextColor")) scheme.idenfyEIDSessionViewContinueButtonDisabledTextColor = map.getDouble("idenfyEIDSessionViewContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyEIDSessionViewContinueButtonDisabledBackgroundColor")) scheme.idenfyEIDSessionViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyEIDSessionViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewUploadIconTintColor") && !map.isNull("idenfyEIDSessionViewUploadIconTintColor")) scheme.idenfyEIDSessionViewUploadIconTintColor = map.getDouble("idenfyEIDSessionViewUploadIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewClickToUploadTextColor") && !map.isNull("idenfyEIDSessionViewClickToUploadTextColor")) scheme.idenfyEIDSessionViewClickToUploadTextColor = map.getDouble("idenfyEIDSessionViewClickToUploadTextColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewInputFieldBorderColor") && !map.isNull("idenfyEIDSessionViewInputFieldBorderColor")) scheme.idenfyEIDSessionViewInputFieldBorderColor = map.getDouble("idenfyEIDSessionViewInputFieldBorderColor").toLong().toInt()
    if (map.hasKey("idenfyEIDSessionViewInputFieldBackgroundColor") && !map.isNull("idenfyEIDSessionViewInputFieldBackgroundColor")) scheme.idenfyEIDSessionViewInputFieldBackgroundColor = map.getDouble("idenfyEIDSessionViewInputFieldBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyPhotoResultCardTitleColor") && !map.isNull("idenfyPhotoResultCardTitleColor")) {
      val color = map.getDouble("idenfyPhotoResultCardTitleColor").toLong().toInt()
      scheme.idenfyDocumentPhotoResultViewCardTitleColor = color
      scheme.idenfyFacePhotoResultViewCardTitleColor = color
      scheme.idenfyBankCardUploadReviewViewQuestionCardTitleColor = color
      scheme.idenfyBankCardUploadReviewViewQuestionCardIconColor = color
    }
    if (map.hasKey("idenfyContinueButtonTextColor") && !map.isNull("idenfyContinueButtonTextColor")) {
      val color = map.getDouble("idenfyContinueButtonTextColor").toLong().toInt()
      scheme.idenfyDocumentSelectionViewContinueButtonEnabledTextColor = color
      scheme.idenfyDocumentSelectionViewContinueButtonDisabledTextColor = color
      scheme.idenfyCountryAndDocumentSelectionViewContinueButtonEnabledTextColor = color
      scheme.idenfyCountryAndDocumentSelectionViewContinueButtonDisabledTextColor = color
      scheme.idenfyCountrySelectionViewPredefinedCountryContinueButtonTextColor = color
      scheme.idenfyCameraStaticOnBoardingViewEnabledButtonTitleColor = color
      scheme.idenfyCameraStaticOnBoardingViewDisabledButtonTitleColor = color
      scheme.idenfyPrivacyPolicyContinueButtonTextColor = color
      scheme.idenfyIdentificationResultsViewRetakeButtonTextColor = color
      scheme.idenfyIdentificationResultsViewInstructionsAlertContinueButtonTextColorV2 = color
      scheme.idenfyIdentificationResultsViewCountryMismatchAlertContinueButtonTextColorV2 = color
      scheme.idenfyIdentificationResultsViewMrzNotFoundAlertContinueButtonTextColorV2 = color
      scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonEnabledTextColorV2 = color
      scheme.idenfyIdentificationResultsViewMismatchTagsFoundAlertContinueButtonDisabledTextColorV2 = color
      scheme.idenfyIdentificationSuspectedResultsViewContinueButtonTitleColor = color
      scheme.idenfyFaceAuthenticationResultsContinueButtonTextColor = color
      scheme.idenfyManualReviewingStatusApprovedContinueButtonTextColor = color
      scheme.idenfyManualReviewingStatusFailedContinueButtonTextColor = color
      scheme.idenfyNFCReadingTimeOutContinueButtonTextColor = color
      scheme.idenfyNFCRequiredContinueButtonTextColor = color
      scheme.idenfyQuestionnaireViewContinueButtonEnabledTextColor = color
      scheme.idenfyQuestionnaireViewContinueButtonDisabledTextColor = color
      scheme.idenfyBankVerificationContinueButtonTextColor = color
      scheme.idenfyBankVerificationContinueButtonEnabledTextColor = color
      scheme.idenfyBankVerificationContinueButtonDisabledTextColor = color
      scheme.idenfyEmailSMSVerificationContinueButtonTextColor = color
      scheme.idenfyEmailSMSVerificationContinueButtonEnabledTextColor = color
      scheme.idenfyEmailSMSVerificationContinueButtonDisabledTextColor = color
      scheme.idenfyAdditionalSupportContinueButtonTextColor = color
      scheme.idenfyMFACaptchaMethodViewContinueButtonTextColor = color
      scheme.idenfyMFAGeneralViewContinueButtonTextColor = color
      scheme.idenfyMFAMethodSelectionViewContinueButtonTextColor = color
      scheme.idenfyProviderLoginViewContinueButtonTextColor = color
      scheme.idenfyEIDSessionViewContinueButtonEnabledTextColor = color
      scheme.idenfyEIDSessionViewContinueButtonDisabledTextColor = color
      scheme.idenfyDocumentPhotoResultViewNextButtonTextColor = color
      scheme.idenfyFacePhotoResultViewNextButtonTextColor = color
      scheme.idenfyUploadPhotoViewContinuePhotoButtonTextColor = color
      scheme.idenfyBankCardOnBoardingViewContinueButtonEnabledTextColor = color
      scheme.idenfyBankCardOnBoardingViewContinueButtonDisabledTextColor = color
      scheme.idenfyBankCardSelectionViewButtonEnabledTextColor = color
      scheme.idenfyBankCardSelectionViewButtonDisabledTextColor = color
      scheme.idenfyBankCardUploadViewButtonEnabledTextColor = color
      scheme.idenfyBankCardUploadViewButtonDisabledTextColor = color
      scheme.idenfyBankCardUploadReviewViewNextButtonTextColor = color
      scheme.idenfyBankCardVerificationPrivacyPolicyContinueButtonTextColor = color
      scheme.idenfyBankCardVerificationResultsContinueButtonTextColor = color
    }
    if (map.hasKey("idenfyRetakeButtonTextColor") && !map.isNull("idenfyRetakeButtonTextColor")) {
      val color = map.getDouble("idenfyRetakeButtonTextColor").toLong().toInt()
      scheme.idenfyDocumentPhotoResultViewRetakePhotoButtonTextColor = color
      scheme.idenfyFacePhotoResultViewRetakePhotoButtonTextColor = color
      scheme.idenfyUploadPhotoViewChooseAnotherPhotoButtonTextColor = color
      scheme.idenfyIdentificationResultsViewMrzNotFoundAlertBackButtonTextColorV2 = color
      scheme.idenfyBankCardUploadReviewViewRetakeButtonTextColor = color
    }
    if (map.hasKey("idenfyContinueButtonSpinnerColor") && !map.isNull("idenfyContinueButtonSpinnerColor")) {
      val color = map.getDouble("idenfyContinueButtonSpinnerColor").toLong().toInt()
      scheme.idenfyPrivacyPolicyContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyCountryAndDocumentSelectionViewContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyBankVerificationViewContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyEmailSMSVerificationContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyMFACaptchaMethodViewContinueButtonLoadingSpinnerColor = color
      scheme.idenfyMFAGeneralViewContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyMFAMethodSelectionViewContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyProviderLoginViewContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyEIDSessionViewButtonLoadingSpinnerTintColor = color
      scheme.idenfyBankCardOnBoardingViewContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyBankCardSelectionViewButtonLoadingSpinnerTintColor = color
      scheme.idenfyBankCardVerificationPrivacyPolicyContinueButtonLoadingSpinnerTintColor = color
      scheme.idenfyBankCardUploadReviewViewNextButtonLoadingSpinnerTintColor = color
      scheme.idenfyQuestionnaireViewFileQuestionUploadLoadingSpinnerTintColor = color
      scheme.idenfyQuestionnaireViewImageQuestionUploadLoadingSpinnerTintColor = color
      scheme.idenfyCountrySelectionViewCountryRecyclerViewItemLoadingSpinnerTintColor = color
      scheme.idenfyProviderSelectionViewProviderRecyclerViewItemLoadingSpinnerTintColor = color
      scheme.idenfyDocumentSelectionViewLoadingSpinnerTintColor = color
    }
    if (map.hasKey("idenfyHighlightedItemBackgroundColor") && !map.isNull("idenfyHighlightedItemBackgroundColor")) {
      val color = map.getDouble("idenfyHighlightedItemBackgroundColor").toLong().toInt()
      scheme.idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBackgroundColor = color
      scheme.idenfyBankCardOnBoardingViewCardSelectedBackgroundColor = color
    }
    if (map.hasKey("idenfyHighlightedItemTextColor") && !map.isNull("idenfyHighlightedItemTextColor")) {
      val color = map.getDouble("idenfyHighlightedItemTextColor").toLong().toInt()
      scheme.idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedTextColor = color
      scheme.idenfyBankCardOnBoardingViewCardSelectedTextColor = color
    }
    if (map.hasKey("idenfyHighlightedItemBorderColor") && !map.isNull("idenfyHighlightedItemBorderColor")) {
      val color = map.getDouble("idenfyHighlightedItemBorderColor").toLong().toInt()
      scheme.idenfyCountryAndDocumentSelectionViewItemSelectionHighlightedBorderColor = color
      scheme.idenfyBankCardOnBoardingViewCardSelectedBorderColor = color
    }
    if (map.hasKey("idenfyBankCardCameraViewLoadingSpinnerColor") && !map.isNull("idenfyBankCardCameraViewLoadingSpinnerColor")) scheme.idenfyBankCardCameraViewLoadingSpinnerColor = map.getDouble("idenfyBankCardCameraViewLoadingSpinnerColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewBackgroundColor") && !map.isNull("idenfyBankCardOnBoardingViewBackgroundColor")) scheme.idenfyBankCardOnBoardingViewBackgroundColor = map.getDouble("idenfyBankCardOnBoardingViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewTitleTextColor") && !map.isNull("idenfyBankCardOnBoardingViewTitleTextColor")) scheme.idenfyBankCardOnBoardingViewTitleTextColor = map.getDouble("idenfyBankCardOnBoardingViewTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewDescriptionTextColor") && !map.isNull("idenfyBankCardOnBoardingViewDescriptionTextColor")) scheme.idenfyBankCardOnBoardingViewDescriptionTextColor = map.getDouble("idenfyBankCardOnBoardingViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewCardIconTintColor") && !map.isNull("idenfyBankCardOnBoardingViewCardIconTintColor")) scheme.idenfyBankCardOnBoardingViewCardIconTintColor = map.getDouble("idenfyBankCardOnBoardingViewCardIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewCardBorderColor") && !map.isNull("idenfyBankCardOnBoardingViewCardBorderColor")) scheme.idenfyBankCardOnBoardingViewCardBorderColor = map.getDouble("idenfyBankCardOnBoardingViewCardBorderColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewCardBackgroundColor") && !map.isNull("idenfyBankCardOnBoardingViewCardBackgroundColor")) scheme.idenfyBankCardOnBoardingViewCardBackgroundColor = map.getDouble("idenfyBankCardOnBoardingViewCardBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewCardSelectedBorderColor") && !map.isNull("idenfyBankCardOnBoardingViewCardSelectedBorderColor")) scheme.idenfyBankCardOnBoardingViewCardSelectedBorderColor = map.getDouble("idenfyBankCardOnBoardingViewCardSelectedBorderColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewCardSelectedBackgroundColor") && !map.isNull("idenfyBankCardOnBoardingViewCardSelectedBackgroundColor")) scheme.idenfyBankCardOnBoardingViewCardSelectedBackgroundColor = map.getDouble("idenfyBankCardOnBoardingViewCardSelectedBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewCardSelectedTextColor") && !map.isNull("idenfyBankCardOnBoardingViewCardSelectedTextColor")) scheme.idenfyBankCardOnBoardingViewCardSelectedTextColor = map.getDouble("idenfyBankCardOnBoardingViewCardSelectedTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewContinueButtonDisabledBackgroundColor") && !map.isNull("idenfyBankCardOnBoardingViewContinueButtonDisabledBackgroundColor")) scheme.idenfyBankCardOnBoardingViewContinueButtonDisabledBackgroundColor = map.getDouble("idenfyBankCardOnBoardingViewContinueButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewContinueButtonDisabledTextColor") && !map.isNull("idenfyBankCardOnBoardingViewContinueButtonDisabledTextColor")) scheme.idenfyBankCardOnBoardingViewContinueButtonDisabledTextColor = map.getDouble("idenfyBankCardOnBoardingViewContinueButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardOnBoardingViewContinueButtonEnabledTextColor") && !map.isNull("idenfyBankCardOnBoardingViewContinueButtonEnabledTextColor")) scheme.idenfyBankCardOnBoardingViewContinueButtonEnabledTextColor = map.getDouble("idenfyBankCardOnBoardingViewContinueButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardSelectionViewBackgroundColor") && !map.isNull("idenfyBankCardSelectionViewBackgroundColor")) scheme.idenfyBankCardSelectionViewBackgroundColor = map.getDouble("idenfyBankCardSelectionViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardSelectionViewButtonDisabledBackgroundColor") && !map.isNull("idenfyBankCardSelectionViewButtonDisabledBackgroundColor")) scheme.idenfyBankCardSelectionViewButtonDisabledBackgroundColor = map.getDouble("idenfyBankCardSelectionViewButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardSelectionViewButtonDisabledTextColor") && !map.isNull("idenfyBankCardSelectionViewButtonDisabledTextColor")) scheme.idenfyBankCardSelectionViewButtonDisabledTextColor = map.getDouble("idenfyBankCardSelectionViewButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardSelectionViewButtonEnabledTextColor") && !map.isNull("idenfyBankCardSelectionViewButtonEnabledTextColor")) scheme.idenfyBankCardSelectionViewButtonEnabledTextColor = map.getDouble("idenfyBankCardSelectionViewButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardSelectionViewButtonTextColor") && !map.isNull("idenfyBankCardSelectionViewButtonTextColor")) scheme.idenfyBankCardSelectionViewButtonTextColor = map.getDouble("idenfyBankCardSelectionViewButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewBackgroundColor") && !map.isNull("idenfyBankCardUploadViewBackgroundColor")) scheme.idenfyBankCardUploadViewBackgroundColor = map.getDouble("idenfyBankCardUploadViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewDescriptionTextColor") && !map.isNull("idenfyBankCardUploadViewDescriptionTextColor")) scheme.idenfyBankCardUploadViewDescriptionTextColor = map.getDouble("idenfyBankCardUploadViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewClickToUploadTextColor") && !map.isNull("idenfyBankCardUploadViewClickToUploadTextColor")) scheme.idenfyBankCardUploadViewClickToUploadTextColor = map.getDouble("idenfyBankCardUploadViewClickToUploadTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewUploadIconTintColor") && !map.isNull("idenfyBankCardUploadViewUploadIconTintColor")) scheme.idenfyBankCardUploadViewUploadIconTintColor = map.getDouble("idenfyBankCardUploadViewUploadIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewButtonDisabledBackgroundColor") && !map.isNull("idenfyBankCardUploadViewButtonDisabledBackgroundColor")) scheme.idenfyBankCardUploadViewButtonDisabledBackgroundColor = map.getDouble("idenfyBankCardUploadViewButtonDisabledBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewButtonDisabledTextColor") && !map.isNull("idenfyBankCardUploadViewButtonDisabledTextColor")) scheme.idenfyBankCardUploadViewButtonDisabledTextColor = map.getDouble("idenfyBankCardUploadViewButtonDisabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadViewButtonEnabledTextColor") && !map.isNull("idenfyBankCardUploadViewButtonEnabledTextColor")) scheme.idenfyBankCardUploadViewButtonEnabledTextColor = map.getDouble("idenfyBankCardUploadViewButtonEnabledTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewBackgroundColor") && !map.isNull("idenfyBankCardUploadReviewViewBackgroundColor")) scheme.idenfyBankCardUploadReviewViewBackgroundColor = map.getDouble("idenfyBankCardUploadReviewViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewDescriptionTextColor") && !map.isNull("idenfyBankCardUploadReviewViewDescriptionTextColor")) scheme.idenfyBankCardUploadReviewViewDescriptionTextColor = map.getDouble("idenfyBankCardUploadReviewViewDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewQuestionCardBackgroundColor") && !map.isNull("idenfyBankCardUploadReviewViewQuestionCardBackgroundColor")) scheme.idenfyBankCardUploadReviewViewQuestionCardBackgroundColor = map.getDouble("idenfyBankCardUploadReviewViewQuestionCardBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewQuestionCardIconColor") && !map.isNull("idenfyBankCardUploadReviewViewQuestionCardIconColor")) scheme.idenfyBankCardUploadReviewViewQuestionCardIconColor = map.getDouble("idenfyBankCardUploadReviewViewQuestionCardIconColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewQuestionCardTitleColor") && !map.isNull("idenfyBankCardUploadReviewViewQuestionCardTitleColor")) scheme.idenfyBankCardUploadReviewViewQuestionCardTitleColor = map.getDouble("idenfyBankCardUploadReviewViewQuestionCardTitleColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewNextButtonTextColor") && !map.isNull("idenfyBankCardUploadReviewViewNextButtonTextColor")) scheme.idenfyBankCardUploadReviewViewNextButtonTextColor = map.getDouble("idenfyBankCardUploadReviewViewNextButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewRetakeButtonTextColor") && !map.isNull("idenfyBankCardUploadReviewViewRetakeButtonTextColor")) scheme.idenfyBankCardUploadReviewViewRetakeButtonTextColor = map.getDouble("idenfyBankCardUploadReviewViewRetakeButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardUploadReviewViewButtonTextColor") && !map.isNull("idenfyBankCardUploadReviewViewButtonTextColor")) scheme.idenfyBankCardUploadReviewViewButtonTextColor = map.getDouble("idenfyBankCardUploadReviewViewButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyViewBackgroundColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyViewBackgroundColor")) scheme.idenfyBankCardVerificationPrivacyPolicyViewBackgroundColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyCommonInformationTitleTextColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyCommonInformationTitleTextColor")) scheme.idenfyBankCardVerificationPrivacyPolicyCommonInformationTitleTextColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyCommonInformationDescriptionTextColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyCommonInformationDescriptionTextColor")) scheme.idenfyBankCardVerificationPrivacyPolicyCommonInformationDescriptionTextColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyCardViewTextColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyCardViewTextColor")) scheme.idenfyBankCardVerificationPrivacyPolicyCardViewTextColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyCardViewTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyCardViewBackgroundColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyCardViewBackgroundColor")) scheme.idenfyBankCardVerificationPrivacyPolicyCardViewBackgroundColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyCardViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyCardViewIconTintColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyCardViewIconTintColor")) scheme.idenfyBankCardVerificationPrivacyPolicyCardViewIconTintColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyCardViewIconTintColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationPrivacyPolicyContinueButtonTextColor") && !map.isNull("idenfyBankCardVerificationPrivacyPolicyContinueButtonTextColor")) scheme.idenfyBankCardVerificationPrivacyPolicyContinueButtonTextColor = map.getDouble("idenfyBankCardVerificationPrivacyPolicyContinueButtonTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationResultsViewBackgroundColor") && !map.isNull("idenfyBankCardVerificationResultsViewBackgroundColor")) scheme.idenfyBankCardVerificationResultsViewBackgroundColor = map.getDouble("idenfyBankCardVerificationResultsViewBackgroundColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationResultsCommonInformationTitleTextColor") && !map.isNull("idenfyBankCardVerificationResultsCommonInformationTitleTextColor")) scheme.idenfyBankCardVerificationResultsCommonInformationTitleTextColor = map.getDouble("idenfyBankCardVerificationResultsCommonInformationTitleTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationResultsCommonInformationDescriptionTextColor") && !map.isNull("idenfyBankCardVerificationResultsCommonInformationDescriptionTextColor")) scheme.idenfyBankCardVerificationResultsCommonInformationDescriptionTextColor = map.getDouble("idenfyBankCardVerificationResultsCommonInformationDescriptionTextColor").toLong().toInt()
    if (map.hasKey("idenfyBankCardVerificationResultsContinueButtonTextColor") && !map.isNull("idenfyBankCardVerificationResultsContinueButtonTextColor")) scheme.idenfyBankCardVerificationResultsContinueButtonTextColor = map.getDouble("idenfyBankCardVerificationResultsContinueButtonTextColor").toLong().toInt()
    return scheme
  }

  private fun String.camelToSnakeCase(): String {
    return "(?<=[a-zA-Z])[A-Z]".toRegex().replace(this) {
      "_${it.value}"
    }.uppercase()
  }
}