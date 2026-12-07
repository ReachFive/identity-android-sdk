import co.reachfive.identity.sdk.core.models.PhoneNumber

client.verifyPasswordless(
    identifier = PhoneNumber("+33712345678"),
    verificationCode = "123456",
    success = { authToken -> ... }, // Get a new authentication token
    failure = { error -> ... }, // Handle a ReachFive error
    activity = activity
)
