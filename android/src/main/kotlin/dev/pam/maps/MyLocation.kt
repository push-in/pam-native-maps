package dev.pam.maps

import android.Manifest

/** What the "my location" layer of a map does with what the app declared and the user granted. */
internal enum class MyLocationLayer { Off, On, NotDeclared }

/**
 * The plugin declares no location permission (0.3.0): its manifest reaches every
 * app, and Google Play asks apps that declare ACCESS_FINE_LOCATION to justify it.
 * An app that shows the layer opts in through `android.permissions` in
 * pam-native.json, with ACCESS_COARSE_LOCATION (approximate) and, for precise
 * location, ACCESS_FINE_LOCATION. Either one, once granted, turns the layer on.
 */
internal object MyLocation {
    val permissions = listOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)

    const val NOT_DECLARED = "MapView::showUserLocation() needs android.permission.ACCESS_COARSE_LOCATION " +
        "(and android.permission.ACCESS_FINE_LOCATION for precise location) in \"android.permissions\" of pam-native.json"

    fun layer(requested: Boolean, declared: (String) -> Boolean, granted: (String) -> Boolean): MyLocationLayer = when {
        !requested -> MyLocationLayer.Off
        permissions.none(declared) -> MyLocationLayer.NotDeclared
        permissions.any(granted) -> MyLocationLayer.On
        else -> MyLocationLayer.Off
    }
}
