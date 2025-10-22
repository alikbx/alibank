# AliBank OAuth2 Authorization Server

This is a Spring Security 6 OAuth2 Authorization Server built with Spring Boot 3.1.5.

## Features

- ✅ Spring Security 6
- ✅ OAuth2 Authorization Server
- ✅ JWT Token Support
- ✅ OpenID Connect (OIDC) Support
- ✅ Multiple Grant Types (Authorization Code, Refresh Token, Client Credentials)
- ✅ In-memory user and client management

## Configuration

### Registered Client

**Client ID:** `client`  
**Client Secret:** `secret`

**Supported Grant Types:**
- Authorization Code
- Refresh Token
- Client Credentials

**Scopes:**
- `openid`
- `profile`
- `read`
- `write`

**Redirect URIs:**
- `http://127.0.0.1:8080/login/oauth2/code/client`
- `http://127.0.0.1:8080/authorized`
- `https://oauth.pstmn.io/v1/callback` (for Postman testing)

### Users

Two test users are configured:

| Username | Password | Roles |
|----------|----------|-------|
| user     | password | USER  |
| admin    | admin    | USER, ADMIN |

## Running the Application

```bash
./mvnw spring-boot:run
```

The server will start on **port 9000**.

## Endpoints

### Well-Known Endpoints

- **Authorization Server Metadata:** `http://localhost:9000/.well-known/oauth-authorization-server`
- **OpenID Configuration:** `http://localhost:9000/.well-known/openid-configuration`
- **JWK Set:** `http://localhost:9000/oauth2/jwks`

### OAuth2 Endpoints

- **Authorization:** `http://localhost:9000/oauth2/authorize`
- **Token:** `http://localhost:9000/oauth2/token`
- **Token Introspection:** `http://localhost:9000/oauth2/introspect`
- **Token Revocation:** `http://localhost:9000/oauth2/revoke`

### Custom Endpoints

- **Home:** `http://localhost:9000/`
- **User Info:** `http://localhost:9000/user` (requires authentication)

## Testing with Authorization Code Flow

### Step 1: Get Authorization Code

Navigate to:
```
http://localhost:9000/oauth2/authorize?response_type=code&client_id=client&scope=openid%20profile%20read&redirect_uri=http://127.0.0.1:8080/authorized
```

1. You'll be redirected to the login page
2. Login with username: `user` and password: `password`
3. Grant the requested permissions
4. You'll be redirected to the redirect_uri with an authorization code

### Step 2: Exchange Code for Token

Using curl:
```bash
curl -X POST http://localhost:9000/oauth2/token \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -u client:secret \
  -d "grant_type=authorization_code" \
  -d "code=YOUR_AUTHORIZATION_CODE" \
  -d "redirect_uri=http://127.0.0.1:8080/authorized"
```

### Step 3: Use Access Token

```bash
curl -H "Authorization: Bearer YOUR_ACCESS_TOKEN" http://localhost:9000/user
```

## Testing with Client Credentials Flow

```bash
curl -X POST http://localhost:9000/oauth2/token \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -u client:secret \
  -d "grant_type=client_credentials" \
  -d "scope=read write"
```

## Testing with Postman

1. Create a new request
2. Go to the **Authorization** tab
3. Select **OAuth 2.0** as the type
4. Configure:
   - **Grant Type:** Authorization Code
   - **Callback URL:** `https://oauth.pstmn.io/v1/callback`
   - **Auth URL:** `http://localhost:9000/oauth2/authorize`
   - **Access Token URL:** `http://localhost:9000/oauth2/token`
   - **Client ID:** `client`
   - **Client Secret:** `secret`
   - **Scope:** `openid profile read write`
5. Click **Get New Access Token**
6. Login with the test user credentials
7. Use the token to make authenticated requests

## Token Settings

- **Access Token TTL:** 30 minutes
- **Refresh Token TTL:** 24 hours

## Security Notes

⚠️ **Important:** This is a development configuration with the following caveats:

1. Uses in-memory storage (tokens and clients won't persist on restart)
2. Uses `{noop}` password encoder for client secret (no encryption)
3. Uses BCrypt for user passwords (production-ready)
4. Generates RSA keys on startup (different keys each restart)

For production use, consider:
- Using a database for client and authorization storage
- Implementing proper password encoding for client secrets
- Using persistent key management
- Enabling HTTPS
- Implementing rate limiting
- Adding CORS configuration if needed

## Project Structure

```
src/main/java/com/bank/alibank/
├── AlibankApplication.java
├── config/
│   ├── AuthorizationServerConfig.java
│   └── SecurityConfig.java
└── controller/
    └── TestController.java
```

## Dependencies

- Spring Boot 3.1.5
- Spring Security 6
- Spring Security OAuth2 Authorization Server
- Java 17

## License

Demo project for learning purposes.
