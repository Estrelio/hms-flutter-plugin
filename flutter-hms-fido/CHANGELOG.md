## 6.3.0+306 (Estrelio fork)

* Android: an activity result is read only while a FIDO2 call of this plugin waits for one. Before, every cancelled activity in the app, other plugins' included, reached a reply that did not exist or had been sent.
* Android: dismissing the FIDO2 screen is the error code `CANCELLED`.
* Removed BioAuthn (`HmsBioAuthnManager`, `HmsBioAuthnPrompt`, `HmsFaceManager`) with its dependency `fido-bioauthn-androidx`, which adds the camera, face recognition and biometric permissions to every app that uses the plugin. Removed the example, which uses it.

## 6.3.0+306

- Made the plugin compatible with Gradle 9 / AGP 9

- Relaxed the Dart SDK constraint to support Dart 3.x..

## 6.3.0+305

* Updated to newest sdk version.

## 6.3.0+304

* Updated to newest sdk version.

## 6.1.0+301

* Nullsafety migration.
* Updated to newest sdk version.

## 5.0.5+305

* Updated HMSLogger.

## 5.0.5+304

* Initial release
