import { IdenfyOnBoardingViewType } from './IdenfyOnBoardingViewType';
import { IdenfyDocumentSelectionType } from './IdenfyDocumentSelectionType';
import { IdenfyInstructionsEnum } from './IdenfyInstructionsEnum';
import { IdenfyIdentificationResultsUISettingsV2 } from './IdenfyIdentificationResultsUISettingsV2';
import { ImmediateRedirectEnum } from './ImmediateRedirectEnum';
import { DocumentCameraFrameVisibility } from './DocumentCameraFrameVisibility';
import { IdenfyColorScheme } from './IdenfyColorScheme';
import {
  IdenfyLogo,
  IdenfyLogoPlacement,
  type IdenfyLogos,
} from './IdenfyLogo';
import { IdenfyUISettings } from './IdenfyUISettings';

export class IdenfyUIBuilder {
  private isAdditionalSupportEnabled?: boolean;
  private idenfyOnBoardingViewType?: IdenfyOnBoardingViewType;
  private idenfyDocumentSelectionType?: IdenfyDocumentSelectionType;
  private isLanguageSelectionNeeded?: boolean;
  private idenfyInstructionsEnum?: IdenfyInstructionsEnum;
  private idenfyIdentificationResultsUISettingsV2?: IdenfyIdentificationResultsUISettingsV2;
  private immediateRedirectEnum?: ImmediateRedirectEnum;
  private mismatchTagsAlert?: boolean;
  private documentCameraFrameVisibility?: DocumentCameraFrameVisibility;
  private countryAndDocumentSelectionJoined?: boolean;
  private useBottomSheetDialogs?: boolean;
  private idenfyColorScheme?: IdenfyColorScheme;
  private idenfyLogos?: IdenfyLogos;

  withAdditionalSupportView(
    isAdditionalSupportEnabled: boolean
  ): IdenfyUIBuilder {
    this.isAdditionalSupportEnabled = isAdditionalSupportEnabled;
    return this;
  }

  withOnBoardingViewType(
    idenfyOnBoardingViewType: IdenfyOnBoardingViewType
  ): IdenfyUIBuilder {
    this.idenfyOnBoardingViewType = idenfyOnBoardingViewType;
    return this;
  }

  withIdenfyDocumentSelectionType(
    idenfyDocumentSelectionType: IdenfyDocumentSelectionType
  ): IdenfyUIBuilder {
    this.idenfyDocumentSelectionType = idenfyDocumentSelectionType;
    return this;
  }

  withLanguageSelection(isLanguageSelectionNeeded: boolean): IdenfyUIBuilder {
    this.isLanguageSelectionNeeded = isLanguageSelectionNeeded;
    return this;
  }

  withInstructions(
    idenfyInstructionsEnum: IdenfyInstructionsEnum
  ): IdenfyUIBuilder {
    this.idenfyInstructionsEnum = idenfyInstructionsEnum;
    return this;
  }

  withIdenfyIdentificationResultsUISettingsV2(
    idenfyIdentificationResultsUISettingsV2: IdenfyIdentificationResultsUISettingsV2
  ): IdenfyUIBuilder {
    this.idenfyIdentificationResultsUISettingsV2 =
      idenfyIdentificationResultsUISettingsV2;
    return this;
  }

  withImmediateRedirect(
    immediateRedirectEnum: ImmediateRedirectEnum
  ): IdenfyUIBuilder {
    this.immediateRedirectEnum = immediateRedirectEnum;
    return this;
  }

  withMismatchTagsAlert(mismatchTagsAlert: boolean): IdenfyUIBuilder {
    this.mismatchTagsAlert = mismatchTagsAlert;
    return this;
  }

  withDocumentCameraFrameVisibility(
    documentCameraFrameVisibility: DocumentCameraFrameVisibility
  ): IdenfyUIBuilder {
    this.documentCameraFrameVisibility = documentCameraFrameVisibility;
    return this;
  }

  withCountryAndDocumentSelectionJoined(
    countryAndDocumentSelectionJoined: boolean
  ): IdenfyUIBuilder {
    this.countryAndDocumentSelectionJoined = countryAndDocumentSelectionJoined;
    return this;
  }

  withBottomSheetDialogs(useBottomSheetDialogs: boolean): IdenfyUIBuilder {
    this.useBottomSheetDialogs = useBottomSheetDialogs;
    return this;
  }

  withColorScheme(idenfyColorScheme: IdenfyColorScheme): IdenfyUIBuilder {
    this.idenfyColorScheme = idenfyColorScheme;
    return this;
  }

  /**
   * An option to provide a custom logo. Colors from the color scheme are not applied to it.
   * A specific placement overrides the logo set for IdenfyLogoPlacement.all
   */
  withLogo(
    idenfyLogo: IdenfyLogo,
    placement: IdenfyLogoPlacement = IdenfyLogoPlacement.all
  ): IdenfyUIBuilder {
    this.idenfyLogos = { ...this.idenfyLogos, [placement]: idenfyLogo };
    return this;
  }

  build(): IdenfyUISettings {
    return new IdenfyUISettings(
      this.isAdditionalSupportEnabled,
      this.idenfyOnBoardingViewType,
      this.idenfyDocumentSelectionType,
      this.isLanguageSelectionNeeded,
      this.idenfyInstructionsEnum,
      this.idenfyIdentificationResultsUISettingsV2,
      this.immediateRedirectEnum,
      this.mismatchTagsAlert,
      this.documentCameraFrameVisibility,
      this.countryAndDocumentSelectionJoined,
      this.useBottomSheetDialogs,
      this.idenfyColorScheme,
      this.idenfyLogos
    );
  }
}
