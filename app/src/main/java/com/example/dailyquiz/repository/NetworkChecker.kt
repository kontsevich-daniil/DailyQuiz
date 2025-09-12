package com.example.dailyquiz.repository

interface NetworkChecker {
    fun isNetworkAvailable(): Boolean
}