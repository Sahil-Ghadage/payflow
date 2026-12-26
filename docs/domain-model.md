# Domain model (draft)

## Aggregates
**Account**: id, ownerId, balance (Money), kycStatus (PENDING/VERIFIED/REJECTED), dailyLimit (Money), version
- balance >= 0; today's outgoing total <= dailyLimit; only VERIFIED accounts can send

**Payment**: id, idempotencyKey, payerAccountId, payeeId, amount (Money), state, initiatedAt, version
- amount > 0; one idempotencyKey = one payment; only allowed state transitions

**Payee**: ownerAccountId, addedAt, isCoolingAt(now)
- the payment flow rejects a large transfer to a payee still in cooling

**LedgerTransaction**: id, paymentId, createdAt, entries [accountId, DEBIT/CREDIT, amount]
- debits = credits; at least 2 entries, each amount > 0; never edited or deleted

## Transfer flow
States: INITIATED, UNDER_REVIEW, AUTHORIZED, COMPLETED, FAILED, CANCELLED, REFUND_INITIATED, REFUNDED. A failed refund goes back to COMPLETED.

Events: PaymentInitiated, PaymentAuthorized, LedgerPosted, PaymentCompleted, PaymentFailed

APIs:
- `POST /transfers` (Idempotency-Key header, returns 202 + Location)
- `GET /transfers/{id}`
- `GET /transfers`
- `POST /transfers/{id}/cancel`

Containers: React -> Gateway -> Payment (REST); Payment -> Account, Fraud (REST); Payment <-> Ledger (Kafka); Payment -> Notification (Kafka)

## Open questions
- Is the fee refunded?
- Can a refund push the receiver's balance negative?
