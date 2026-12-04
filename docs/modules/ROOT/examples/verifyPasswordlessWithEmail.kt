import co.reachfive.identity.sdk.core.models.Email

client.verifyPasswordless(
    identifier = Email("john.doe@email.com"),
    verificationCode = "123456",
    success = { authToken -> ... }, // Get a new authentication token
    failure = { error -> ... }, // Handle a ReachFive error
    activity = activity
)
