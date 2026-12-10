package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.JSON;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.BuildLpAddTransactionRequest;
import com.binance.connector.client.web3_wallet.rest.model.BuildLpAddTransactionRequestTokenListInner;
import com.binance.connector.client.web3_wallet.rest.model.BuildLpAddTransactionResponse;
import com.google.gson.reflect.TypeToken;
import jakarta.validation.Valid;
import java.util.List;

/** API examples for DefiTransactionApi */
public class BuildLpAddTransactionExample {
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
     * Build LP Add Transaction
     *
     * <p>Build the unsigned transaction calldata for adding liquidity. &#x60;tokenList&#x60;
     * supports multiple tokens. Returns an ordered &#x60;dataList&#x60; (typically &#x60;[APPROVE,
     * LP_ADD]&#x60;). **Tick range source (provide exactly one group)**: 1. &#x60;nftId&#x60; —
     * append to an existing LP position (reuses its range). 2. &#x60;priceRange&#x60; — percentage
     * band (e.g. &#x60;\&quot;5\&quot;&#x60; &#x3D; ±5%) for a new position. 3.
     * &#x60;tickLower&#x60; + &#x60;tickUpper&#x60; — explicit raw &#x60;int24&#x60; pair for a new
     * position. **Rules**: - If more than one group is supplied, only the highest-priority one
     * above is used and the others are silently ignored (priority: &#x60;nftId&#x60; &gt;
     * &#x60;priceRange&#x60; &gt; explicit tick pair). - If none is supplied, the request is
     * rejected (&#x60;40453&#x60;). - &#x60;tickLower&#x60; / &#x60;tickUpper&#x60; are raw
     * &#x60;int24&#x60; values and MUST be aligned to the pool&#39;s &#x60;tickSpacing&#x60;,
     * otherwise the request is rejected (&#x60;40453&#x60;). - The caller does NOT pass
     * &#x60;binanceChainId&#x60; — resolved from &#x60;investmentId&#x60;.
     *
     * @throws ApiException if the Api call fails
     */
    public void buildLpAddTransactionExample() throws ApiException {
        BuildLpAddTransactionRequest buildLpAddTransactionRequest =
                new BuildLpAddTransactionRequest();
        buildLpAddTransactionRequest.address("0x1234567890123456789012345678901234567890");
        buildLpAddTransactionRequest.investmentId(
                "6a3522eee3f2fc4fa9cc1273603429ba95ebd9ff4d33fad8a14d39b9a0a6ce3a");
        buildLpAddTransactionRequest.tokenList(
                JSON.deserialize(
                        "[{\"tokenAddress\":\"0x55d398326f99059fF775485246999027B3197955\",\"amount\":\"10\"},{\"tokenAddress\":\"0xf1686b0b45114bcec963b139344a54cefae09a58\",\"amount\":\"20\"}]",
                        new TypeToken<
                                List<
                                        @Valid
                                        BuildLpAddTransactionRequestTokenListInner>>() {}.getType()));
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<BuildLpAddTransactionResponse> response =
                getApi().buildLpAddTransaction(buildLpAddTransactionRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
