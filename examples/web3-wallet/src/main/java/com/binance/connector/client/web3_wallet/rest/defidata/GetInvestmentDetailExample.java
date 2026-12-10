package com.binance.connector.client.web3_wallet.rest.defidata;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.GetInvestmentDetailRequest;
import com.binance.connector.client.web3_wallet.rest.model.GetInvestmentDetailResponse;

/** API examples for DefiDataApi */
public class GetInvestmentDetailExample {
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
     * Get Investment Detail
     *
     * <p>Get detailed information for a specific DeFi investment product, including APY, TVL,
     * supported tokens (asset / reward / LP / borrow), pool address, fee rate, and investability.
     *
     * @throws ApiException if the Api call fails
     */
    public void getInvestmentDetailExample() throws ApiException {
        GetInvestmentDetailRequest getInvestmentDetailRequest = new GetInvestmentDetailRequest();
        getInvestmentDetailRequest.investmentId(
                "fc546857d03bf5f7ca15d01c564c8430599f6fd8ec3c2dda0119b8a7e7e793e8");
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<GetInvestmentDetailResponse> response =
                getApi().getInvestmentDetail(getInvestmentDetailRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
