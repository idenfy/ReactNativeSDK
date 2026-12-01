import Foundation
import iDenfySDK
import idenfycore
@objc(IdenfyReactNative)
class IdenfyReactNative: NSObject {
    
    @objc(start:withResolver:withRejecter:)
    func start(_ config: NSDictionary,
               resolve:@escaping RCTPromiseResolveBlock,reject:@escaping RCTPromiseRejectBlock) {
        DispatchQueue.main.async {
            self.run(withConfig: config, resolver: resolve, rejecter: reject)
        }
    }
    
    @objc(startFaceReAuth:withResolver:withRejecter:)
    func startFaceReAuth(_ config: NSDictionary,
                         resolve: @escaping RCTPromiseResolveBlock,
                         reject: @escaping RCTPromiseRejectBlock) {
        DispatchQueue.main.async {
            self.runFaceReauth(withConfig: config, resolver: resolve, rejecter: reject)
        }
    }
    
  @MainActor private func run(withConfig config: NSDictionary,
                     resolver resolve: @escaping RCTPromiseResolveBlock,
                     rejecter reject: @escaping RCTPromiseRejectBlock) {
        do {
            let authToken = GetSdkConfig.getAuthToken(config: config)
            let idenfySettingsV2 = GetSdkConfig.getIdenfySettingsFromConfig(config: config, authToken: authToken)
            SdkVersionManager.platformWrapper = "reactnative"
            let idenfyController = IdenfyController.shared
            idenfyController.initializeIdenfySDKV2WithManual(idenfySettingsV2: idenfySettingsV2)
            
            let idenfyVC = idenfyController.instantiateNavigationController()
            
            idenfyVC.modalPresentationStyle = .fullScreen
            
            UIApplication.shared.windows.first?.rootViewController?.present(idenfyVC, animated: true)
            
            handleSdkCallbacks(idenfyController: idenfyController, resolver: resolve)
            
        } catch let error as NSError {
            reject("error", error.domain, error)
            return
        } catch {
            reject("error", "Unexpected error. Verify that config is structured correctly.", error)
            return
        }
    }
    
    private func handleSdkCallbacks(idenfyController: IdenfyController, resolver resolve: @escaping RCTPromiseResolveBlock) {
        idenfyController.handleIdenfyCallbacksWithManualResults(idenfyIdentificationResult: {
            idenfyIdentificationResult
            in
            let response = NativeResponseToReactNativeResponseMapper.map(o: idenfyIdentificationResult)
            resolve(response)
        })
    }
    
  @MainActor private func runFaceReauth(withConfig config: NSDictionary,
                               resolver resolve: @escaping RCTPromiseResolveBlock,
                               rejecter reject: @escaping RCTPromiseRejectBlock) {
        do {
            let authToken = GetSdkConfig.getAuthToken(config: config)
            let immediateRedirect = GetSdkConfig.getImmediateRedirectFromConfig(config: config)
            let idenfyFaceAuthUISettings = GetSdkConfig.getFaceAuthSettingsFromConfig(config: config)
            SdkVersionManager.platformWrapper = "reactnative"
            let idenfyController = IdenfyController.shared
            let faceReauthenticationInitialization = FaceAuthenticationInitialization(authenticationToken: authToken, withImmediateRedirect: immediateRedirect, idenfyFaceAuthUISettings: idenfyFaceAuthUISettings)
            idenfyController.initializeFaceAuthentication(faceAuthenticationInitialization: faceReauthenticationInitialization)
            
            let idenfyVC = idenfyController.instantiateNavigationController()
            
            idenfyVC.modalPresentationStyle = .fullScreen
            
            UIApplication.shared.windows.first?.rootViewController?.present(idenfyVC, animated: true)
            
            handleFaceReauthSdkCallbacks(idenfyController: idenfyController, resolver: resolve)
            
        } catch let error as NSError {
            reject("error", error.domain, error)
            return
        } catch {
            reject("error", "Unexpected error. Verify that config is structured correctly.", error)
            return
        }
    }
    
    private func handleFaceReauthSdkCallbacks(idenfyController: IdenfyController, resolver resolve: @escaping RCTPromiseResolveBlock) {
        idenfyController.handleIdenfyCallbacksForFaceAuthentication(faceAuthenticationResult: {
            faceAuthenticationResult
            in
            let response = NativeResponseToReactNativeResponseMapper.mapFaceReauth(o: faceAuthenticationResult)
            resolve(response)
        })
    }

