import { IdenfyColorScheme } from './IdenfyColorScheme';
import { type IdenfyLogos, idenfyLogosToJson } from './IdenfyLogo';

export class IdenfyBankCardVerificationUISettings {
  idenfyColorScheme?: IdenfyColorScheme;
  idenfyLogos?: IdenfyLogos;

  toJson(): Record<string, any> {
    return {
      idenfyColorScheme: this.idenfyColorScheme?.toJson(),
      idenfyLogoSettings: idenfyLogosToJson(this.idenfyLogos),
    };
  }
}
