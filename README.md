Equity MCP Server (POC)

Runs on port 8082 and exposes equity data and a minimal MCP (message) API.

Endpoints:
- GET /api/equities
- GET /api/equities/{symbol}
- POST /api/mcp/send    { sender, recipient, payload }
- GET  /api/mcp/poll?recipient={recipient}

H2 console: /h2-console

Author: santcool19

