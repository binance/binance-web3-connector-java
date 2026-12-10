package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.BuildDeFiDepositTransactionRequest;
import com.binance.connector.client.web3_wallet.rest.model.BuildDeFiDepositTransactionResponse;

/** API examples for DefiTransactionApi */
public class BuildDeFiDepositTransactionExample {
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
     * Build DeFi Deposit Transaction
     *
     * <p>Build the unsigned transaction calldata for a DeFi deposit / stake. Returns an ordered
     * &#x60;dataList&#x60; (typically &#x60;[APPROVE, DEPOSIT]&#x60;, or &#x60;[DEPOSIT]&#x60; when
     * the allowance is already sufficient) for the caller to sign and broadcast. The caller does
     * NOT pass &#x60;binanceChainId&#x60; — the service resolves it from &#x60;investmentId&#x60;.
     * Set &#x60;simulate&#x3D;true&#x60; to also receive a &#x60;preview&#x60; (projected balance
     * change, estimated gas, and lending health-factor change) without broadcasting.
     *
     * @throws ApiException if the Api call fails
     */
    public void buildDeFiDepositTransactionExample() throws ApiException {
        BuildDeFiDepositTransactionRequest buildDeFiDepositTransactionRequest =
                new BuildDeFiDepositTransactionRequest();
        buildDeFiDepositTransactionRequest.address("0x1234567890123456789012345678901234567890");
        buildDeFiDepositTransactionRequest.investmentId(
                "10ab3e25d9f0b72f1f912b5d611f825bec495a74f2e1b25d8bba5fd2e56fb283");
        buildDeFiDepositTransactionRequest.token(null);
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<BuildDeFiDepositTransactionResponse> response =
                getApi().buildDeFiDepositTransaction(
                                buildDeFiDepositTransactionRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
