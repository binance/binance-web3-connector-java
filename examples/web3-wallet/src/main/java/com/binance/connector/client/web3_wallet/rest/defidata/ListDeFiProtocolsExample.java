package com.binance.connector.client.web3_wallet.rest.defidata;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.DefiDataApi;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.ListDeFiProtocolsRequest;
import com.binance.connector.client.web3_wallet.rest.model.ListDeFiProtocolsResponse;

/** API examples for DefiDataApi */
public class ListDeFiProtocolsExample {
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
     * List DeFi Protocols
     *
     * <p>List supported DeFi protocols with optional filtering by chain and investment type.
     * Results are paginated and sortable.
     *
     * @throws ApiException if the Api call fails
     */
    public void listDeFiProtocolsExample() throws ApiException {
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ListDeFiProtocolsRequest listDeFiProtocolsRequest = new ListDeFiProtocolsRequest();
        DefiDataApi.ListDeFiProtocolsRequest request = new DefiDataApi.ListDeFiProtocolsRequest();
        ApiResponse<ListDeFiProtocolsResponse> response = getApi().listDeFiProtocols(request);
        System.out.println(response.getData());
    }
}
