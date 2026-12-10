package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.BuildDeFiRedeemTransactionRequest;
import com.binance.connector.client.web3_wallet.rest.model.BuildDeFiRedeemTransactionResponse;

/** API examples for DefiTransactionApi */
public class BuildDeFiRedeemTransactionExample {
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
     * Build DeFi Redeem Transaction
     *
     * <p>Build the unsigned transaction calldata for a DeFi redeem / withdraw. Returns an ordered
     * &#x60;dataList&#x60; (typically &#x60;[REDEEM]&#x60; or &#x60;[APPROVE, REDEEM]&#x60;).
     * **Redeem amount is decided by exactly one of &#x60;ratio&#x60; or &#x60;token&#x60;**
     * (mutually exclusive): - &#x60;ratio&#x60; omitted / blank → **exact-amount redeem**: the
     * amount comes from &#x60;token&#x60; (&#x60;tokenAddress&#x60; + &#x60;amount&#x60;); the
     * position is *not* queried. &#x60;token&#x60; is required in this mode (omitting
     * &#x60;token&#x60;, or leaving &#x60;amount&#x60; blank, is rejected with &#x60;40001&#x60;,
     * &#x60;Parameter error&#x60;; both &#x60;ratio&#x60; and &#x60;token&#x60; absent is also
     * rejected with &#x60;40001&#x60;). - &#x60;ratio&#x60; present → **proportional redeem**: must
     * parse as a decimal in &#x60;(0, 1]&#x60;. The service queries the user&#39;s on-chain
     * position under &#x60;investmentId&#x60; and scales each token&#39;s amount by
     * &#x60;ratio&#x60; (floored to the token&#39;s decimals).
     * &#x60;ratio&#x3D;\&quot;1\&quot;&#x60; is a full (max) redeem. In this mode &#x60;token&#x60;
     * is **ignored** — the output tokens and amounts are derived from the position.
     * &#x60;slippageBps&#x60; is the slippage tolerance in basis points (e.g. &#x60;300&#x60;
     * &#x3D; 3%). The caller does NOT pass &#x60;binanceChainId&#x60; — resolved from
     * &#x60;investmentId&#x60;. Set &#x60;simulate&#x3D;true&#x60; to also receive
     * &#x60;preview&#x60;. The response also carries &#x60;redeemDelayDays&#x60; — the redeem
     * waiting period as a &#x60;[min, max]&#x60; day pair (e.g.
     * &#x60;[\&quot;7\&quot;,\&quot;10\&quot;]&#x60; &#x3D; 7–10 days, &#x60;[]&#x60; &#x3D;
     * instant). The wait starts after the redeem tx is confirmed on-chain. See the
     * &#x60;redeemDelayDays&#x60; field on &#x60;DefiTxResponse&#x60;.
     *
     * @throws ApiException if the Api call fails
     */
    public void buildDeFiRedeemTransactionExample() throws ApiException {
        BuildDeFiRedeemTransactionRequest buildDeFiRedeemTransactionRequest =
                new BuildDeFiRedeemTransactionRequest();
        buildDeFiRedeemTransactionRequest.address("0x1234567890123456789012345678901234567890");
        buildDeFiRedeemTransactionRequest.investmentId(
                "10ab3e25d9f0b72f1f912b5d611f825bec495a74f2e1b25d8bba5fd2e56fb283");
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<BuildDeFiRedeemTransactionResponse> response =
                getApi().buildDeFiRedeemTransaction(
                                buildDeFiRedeemTransactionRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
