package com.example.servicemodequick

import android.annotation.SuppressLint
import android.graphics.drawable.Icon
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

abstract class BaseCodeTile(
    private val code: String,
    private val reqCode: Int,
    private val tileLabel: String
) : TileService() {

    override fun onStartListening() {
        qsTile?.apply {
            state = Tile.STATE_INACTIVE
            label = tileLabel
            icon = Icon.createWithResource(this@BaseCodeTile, R.drawable.ic_tile)
            updateTile()
        }
    }

    @SuppressLint("StartActivityAndCollapseDeprecated")
    override fun onClick() {
        if (ServiceCodes.isAtLeast34) {
            startActivityAndCollapse(ServiceCodes.trampoline(this, code, reqCode))
        } else {
            startActivityAndCollapse(ServiceCodes.trampolineIntent(this, code))
        }
    }
}

class BandTileService : BaseCodeTile(ServiceCodes.BAND_LOCK, 1, "Khóa band")
class ServiceTileService : BaseCodeTile(ServiceCodes.SERVICE_MODE, 2, "Service mode")
