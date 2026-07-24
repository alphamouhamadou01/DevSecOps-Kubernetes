from fastapi import FastAPI

app = FastAPI(
    title="Product Service",
    version="1.0"
)


products = [
    {
        "id": 1,
        "name": "Cotisation annuelle",
        "price": 5000
    },
    {
        "id": 2,
        "name": "Amende retard",
        "price": 1000
    }
]


@app.get("/")
def root():
    return {
        "service": "product-service",
        "status": "running"
    }


@app.get("/products")
def get_products():
    return products

