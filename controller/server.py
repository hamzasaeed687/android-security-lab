from http.server import BaseHTTPRequestHandler, HTTPServer
import json
from datetime import datetime, timezone

HOST = "192.168.100.101"
PORT = 8000

class LabHandler(BaseHTTPRequestHandler):
    def send_json(self, status, data):
        body = json.dumps(data, indent=2).encode()

        self.send_response(status)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_GET(self):
        if self.path == "/health":
            self.send_json(200, {
                "status": "online",
                "service": "Android Security Lab",
                "server_time": datetime.now(timezone.utc).isoformat()
            })
        else:
            self.send_json(404, {"error": "Not found"})

    def log_message(self, fmt, *args):
        print(f"[{self.log_date_time_string()}] {fmt % args}")

if __name__ == "__main__":
    server = HTTPServer((HOST, PORT), LabHandler)

    print(f"Controller listening on http://{HOST}:{PORT}")
    print("Health endpoint: /health")
    print("Press Ctrl+C to stop.")

    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\nStopping controller...")
        server.server_close()
