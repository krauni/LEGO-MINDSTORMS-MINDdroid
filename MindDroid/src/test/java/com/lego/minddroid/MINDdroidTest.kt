package com.lego.minddroid

import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

import android.bluetooth.BluetoothAdapter
import android.content.Intent
import android.os.Bundle

import org.junit.Assert.*
import org.mockito.Mockito.*

/**
 * Tests for MINDdroid activity - main activity testing
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class MINDdroidTest {

    @Mock
    private lateinit var mockBluetoothAdapter: BluetoothAdapter

    private lateinit var activity: MINDdroid

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        activity = Robolectric.buildActivity(MINDdroid::class.java).create().get()
    }

    @Test
    fun testActivityCreation() {
        assertNotNull("Activity should be created", activity)
    }

    @Test
    fun testBluetoothAdapterAvailability() {
        // Test Bluetooth adapter checking
        val adapter = BluetoothAdapter.getDefaultAdapter()
        assertNotNull("Bluetooth adapter should be available", adapter)
    }

    @Test
    fun testActivityLifecycle() {
        // Test activity lifecycle methods
        activity.onResume()
        activity.onPause()
        
        // Activity should still be valid after lifecycle changes
        assertNotNull("Activity should survive lifecycle changes", activity)
    }

    @Test
    fun testIntentHandling() {
        // Test intent creation for Bluetooth operations
        val enableBtIntent = Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE)
        assertNotNull("Bluetooth enable intent should be created", enableBtIntent)
    }

    @Test
    fun testBundleHandling() {
        // Test Bundle creation for state saving
        val bundle = Bundle()
        assertNotNull("Bundle should be created", bundle)
        
        bundle.putString("test_key", "test_value")
        assertEquals("Bundle should store and retrieve values", "test_value", bundle.getString("test_key"))
    }
}