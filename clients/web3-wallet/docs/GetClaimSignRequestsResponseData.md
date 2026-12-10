

# GetClaimSignRequestsResponseData

Ordered messages to sign before building a claim. An empty `signRequests` array means the claim needs no signature — call `/claim` directly.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**signRequests** | [**List&lt;GetClaimSignRequestsResponseDataSignRequestsInner&gt;**](GetClaimSignRequestsResponseDataSignRequestsInner.md) | Ordered sign requests. Sign each &#x60;payload&#x60;, then pass the signatures to &#x60;/claim&#x60; in the same order. |  [optional] |



