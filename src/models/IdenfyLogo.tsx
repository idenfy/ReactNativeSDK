/**
 * Defines where a custom logo is shown
 */
export enum IdenfyLogoPlacement {
  /**
   * Used for every placement that has no specific logo set
   */
  all = 'all',

  /**
   * The logo in the toolbar of every screen that shows one
   */
  toolbar = 'toolbar',

  /**
   * The branding image of the 3D liveness screens.
   * On Android tint and alpha are not supported here
   */
  liveness = 'liveness',

  /**
   * The large icon in the centre of the splash screen
   */
  splash = 'splash',
}

export interface IdenfyLogoOptions {
  /**
   * Optional ARGB color applied on top of the logo, e.g. 0xff000000
   */
  tint?: number;

  /**
   * Optional opacity from 0 to 1
   */
  alpha?: number;

  /**
   * Optional width for toolbar and splash, in dp on Android and points on iOS.
   * When not set, the default size of the view is kept
   */
  width?: number;

  /**
   * Optional height for toolbar and splash, in dp on Android and points on iOS.
   * When not set, the default size of the view is kept
   */
  height?: number;
}

/**
 * A custom logo. Colors from the SDK color scheme are never applied to it,
 * only its own tint is used.
 */
export class IdenfyLogo {
  /**
   * Name of the native image, without a file extension.
   *
   * Android: a drawable (or mipmap) resource of the app, e.g. `your_logo`
   * for `android/app/src/main/res/drawable/your_logo.png`.
   *
   * iOS: an image in the app bundle or asset catalog, loaded with
   * `UIImage(named:)`.
   */
  imageName: string;
  tint?: number;
  alpha?: number;
  width?: number;
  height?: number;

  constructor(imageName: string, options: IdenfyLogoOptions = {}) {
    this.imageName = imageName;
    this.tint = options.tint;
    this.alpha = options.alpha;
    this.width = options.width;
    this.height = options.height;
  }

  toJson(): Record<string, any> {
    return {
      imageName: this.imageName,
      tint: this.tint,
      alpha: this.alpha,
      width: this.width,
      height: this.height,
    };
  }
}

export type IdenfyLogos = Partial<Record<IdenfyLogoPlacement, IdenfyLogo>>;

/**
 * Serializes logos by their placement for the native bridge
 */
export function idenfyLogosToJson(
  idenfyLogos?: IdenfyLogos
): Record<string, any> | undefined {
  if (idenfyLogos == null) return undefined;
  const map: Record<string, any> = {};
  for (const [placement, logo] of Object.entries(idenfyLogos)) {
    if (logo != null) map[placement] = logo.toJson();
  }
  return Object.keys(map).length > 0 ? map : undefined;
}
