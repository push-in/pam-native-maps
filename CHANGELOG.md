# Changelog

## 0.3.0 - 2026-12-09

### Changed

- Android: the plugin no longer declares `ACCESS_FINE_LOCATION` and `ACCESS_COARSE_LOCATION`. Its manifest is merged
  into every app that installs it, so an app that only shows markers declared precise location, and from 2027-01-27
  Google Play asks every app that declares `ACCESS_FINE_LOCATION` to justify it. Only `showUserLocation()` uses
  location.
- The "my location" layer turns on with either permission granted; it required `ACCESS_FINE_LOCATION` before, so a
  user who granted only approximate location never saw it.
- `showUserLocation()` in an app that declares neither permission sends an `Error` event that names the line to add,
  instead of a layer that stays off without a word.

### Migration

An app that calls `showUserLocation()` adds to `android.permissions` in `pam-native.json`:

```json
"android.permission.ACCESS_COARSE_LOCATION"
```

and `"android.permission.ACCESS_FINE_LOCATION"` as well if it needs precise location (with the Play Console
declaration). Apps that do not show the user's location need nothing, and lose two permissions.

## 0.2.1 - 2026-12-08

- Installs with PAM Native 1.x: `pushinbr/pam-native` accepts `^0.8 || ^0.9 || ^0.10 || ^1.0`,
  and the plugin manifest accepts cores below 2.0.0. No code change since 0.2.0.

## 0.2.0 - 2026-08-23

- Supports PAM Native 0.8 on PHP 8.5.

## 0.1.0 - 2026-08-01

- Initial public release of the documented PAM Native package contract.
- Add bounded input validation, sequential integer protocol enums, automated
  package tests, and PHP 8.4/8.5 continuous integration.

