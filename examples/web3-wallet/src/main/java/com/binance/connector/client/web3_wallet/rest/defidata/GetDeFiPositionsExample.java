package com.binance.connector.client.web3_wallet.rest.defidata;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.JSON;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.GetDeFiPositionsRequest;
import com.binance.connector.client.web3_wallet.rest.model.GetDeFiPositionsResponse;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/** API examples for DefiDataApi */
public class GetDeFiPositionsExample {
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
     * Get DeFi Positions
     *
     * <p>Query DeFi positions for one or more wallet addresses across the supported chains. Returns
     * protocol-level position summaries with token breakdowns. Optionally filter by specific chains
     * via &#x60;binanceChainIds&#x60;; when omitted, positions across all supported chains are
     * returned. Position coverage is wider than the protocol list used by data queries and
     * transaction building — see Supported Chains &amp; Protocols for the difference.
     *
     * @throws ApiException if the Api call fails
     */
    public void getDeFiPositionsExample() throws ApiException {
        GetDeFiPositionsRequest getDeFiPositionsRequest = new GetDeFiPositionsRequest();
        getDeFiPositionsRequest.addresses(
                JSON.deserialize(
                        "[\"0x66faa5ded68cc83a71bc172fb03c17a6bcb32f7a\"]",
                        new TypeToken<List<String>>() {}.getType()));
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<GetDeFiPositionsResponse> response =
                getApi().getDeFiPositions(getDeFiPositionsRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
