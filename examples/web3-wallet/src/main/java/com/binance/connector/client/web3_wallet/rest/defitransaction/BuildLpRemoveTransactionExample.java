package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.BuildLpRemoveTransactionRequest;
import com.binance.connector.client.web3_wallet.rest.model.BuildLpRemoveTransactionResponse;

/** API examples for DefiTransactionApi */
public class BuildLpRemoveTransactionExample {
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
     * Build LP Remove Transaction
     *
     * <p>Build the unsigned transaction calldata for removing liquidity. Removal is by
     * &#x60;nftId&#x60; + &#x60;ratio&#x60; (range &#x60;(0, 1]&#x60;) — no &#x60;tokenList&#x60;
     * is needed; the per-token amounts are derived from the on-chain position. Returns an ordered
     * &#x60;dataList&#x60; (typically &#x60;[LP_REMOVE]&#x60;). &#x60;slippageBps&#x60; is the
     * LP-leg slippage tolerance in basis points. The caller does NOT pass
     * &#x60;binanceChainId&#x60; — resolved from &#x60;investmentId&#x60;.
     *
     * @throws ApiException if the Api call fails
     */
    public void buildLpRemoveTransactionExample() throws ApiException {
        BuildLpRemoveTransactionRequest buildLpRemoveTransactionRequest =
                new BuildLpRemoveTransactionRequest();
        buildLpRemoveTransactionRequest.address("0x1234567890123456789012345678901234567890");
        buildLpRemoveTransactionRequest.investmentId(
                "6a3522eee3f2fc4fa9cc1273603429ba95ebd9ff4d33fad8a14d39b9a0a6ce3a");
        buildLpRemoveTransactionRequest.nftId("123456");
        buildLpRemoveTransactionRequest.ratio("1");
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<BuildLpRemoveTransactionResponse> response =
                getApi().buildLpRemoveTransaction(
                                buildLpRemoveTransactionRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
