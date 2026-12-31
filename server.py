# שרת פייתון פשוט למשחק הפאג רץ בעיר
# הרצה: python3 server.py  ואז לפתוח http://localhost:8000
from http.server import SimpleHTTPRequestHandler, ThreadingHTTPServer
import os
os.chdir(os.path.dirname(os.path.abspath(__file__)))
print("המשחק רץ בכתובת http://localhost:8000")
ThreadingHTTPServer(("0.0.0.0", 8000), SimpleHTTPRequestHandler).serve_forever()
