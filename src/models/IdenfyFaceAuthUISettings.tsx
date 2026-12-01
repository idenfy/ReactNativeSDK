import { IdenfyColorScheme } from './IdenfyColorScheme';
import { type IdenfyLogos, idenfyLogosToJson } from './IdenfyLogo';

export class IdenfyFaceAuthUISettings {
  isLanguageSelectionNeeded: boolean = true;
  skipOnBoardingView: boolean = false;
  idenfyColorScheme?: IdenfyColorScheme;
  idenfyLogos?: IdenfyLogos;

  toJson(): Record<string, any> {
    return {
      isLanguageSelectionNeeded: this.isLanguageSelectionNeeded,
      skipOnBoardingView: this.skipOnBoardingView,
      idenfyColorScheme: this.idenfyColorScheme?.toJson(),
      idenfyLogoSettings: idenfyLogosToJson(this.idenfyLogos),
    };
  }
}
