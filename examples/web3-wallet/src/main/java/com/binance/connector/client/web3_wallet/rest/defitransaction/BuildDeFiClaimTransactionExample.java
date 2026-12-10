package com.binance.connector.client.web3_wallet.rest.defitransaction;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.web3_wallet.rest.Web3WalletRestApiUtil;
import com.binance.connector.client.web3_wallet.rest.api.Web3WalletRestApi;
import com.binance.connector.client.web3_wallet.rest.model.BuildDeFiClaimTransactionRequest;
import com.binance.connector.client.web3_wallet.rest.model.BuildDeFiClaimTransactionResponse;

/** API examples for DefiTransactionApi */
public class BuildDeFiClaimTransactionExample {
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
     * Build DeFi Claim Transaction
     *
     * <p>Build the unsigned claim calldata for one of four claim types — see
     * &#x60;DefiClaimType&#x60; for which companion fields each type requires **and which protocol
     * constraints apply** (e.g. &#x60;REWARD_PROTOCOL&#x60; supports PancakeSwap V4 Infinity
     * farming but not other LP protocols; PancakeSwap V3 farming uses &#x60;REWARD_INVESTMENT&#x60;
     * with &#x60;nftId&#x60;). Returns an ordered &#x60;dataList&#x60; (typically
     * &#x60;[CLAIM]&#x60;). **&#x60;binanceChainId&#x60; resolution rules**: - Normally resolved
     * from &#x60;investmentId&#x60;; the call always executes on that chain. - For claim types
     * other than &#x60;REWARD_PROTOCOL&#x60;, any client-supplied &#x60;binanceChainId&#x60; is
     * **silently ignored** — passing a different chainId will not redirect the claim. -
     * **Exception**: &#x60;REWARD_PROTOCOL&#x60; with no &#x60;investmentId&#x60; — the client MUST
     * pass &#x60;binanceChainId&#x60; (it is the only chain signal). &#x60;tokenAddressList&#x60;
     * is reserved for future use and is ignored when building the claim. Omit it. If you do send
     * it, send the same value to &#x60;/claim/sign-requests&#x60; and &#x60;/claim&#x60; — it is
     * bound into the sign ticket. Set &#x60;simulate&#x3D;true&#x60; to also receive
     * &#x60;preview&#x60;. **Two-step claims**: some claims require the claim address to sign a
     * server-issued message before the unsigned transaction can be built. Currently this applies to
     * Lista DAO emission rewards (&#x60;claimType&#x3D;REWARD_PROTOCOL&#x60;,
     * &#x60;defiProtocolId&#x3D;helio&#x60;, &#x60;binanceChainId&#x3D;56&#x60;). Call &#x60;POST
     * /api/v1/defi/transaction/claim/sign-requests&#x60; with the same claim fields; if it returns
     * a non-empty &#x60;signRequests&#x60; array, sign each &#x60;payload&#x60; and pass the
     * results in &#x60;signatures&#x60; in the same order. An empty array means no signature is
     * needed. Tickets expire about 10 minutes after issue; see the Integration Flow for a signing
     * example.
     *
     * @throws ApiException if the Api call fails
     */
    public void buildDeFiClaimTransactionExample() throws ApiException {
        BuildDeFiClaimTransactionRequest buildDeFiClaimTransactionRequest =
                new BuildDeFiClaimTransactionRequest();
        buildDeFiClaimTransactionRequest.address("0x1234567890123456789012345678901234567890");
        buildDeFiClaimTransactionRequest.claimType(BuildDeFiClaimTransactionRequest.ClaimTypeEnum.LP_FEE);
        Long recvWindow = 5000L;
        String nonce = "unique-nonce-string";
        ApiResponse<BuildDeFiClaimTransactionResponse> response =
                getApi().buildDeFiClaimTransaction(
                                buildDeFiClaimTransactionRequest, recvWindow, nonce);
        System.out.println(response.getData());
    }
}
