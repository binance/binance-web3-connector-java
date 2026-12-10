package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.CalculateLpAddPairedAmountsRequest;
import com.binance.connector.client.web3_wallet.rest.model.CalculateLpAddPairedAmountsResponse;

/** API examples for DefiTransactionApi */
public class CalculateLpAddPairedAmountsExample {
    private Web3WalletRestApi api;

    public Web3WalletRestApi getApi() {
        if (api == null) {
            ClientConfiguration clientConfiguration =
                    Web3WalletRestApiUtil.getClientConfiguration();
            SignatureConfiguration signatureConfiguration = new SignatureConfiguration();
            signatureConfiguration.setApiKey("apiKey");
            signatureConfiguration.setSecretKey("secretKey");
            clientConfiguration.setSignatureConfiguration(signatureConfiguration);
            api = new Web3WalletRestApi(clientConfiguration);
        }
        return api;
    }

    /**
     * Calculate LP Add Paired Amounts
     *
     * <p>Given a single input token, calculate the paired token amount needed for an LP add. This
     * is a **pure computation endpoint** — it does not touch the chain and does not deduct any fee.
     * Use it before &#x60;/transaction/lp-add&#x60; to size the paired token when only one side is
     * supplied. Tick range source rules are the same as &#x60;/lp-add&#x60; — provide exactly one
     * group: &#x60;nftId&#x60; (existing position), &#x60;priceRange&#x60;, or
     * &#x60;tickLower&#x60;+&#x60;tickUpper&#x60;. - If more than one group is supplied, only the
     * highest-priority one is used and the others are silently ignored (priority: &#x60;nftId&#x60;
     * &gt; &#x60;priceRange&#x60; &gt; explicit tick pair). - If none is supplied, the request is
     * rejected. - The caller does NOT pass &#x60;binanceChainId&#x60; — resolved from
     * &#x60;investmentId&#x60;.
     *
     * @throws ApiException if the Api call fails
     */
    public void calculateLpAddPairedAmountsExample() throws ApiException {
        CalculateLpAddPairedAmountsRequest calculateLpAddPairedAmountsRequest =
                new CalculateLpAddPairedAmountsRequest();
        calculateLpAddPairedAmountsRequest.address("0x1234567890123456789012345678901234567890");
        calculateLpAddPairedAmountsRequest.investmentId(
                "6a3522eee3f2fc4fa9cc1273603429ba95ebd9ff4d33fad8a14d39b9a0a6ce3a");
        calculateLpAddPairedAmountsRequest.inputToken(null);
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<CalculateLpAddPairedAmountsResponse> response =
                getApi().calculateLpAddPairedAmounts(
                                calculateLpAddPairedAmountsRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
