from fastapi import FastAPI

app = FastAPI(
    title="Auth Service",
    version="1.0"
)


@app.get("/")
def root():
    return {
        "service": "auth-service",
        "status": "running"
    }


@app.post("/login")
def login():
    return {
        "message": "authentication endpoint",
        "status": "success"
    }