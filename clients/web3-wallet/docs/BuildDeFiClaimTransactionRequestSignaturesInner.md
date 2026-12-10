

# BuildDeFiClaimTransactionRequestSignaturesInner

One signed sign request, returned to `/claim` in the same order it was issued.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**signType** | [**SignTypeEnum**](#SignTypeEnum) | Exactly as returned by &#x60;/claim/sign-requests&#x60;. Do not modify. |  |
|**payload** | **String** | Exactly as returned by &#x60;/claim/sign-requests&#x60;. Do not modify. |  |
|**ticket** | **String** | Exactly as returned by &#x60;/claim/sign-requests&#x60;. Do not modify. |  |
|**signature** | **String** | &#x60;0x&#x60;-prefixed 65-byte hex signature over &#x60;payload&#x60;, produced by the claim &#x60;address&#x60;. |  |



## Enum: SignTypeEnum

| Name | Value |
|---- | -----|
| EIP191 | &quot;EIP191&quot; |
| EIP712 | &quot;EIP712&quot; |



