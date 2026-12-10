

# GetClaimSignRequestsRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**address** | **String** | User wallet address (the claim signer / sender). |  |
|**binanceChainId** | **String** | Binance chain ID. Required for &#x60;REWARD_PROTOCOL&#x60; when &#x60;investmentId&#x60; is absent (it is the only chain signal); otherwise resolved from &#x60;investmentId&#x60; and any client-supplied value is ignored. Same rules as &#x60;/claim&#x60;. |  [optional] |
|**claimType** | [**ClaimTypeEnum**](#ClaimTypeEnum) | Claim routing type. Determines which companion fields are required: - &#x60;REWARD_PROTOCOL&#x60;: protocol-level rewards — requires &#x60;defiProtocolId&#x60; + &#x60;binanceChainId&#x60;.   Some protocol-level claims require the claim address to sign a message first: call   &#x60;POST /api/v1/defi/transaction/claim/sign-requests&#x60;, then pass the returned &#x60;signatures&#x60;   to &#x60;/claim&#x60;. Currently this applies to Lista DAO emission rewards (&#x60;defiProtocolId&#x3D;helio&#x60;,   &#x60;binanceChainId&#x3D;56&#x60;). - &#x60;REWARD_INVESTMENT&#x60;: per-investment rewards — requires &#x60;investmentId&#x60;; for PancakeSwap V3   farming (&#x60;pancakeswap3&#x60;) also requires &#x60;nftId&#x60; (the staked LP NFT token ID). - &#x60;LP_FEE&#x60;: concentrated-liquidity LP fees — requires &#x60;investmentId&#x60; + &#x60;nftId&#x60;. - &#x60;REDEMPTION&#x60;: redeem principal — requires &#x60;investmentId&#x60;. Also requires &#x60;redemptionId&#x60;   for EVM protocols (Lista, Aster, Solv) and for Solana protocols whose redeem mints a   withdrawal ticket (&#x60;renzo&#x60;, &#x60;marinadefinance&#x60; liquid, &#x60;jito&#x60;, &#x60;solayer&#x60;, &#x60;fragmetric&#x60;,   &#x60;jupiter&#x60; Stake JUP); the &#x60;redemptionId&#x60; comes from the position list and is populated   once the cooldown ends (&#x60;unlockTimeReached &#x3D; true&#x60;). Exceptions:   - Protocols whose claim needs no per-position handle (Nest Credit, Marinade native, and     Jupiter Stake JUP whole escrow) accept an omitted &#x60;redemptionId&#x60;, which claims the     whole position.   - For Solana stake-account claims — native staking (&#x60;sol_staking&#x60;), Jupiter jupSOL     (whose claim handle surfaces under &#x60;sol_staking&#x60;), and SPL stake pool protocols     (&#x60;jito&#x60;, &#x60;solayer&#x60;, ...) — you may pass &#x60;stakeAccounts&#x60; instead of &#x60;redemptionId&#x60;.     Pass exactly one of the two: for &#x60;sol_staking&#x60; they name the same account and     &#x60;stakeAccounts&#x60; wins if both are sent (no error); for &#x60;jito&#x60; / &#x60;solayer&#x60;, sending both     is a parameter error. At most one &#x60;stakeAccounts&#x60; element.  **Protocol constraints** — not every &#x60;claimType&#x60; is valid for every protocol; an invalid combination is rejected (&#x60;40453&#x60; or &#x60;40454&#x60;): - &#x60;REWARD_PROTOCOL&#x60; is supported for PancakeSwap V4 Infinity farming (&#x60;pancakeswap4&#x60;) but   **not** for other LP (liquidity-pool) protocols in this release. - &#x60;REWARD_INVESTMENT&#x60; is supported for PancakeSwap V3 farming (&#x60;pancakeswap3&#x60;) and requires   &#x60;nftId&#x60;; other LP families have no per-investment reward and are rejected. - &#x60;LP_FEE&#x60; applies only to concentrated-liquidity (V3/V4) LP positions, including Solana   CLMM (&#x60;raydium3&#x60;, &#x60;orca3&#x60;). - &#x60;REDEMPTION&#x60; applies only to protocols with a redemption / lock-up flow: EVM Lista /   Aster / Solv, and on Solana &#x60;sol_staking&#x60;, &#x60;renzo&#x60;, &#x60;marinadefinance&#x60;,   &#x60;jito&#x60;, &#x60;solayer&#x60;, &#x60;fragmetric&#x60;, and &#x60;jupiter&#x60; stake surfaces. - Some Solana protocols auto-compound rewards into the position value (e.g. &#x60;sol_staking&#x60;,   &#x60;marinadefinance&#x60;, &#x60;jito&#x60;); their &#x60;claimReward&#x60; (&#x60;REWARD_PROTOCOL&#x60; /   &#x60;REWARD_INVESTMENT&#x60;) is not supported and is rejected with &#x60;40481&#x60;.  For a given position, prefer the &#x60;claimTypes&#x60; / &#x60;redemptionId&#x60; / &#x60;userStakeAccount&#x60; fields returned by the position list to decide the claim path — see Integration Flow. |  |
|**investmentId** | **String** | Same as &#x60;/claim&#x60; — required for &#x60;REWARD_INVESTMENT&#x60;, &#x60;LP_FEE&#x60;, and &#x60;REDEMPTION&#x60;. |  [optional] |
|**defiProtocolId** | **String** | Same as &#x60;/claim&#x60; — required for &#x60;REWARD_PROTOCOL&#x60;. |  [optional] |
|**nftId** | **String** | Same as &#x60;/claim&#x60; — required for &#x60;LP_FEE&#x60;, and for &#x60;REWARD_INVESTMENT&#x60; on a V3 LP investment. |  [optional] |
|**redemptionId** | **String** | Same as &#x60;/claim&#x60; — the redemption handle for &#x60;REDEMPTION&#x60;. |  [optional] |
|**stakeAccounts** | **List&lt;String&gt;** | Same as &#x60;/claim&#x60; — base58 stake account address(es) for Solana stake-account claims. At most one element. |  [optional] |
|**tokenAddressList** | **List&lt;String&gt;** | Reserved for future use and ignored when building the claim. Omit it. If you do send it, send the same value to &#x60;/claim/sign-requests&#x60; and &#x60;/claim&#x60; — it is bound into the sign ticket. |  [optional] |



## Enum: ClaimTypeEnum

| Name | Value |
|---- | -----|
| REWARD_PROTOCOL | &quot;REWARD_PROTOCOL&quot; |
| REWARD_INVESTMENT | &quot;REWARD_INVESTMENT&quot; |
| LP_FEE | &quot;LP_FEE&quot; |
| REDEMPTION | &quot;REDEMPTION&quot; |



