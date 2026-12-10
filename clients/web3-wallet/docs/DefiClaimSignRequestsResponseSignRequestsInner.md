

# DefiClaimSignRequestsResponseSignRequestsInner

A message the claim address must sign before the claim transaction can be built. `payload` and `ticket` are opaque: sign `payload` as-is and pass both back unchanged.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**signType** | [**SignTypeEnum**](#SignTypeEnum) | Signature scheme. &#x60;EIP191&#x60;: sign &#x60;payload&#x60; with &#x60;personal_sign&#x60;. &#x60;EIP712&#x60;: sign &#x60;payload&#x60; (the full typed-data JSON string) with &#x60;eth_signTypedData_v4&#x60;. Currently only &#x60;EIP191&#x60; is issued; &#x60;EIP712&#x60; is reserved for future protocols but already supported. |  |
|**payload** | **String** | Content to sign. Pass it back to &#x60;/claim&#x60; unchanged together with the signature. |  |
|**ticket** | **String** | Server-issued anti-forgery ticket bound to the payload and claim context. Pass it back unchanged with the signature. |  |



## Enum: SignTypeEnum

| Name | Value |
|---- | -----|
| EIP191 | &quot;EIP191&quot; |
| EIP712 | &quot;EIP712&quot; |



