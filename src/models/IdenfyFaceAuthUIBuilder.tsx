import { IdenfyColorScheme } from './IdenfyColorScheme';
import {
  IdenfyLogo,
  IdenfyLogoPlacement,
  type IdenfyLogos,
} from './IdenfyLogo';
import { IdenfyFaceAuthUISettings } from './IdenfyFaceAuthUISettings';

export class IdenfyFaceAuthUIBuilder {
  isLanguageSelectionNeeded: boolean;
  skipOnBoardingView: boolean;
  private idenfyColorScheme?: IdenfyColorScheme;
  private idenfyLogos?: IdenfyLogos;

  constructor(isLanguageSelectionNeeded = true, skipOnBoardingView = false) {
    this.isLanguageSelectionNeeded = isLanguageSelectionNeeded;
    this.skipOnBoardingView = skipOnBoardingView;
  }

  withLanguageSelection(
    isLanguageSelectionNeededParam: boolean
  ): IdenfyFaceAuthUIBuilder {
    this.isLanguageSelectionNeeded = isLanguageSelectionNeededParam;
    return this;
  }

  withOnBoardingView(
    isOnBoardingViewNeededParam: boolean
  ): IdenfyFaceAuthUIBuilder {
    this.skipOnBoardingView = !isOnBoardingViewNeededParam;
    return this;
  }

  withColorScheme(
    idenfyColorScheme: IdenfyColorScheme
  ): IdenfyFaceAuthUIBuilder {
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
  ): IdenfyFaceAuthUIBuilder {
    this.idenfyLogos = { ...this.idenfyLogos, [placement]: idenfyLogo };
    return this;
  }

  build(): IdenfyFaceAuthUISettings {
    let idenfyFaceAuthUISettingsV2 = new IdenfyFaceAuthUISettings();
    idenfyFaceAuthUISettingsV2.isLanguageSelectionNeeded =
      this.isLanguageSelectionNeeded;
    idenfyFaceAuthUISettingsV2.skipOnBoardingView = this.skipOnBoardingView;
    idenfyFaceAuthUISettingsV2.idenfyColorScheme = this.idenfyColorScheme;
    idenfyFaceAuthUISettingsV2.idenfyLogos = this.idenfyLogos;
    return idenfyFaceAuthUISettingsV2;
  }
}
