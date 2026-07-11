### curso
>- https://udemy.com/course/mongodb-with-spring-boot-spring-data-mongorepository-mlab-cloudfoundry/

### instalar mongodb
>- https://www.youtube.com/watch?v=2cWZ0lFbJoY&t=381s
>- https://www.youtube.com/watch?v=hQMaS0GTR-8

### aplicación roboto
>- https://github.com/Studio3T/robomongo

### comandos 
>- mongod --storageEngine=mmapv1

### descargar shell
>- https://www.mongodb.com/try/download/shell

### usar terminal
>- mongod.exe solo una vez
>- mongosh.exe
>- use spring
>- db.getCollection('student').find({})
[
  {
    _id: ObjectId("64f9f69290bf5e09cc154cf0"),
    name: 'Jhon',
    mail: 'john@gmail.com'
  },
  {
    _id: ObjectId("64f9f7e590bf5e09cc154d17"),
    name: 'Peter',
    mail: 'peter@gmail.com',
    department: { department_name: 'Computer Science', location: 'INDIA' }
  },
  {
    _id: ObjectId("64f9fd0e90bf5e09cc154db6"),
    name: 'Steve',
    mail: 'steve@gmail.com',
    subjects: [
      { subject_name: 'Java', marks_obtained: 70 },
      { subject_name: 'MongoDB', marks_obtained: 80 }
    ]
  }
]

### API Commands (curl) for AccountController

These commands assume the application is running on `localhost:8080`.

#### Create an account (`POST /api/accounts/create`)

**a) Savings Account (SAVINGS) for a Personal customer:**
```bash
curl -X POST http://localhost:8080/api/accounts/create \
-H "Content-Type: application/json" \
-d '{
    "customerId": "6a4bfc7bcd387d56f833898a",
    "accountType": "SAVINGS",
    "accountNumber": "1122334455",
    "amount": 500.00
}'
```

**b) Account Current (CURRENT) for customer enterprise (ENTERPRISE):**
```bash
curl -X POST http://localhost:8080/api/accounts/create \
-H "Content-Type: application/json" \
-d '{
    "customerId": "id-cliente-empresarial-456",
    "accountType": "CURRENT",
    "accountNumber": "5566778899",
    "amount": 10000.00,
    "holders": ["Titular Uno", "Titular Dos"]
}'
```

**c) Cuenta a Plazo Fijo (FIXED_TERM) para cliente Personal:**
```bash
curl -X POST http://localhost:8080/api/accounts/create \
-H "Content-Type: application/json" \
-d '{
    "customerId": "id-cliente-personal-789",
    "accountType": "FIXED_TERM",
    "accountNumber": "9988776655",
    "amount": 2500.00,
    "specificDayOfMonth": 15
}'
```

#### Obtener todas las cuentas (`GET /api/accounts/all`)
```bash
curl -X GET http://localhost:8080/api/accounts/all
```

#### Obtener cuenta por ID (`GET /api/accounts/getById/{id}`)
Reemplaza `el-id-de-la-cuenta` con un ID válido.
```bash
curl -X GET http://localhost:8080/api/accounts/getById/"el-id-de-la-cuenta"
```

#### Eliminar cuenta por ID (`DELETE /api/accounts/delete/{id}`)
Reemplaza `el-id-de-la-cuenta-a-eliminar` con un ID válido.
```bash
curl -X DELETE http://localhost:8080/api/accounts/delete/"el-id-de-la-cuenta-a-eliminar"
```