    @objc(startRequestUpdate:withResolver:withRejecter:)
    func startRequestUpdate(_ config: NSDictionary,
                            resolve: @escaping RCTPromiseResolveBlock,
                            reject: @escaping RCTPromiseRejectBlock) {
        DispatchQueue.main.async {
            self.runRequestUpdate(withConfig: config, resolver: resolve, rejecter: reject)
        }
    }

    @MainActor private func runRequestUpdate(withConfig config: NSDictionary,
                                             resolver resolve: @escaping RCTPromiseResolveBlock,
                                             rejecter reject: @escaping RCTPromiseRejectBlock) {
        do {
            let authToken = GetSdkConfig.getAuthToken(config: config)
            let idenfySettingsV2 = GetSdkConfig.getIdenfySettingsFromConfig(config: config, authToken: authToken)
            SdkVersionManager.platformWrapper = "reactnative"
            let idenfyController = IdenfyController.shared
            idenfyController.initializeIdenfySDKV2WithManual(idenfySettingsV2: idenfySettingsV2)

            let idenfyVC = idenfyController.instantiateNavigationController()

            idenfyVC.modalPresentationStyle = .fullScreen

            UIApplication.shared.windows.first?.rootViewController?.present(idenfyVC, animated: true)

            handleRequestUpdateSdkCallbacks(idenfyController: idenfyController, resolver: resolve)

        } catch let error as NSError {
            reject("error", error.domain, error)
            return
        } catch {
            reject("error", "Unexpected error. Verify that config is structured correctly.", error)
            return
        }
    }

    private func handleRequestUpdateSdkCallbacks(idenfyController: IdenfyController, resolver resolve: @escaping RCTPromiseResolveBlock) {
        idenfyController.handleIdenfyCallbacksForRequestUpdate(requestUpdateResult: {
            informationUpdateStatus
            in
            let response = NativeResponseToReactNativeResponseMapper.mapRequestUpdate(o: informationUpdateStatus)
            resolve(response)
        })
    }

    @objc(startBankCardVerification:withResolver:withRejecter:)
    func startBankCardVerification(_ config: NSDictionary,
                                   resolve: @escaping RCTPromiseResolveBlock,
                                   reject: @escaping RCTPromiseRejectBlock) {
        DispatchQueue.main.async {
            self.runBankCardVerification(withConfig: config, resolver: resolve, rejecter: reject)
        }
    }

    @MainActor private func runBankCardVerification(withConfig config: NSDictionary,
                                                     resolver resolve: @escaping RCTPromiseResolveBlock,
                                                     rejecter reject: @escaping RCTPromiseRejectBlock) {
        do {
            let authToken = GetSdkConfig.getAuthToken(config: config)
            let immediateRedirect = GetSdkConfig.getImmediateRedirectFromConfig(config: config)

            let idenfyBankCardVerificationUISettings = IdenfyBankCardVerificationUISettings()
            if let bcvUISettings = config["idenfyBankCardVerificationUISettings"] as? NSDictionary {
                if let colorSchemeMap = bcvUISettings["idenfyColorScheme"] as? [String: Any] {
                    GetSdkConfig.decodeColorScheme(colorSchemeMap)
                }
                idenfyBankCardVerificationUISettings.idenfyLogoSettings = GetSdkConfig.decodeLogoSettings(bcvUISettings["idenfyLogoSettings"] as? [String: Any])
            }

            SdkVersionManager.platformWrapper = "reactnative"
            let idenfyController = IdenfyController.shared
            let bankCardVerificationInitialization = BankCardVerificationInitialization(bankCardVerificationToken: authToken, withImmediateRedirect: immediateRedirect, idenfyBankCardVerificationUISettings: idenfyBankCardVerificationUISettings)
            idenfyController.initializeBankCardVerification(bankCardVerificationInitialization: bankCardVerificationInitialization)

            let idenfyVC = idenfyController.instantiateNavigationController()
            idenfyVC.modalPresentationStyle = .fullScreen
            UIApplication.shared.windows.first?.rootViewController?.present(idenfyVC, animated: true)

            handleBankCardVerificationSdkCallbacks(idenfyController: idenfyController, resolver: resolve)

        } catch let error as NSError {
            reject("error", error.domain, error)
            return
        } catch {
            reject("error", "Unexpected error. Verify that config is structured correctly.", error)
            return
        }
    }

    private func handleBankCardVerificationSdkCallbacks(idenfyController: IdenfyController, resolver resolve: @escaping RCTPromiseResolveBlock) {
        idenfyController.handleIdenfyCallbacksForBankCardVerification(bankCardVerificationResult: {
            bankCardVerificationResult
            in
            let response = NativeResponseToReactNativeResponseMapper.mapBankCardVerification(o: bankCardVerificationResult)
            resolve(response)
        })
    }
}
