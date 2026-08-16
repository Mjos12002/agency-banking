package com.example.smsgateway.contract

// IMessageListenerInterface is used for processing the message
interface IMessageListenerInterface {
    fun messageReceived(message: String?)
}