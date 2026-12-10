package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.GetClaimSignRequestsRequest;
import com.binance.connector.client.web3_wallet.rest.model.GetClaimSignRequestsResponse;

/** API examples for DefiTransactionApi */
public class GetClaimSignRequestsExample {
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
     * Get Claim Sign Requests
     *
     * <p>Some claims require the wallet address to sign a message before &#x60;/claim&#x60; can
     * build the transaction. This endpoint returns the message(s) to sign. Call it **before**
     * &#x60;/claim&#x60; with the same claim fields, then use the returned
     * &#x60;signRequests&#x60;: - Empty array: no signature is needed — call &#x60;/claim&#x60;
     * directly. - Non-empty: sign each &#x60;payload&#x60;, then pass the results to
     * &#x60;/claim&#x60; in &#x60;signatures&#x60;, in the same order and count.
     * &#x60;signType&#x60; selects the signature scheme: &#x60;EIP191&#x60; →
     * &#x60;personal_sign&#x60;; &#x60;EIP712&#x60; → &#x60;eth_signTypedData_v4&#x60; over the
     * full typed-data JSON string. The signature must come from the claim &#x60;address&#x60;.
     * Currently only &#x60;EIP191&#x60; requests are issued; &#x60;EIP712&#x60; is reserved for
     * future protocols but already supported. Currently this applies to Lista DAO emission rewards
     * on BNB Smart Chain (&#x60;claimType&#x3D;REWARD_PROTOCOL&#x60;,
     * &#x60;defiProtocolId&#x3D;helio&#x60;, &#x60;binanceChainId&#x3D;56&#x60;). All other claims
     * return an empty array. Do not modify &#x60;payload&#x60; or &#x60;ticket&#x60;. A ticket
     * expires about 10 minutes after issue (server-configurable); if it expires before you call
     * &#x60;/claim&#x60;, call this endpoint again for a fresh sign request. A malformed signature,
     * or one not produced by the claim &#x60;address&#x60;, returns &#x60;40453&#x60;; missing /
     * expired signatures, or ones that do not match the sign request, return &#x60;40489&#x60;. See
     * the Integration Flow for a signing example. This endpoint only returns messages to sign — it
     * builds no transaction.
     *
     * @throws ApiException if the Api call fails
     */
    public void getClaimSignRequestsExample() throws ApiException {
        GetClaimSignRequestsRequest getClaimSignRequestsRequest = new GetClaimSignRequestsRequest();
        getClaimSignRequestsRequest.address("0x1234567890123456789012345678901234567890");
        getClaimSignRequestsRequest.claimType(GetClaimSignRequestsRequest.ClaimTypeEnum.LP_FEE);
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<GetClaimSignRequestsResponse> response =
                getApi().getClaimSignRequests(getClaimSignRequestsRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
