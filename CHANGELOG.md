# Changelog

## Stage 1 — The show begins
- Implemented `GET /seats` returning room dimensions and the full 9×9 seat grid.

## Stage 2 — Take your seat
- Added `price` field to each seat (rows 1–4: $10, rows 5–9: $8).
- Implemented `POST /purchase` to buy a ticket; returns seat details.
- Returns 400 with descriptive error if seat is already purchased or coordinates are out of bounds.

## Stage 3 — A change of plans
- `POST /purchase` now returns a UUID token alongside the ticket for later refunds.
- Implemented `POST /return` to refund a ticket by token; frees the seat for repurchase.
- Returns 400 with "Wrong token!" error for unrecognised or already-used tokens.

## Stage 4 — The statistics
- Implemented `GET /stats?password=super_secret` returning total income, seats available, and tickets purchased.
- Returns 401 with "The password is wrong!" if the password parameter is missing or incorrect.
