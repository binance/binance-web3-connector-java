package com.binance.connector.client.web3_wallet.rest.defidata;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.ListDeFiInvestmentsRequest;
import com.binance.connector.client.web3_wallet.rest.model.ListDeFiInvestmentsResponse;

/** API examples for DefiDataApi */
public class ListDeFiInvestmentsExample {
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
     * List DeFi Investments
     *
     * <p>List available DeFi investment products. Filter by protocol, chain, investment type, or
     * contract address. Results are paginated and sortable.
     *
     * @throws ApiException if the Api call fails
     */
    public void listDeFiInvestmentsExample() throws ApiException {
        ListDeFiInvestmentsRequest listDeFiInvestmentsRequest = new ListDeFiInvestmentsRequest();
        listDeFiInvestmentsRequest.investType(ListDeFiInvestmentsRequest.InvestTypeEnum.Earn);
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<ListDeFiInvestmentsResponse> response =
                getApi().listDeFiInvestments(listDeFiInvestmentsRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
