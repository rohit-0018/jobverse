Client
│
▼
API Gateway / Controller
│
▼
JobService
├─ Save job to DB with status = PENDING
└─ Notify Dispatcher (via async event/call or message)
│
▼
Dispatcher
├─ Reads job metadata (type, priority, tenant, etc.)
└─ Pushes job ID + metadata to Redis Queue
├── redis:lpush("priority_queue", jobJson)
└── redis:lpush("normal_queue", jobJson)

        (Redis as Queue Broker)
               ↓
+-------------------------------------+
|         JobExecutor                 |
|                                     |
|  PriorityExecutorService            |
|    ├── Thread 1 (blocking brpop)    |
|    └── Thread N                     |
|                                     |
|  NormalExecutorService              |
|    ├── Thread 1 (blocking brpop)    |
|    └── Thread N                     |
+-------------------------------------+

Each thread:
- Pops job from Redis (blocking)
- Fetches job details if needed from DB
- Marks job IN_PROGRESS in DB
- Runs the job
- Sends result to Dispatcher

Dispatcher:
└─ Receives result/ack
└─ Updates DB (status = DONE / FAILED, etc.)
└─ Publishes event to notify other components (if needed)
