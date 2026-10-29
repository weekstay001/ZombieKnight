package com.example.zombieknight.game

import androidx.lifecycle.viewmodel.CreationExtras

enum class Type {
    EMPTY,
    DIRT,
    GROUND,
    LEFT_PLATFORM,
    CENTER_PLATFORM,
    RIGHT_PLATFORM



}

class Tile(pos: Vec2, val type: Type):
        Entity(Vec2(32F, 32F)){
    val isPlatform get() = type != Type.DIRT && type != Type.EMPTY
             init {
                 showTexture("")
                 setTopLeft(pos)
             }

}