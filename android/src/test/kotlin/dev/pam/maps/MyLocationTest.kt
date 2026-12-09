package dev.pam.maps

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MyLocationTest {
    private val fine = "android.permission.ACCESS_FINE_LOCATION"
    private val coarse = "android.permission.ACCESS_COARSE_LOCATION"
    private val nothing = { _: String -> false }

    @Test
    fun aMapThatDoesNotAskForTheLayerNeverLooksAtPermissions() {
        val untouched = { _: String -> throw AssertionError("permissions were read") }
        assertEquals(MyLocationLayer.Off, MyLocation.layer(false, untouched, untouched))
    }

    @Test
    fun theApproximatePermissionAloneTurnsTheLayerOn() {
        val declared = setOf(coarse)
        assertEquals(MyLocationLayer.On, MyLocation.layer(true, declared::contains, declared::contains))
    }

    @Test
    fun thePreciseOneTurnsItOnToo() {
        val both = setOf(fine, coarse)
        assertEquals(MyLocationLayer.On, MyLocation.layer(true, both::contains, setOf(fine)::contains))
        assertEquals(MyLocationLayer.On, MyLocation.layer(true, both::contains, setOf(coarse)::contains))
    }

    @Test
    fun aDeclaredPermissionTheUserHasNotGrantedKeepsTheLayerOffWithoutAnError() {
        assertEquals(MyLocationLayer.Off, MyLocation.layer(true, setOf(coarse)::contains, nothing))
    }

    @Test
    fun anAppThatDeclaresNeitherGetsTheErrorThatNamesTheLines() {
        assertEquals(MyLocationLayer.NotDeclared, MyLocation.layer(true, nothing, nothing))
        assertTrue(MyLocation.NOT_DECLARED.contains(coarse))
        assertTrue(MyLocation.NOT_DECLARED.contains(fine))
        assertTrue(MyLocation.NOT_DECLARED.contains("\"android.permissions\" of pam-native.json"))
    }
}
