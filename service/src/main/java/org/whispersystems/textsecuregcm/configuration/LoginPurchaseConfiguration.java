/*
 * Copyright 2026 Signal Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */
package org.whispersystems.textsecuregcm.configuration;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.Duration;

/// Configuration for one-time Pirtch Login purchases
///
/// @param playProductId     the Google Play Billing productId clients should purchase to obtain a Pirtch Login
/// @param playOptionId      the Google Play Billing optionId clients should purchase to obtain a Pirtch Login
/// @param appStoreProductId the App Store productId clients should purchase to obtain a Pirtch Login
public record LoginPurchaseConfiguration(
    @NotEmpty String playProductId,
    @NotEmpty String playOptionId,
    @NotEmpty String appStoreProductId) {}
