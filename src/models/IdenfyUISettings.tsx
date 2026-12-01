import { IdenfyOnBoardingViewType } from './IdenfyOnBoardingViewType';
import { IdenfyDocumentSelectionType } from './IdenfyDocumentSelectionType';
import { IdenfyInstructionsEnum } from './IdenfyInstructionsEnum';
import { IdenfyIdentificationResultsUISettingsV2 } from './IdenfyIdentificationResultsUISettingsV2';
import { ImmediateRedirectEnum } from './ImmediateRedirectEnum';
import { DocumentCameraFrameVisibility } from './DocumentCameraFrameVisibility';
import { IdenfyColorScheme } from './IdenfyColorScheme';
import { type IdenfyLogos, idenfyLogosToJson } from './IdenfyLogo';

export class IdenfyUISettings {
  isAdditionalSupportEnabled?: boolean;
  idenfyOnBoardingViewType?: IdenfyOnBoardingViewType;
  idenfyDocumentSelectionType?: IdenfyDocumentSelectionType;
  isLanguageSelectionNeeded?: boolean;
  idenfyInstructionsEnum?: IdenfyInstructionsEnum;
  idenfyIdentificationResultsUISettingsV2?: IdenfyIdentificationResultsUISettingsV2;
  immediateRedirectEnum?: ImmediateRedirectEnum;
  mismatchTagsAlert?: boolean;
  documentCameraFrameVisibility?: DocumentCameraFrameVisibility;
  withCountryAndDocumentSelectionJoined?: boolean;
  useBottomSheetDialogs?: boolean;
  idenfyColorScheme?: IdenfyColorScheme;
  idenfyLogos?: IdenfyLogos;

  constructor(
    isAdditionalSupportEnabled?: boolean,
    idenfyOnBoardingViewType?: IdenfyOnBoardingViewType,
    idenfyDocumentSelectionType?: IdenfyDocumentSelectionType,
    isLanguageSelectionNeeded?: boolean,
    idenfyInstructionsEnum?: IdenfyInstructionsEnum,
    idenfyIdentificationResultsUISettingsV2?: IdenfyIdentificationResultsUISettingsV2,
    immediateRedirectEnum?: ImmediateRedirectEnum,
    mismatchTagsAlert?: boolean,
    documentCameraFrameVisibility?: DocumentCameraFrameVisibility,
    withCountryAndDocumentSelectionJoined?: boolean,
    useBottomSheetDialogs?: boolean,
    idenfyColorScheme?: IdenfyColorScheme,
    idenfyLogos?: IdenfyLogos
  ) {
    this.isAdditionalSupportEnabled = isAdditionalSupportEnabled;
    this.idenfyOnBoardingViewType = idenfyOnBoardingViewType;
    this.idenfyDocumentSelectionType = idenfyDocumentSelectionType;
    this.isLanguageSelectionNeeded = isLanguageSelectionNeeded;
    this.idenfyInstructionsEnum = idenfyInstructionsEnum;
    this.idenfyIdentificationResultsUISettingsV2 =
      idenfyIdentificationResultsUISettingsV2;
    this.immediateRedirectEnum = immediateRedirectEnum;
    this.mismatchTagsAlert = mismatchTagsAlert;
    this.documentCameraFrameVisibility = documentCameraFrameVisibility;
    this.withCountryAndDocumentSelectionJoined =
      withCountryAndDocumentSelectionJoined;
    this.useBottomSheetDialogs = useBottomSheetDialogs;
    this.idenfyColorScheme = idenfyColorScheme;
    this.idenfyLogos = idenfyLogos;
  }

  toJson(): Record<string, any> {
    return {
      isAdditionalSupportEnabled: this.isAdditionalSupportEnabled,
      idenfyOnBoardingViewType: this.idenfyOnBoardingViewType,
      idenfyDocumentSelectionType: this.idenfyDocumentSelectionType,
      isLanguageSelectionNeeded: this.isLanguageSelectionNeeded,
      idenfyInstructionsEnum: this.idenfyInstructionsEnum,
      idenfyIdentificationResultsUISettingsV2:
        this.idenfyIdentificationResultsUISettingsV2?.toJson(),
      immediateRedirectEnum: this.immediateRedirectEnum,
      mismatchTagsAlert: this.mismatchTagsAlert,
      documentCameraFrameVisibility:
        this.documentCameraFrameVisibility?.toJson(),
      withCountryAndDocumentSelectionJoined:
        this.withCountryAndDocumentSelectionJoined,
      useBottomSheetDialogs: this.useBottomSheetDialogs,
      idenfyColorScheme: this.idenfyColorScheme?.toJson(),
      idenfyLogoSettings: idenfyLogosToJson(this.idenfyLogos),
    };
  }
}
