package com.binance.connector.client.web3_wallet.rest.defidata;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.GetProtocolDetailRequest;
import com.binance.connector.client.web3_wallet.rest.model.GetProtocolDetailResponse;

/** API examples for DefiDataApi */
public class GetProtocolDetailExample {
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
     * Get Protocol Detail
     *
     * <p>Get detailed information for a specific DeFi protocol, including description, highlights,
     * CertiK security scores, team, fundraising, social links, and FAQ.
     *
     * @throws ApiException if the Api call fails
     */
    public void getProtocolDetailExample() throws ApiException {
        GetProtocolDetailRequest getProtocolDetailRequest = new GetProtocolDetailRequest();
        getProtocolDetailRequest.defiProtocolId("pancakeswap3");
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<GetProtocolDetailResponse> response =
                getApi().getProtocolDetail(getProtocolDetailRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
