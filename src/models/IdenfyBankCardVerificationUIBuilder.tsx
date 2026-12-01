import { IdenfyColorScheme } from './IdenfyColorScheme';
import {
  IdenfyLogo,
  IdenfyLogoPlacement,
  type IdenfyLogos,
} from './IdenfyLogo';
import { IdenfyBankCardVerificationUISettings } from './IdenfyBankCardVerificationUISettings';

export class IdenfyBankCardVerificationUIBuilder {
  private idenfyColorScheme?: IdenfyColorScheme;
  private idenfyLogos?: IdenfyLogos;

  withColorScheme(
    idenfyColorScheme: IdenfyColorScheme
  ): IdenfyBankCardVerificationUIBuilder {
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
  ): IdenfyBankCardVerificationUIBuilder {
    this.idenfyLogos = { ...this.idenfyLogos, [placement]: idenfyLogo };
    return this;
  }

  build(): IdenfyBankCardVerificationUISettings {
    let settings = new IdenfyBankCardVerificationUISettings();
    settings.idenfyColorScheme = this.idenfyColorScheme;
    settings.idenfyLogos = this.idenfyLogos;
    return settings;
  }
}
