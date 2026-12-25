package com.example.fundmatch.config;

import com.stripe.Stripe;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StripeConfig {
    public StripeConfig() {
        Stripe.apiKey = "sk_test";
    }
}
