package com.example.smsgateway.broadcastreceiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.SmsMessage
import android.util.Log
import android.widget.Toast
import com.example.smsgateway.contract.IMessageListenerInterface

//MessageBroadcastReceiver is a class used to process the received messages
class MessageBroadcastReceiver: BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            // Extract SMS messages from the Intent
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            for (message in messages) {
                val sender = message.displayOriginatingAddress
                val body = message.messageBody

                Log.d("SmsReceiver", "SMS from: $sender, Message: $body")
                Toast.makeText(context, "SMS from $sender: $body", Toast.LENGTH_LONG).show()
            }
        }
    }

}