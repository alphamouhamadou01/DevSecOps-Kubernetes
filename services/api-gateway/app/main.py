from fastapi import FastAPI
import httpx

app = FastAPI(
    title="API Gateway",
    version="1.0"
)


@app.get("/")
def root():
    return {
        "service": "api-gateway",
        "status": "running"
    }


@app.get("/products")
async def products():
    async with httpx.AsyncClient() as client:
        response = await client.get(
            "http://product-service:8000/products"
        )

    return response.json()


@app.get("/auth")
async def auth():
    async with httpx.AsyncClient() as client:
        response = await client.get(
            "http://auth-service:8000/"
        )

    return response.json()