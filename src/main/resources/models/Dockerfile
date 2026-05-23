FROM python:3.9-slim

WORKDIR /app

COPY requirements.txt .
RUN pip install --no-cache-dir "numpy<2.0" && pip install --no-cache-dir torch --index-url https://download.pytorch.org/whl/cpu && pip install --no-cache-dir -r requirements.txt

COPY ai_service.py .

EXPOSE 8000

CMD ["uvicorn", "ai_service:app", "--host", "0.0.0.0", "--port", "8000"]