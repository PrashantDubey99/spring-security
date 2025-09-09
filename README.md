curl command for generate token
curl --location 'localhost:8080/    authenticate' \--header 'Content-Type: application/json' \--header 'Authorization: ••••••' \--header 'Cookie:     JSESSIONID=559FECDC7ACD5444EE83BE73D8F6    DA8B' \--data '{    "username":"admin",    "password":"admin1234"}'

curl command to pass bearer token for health API
curl --location 'localhost:8080/weather/health' \
--header 'Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTc1NzQwODcwNSwiZXhwIjoxNzU3NDEyMzA1fQ.7XJUgOkGcNTasRcJWDhn8wS_1sv63Iz77D5g0nVilDs' \
--header 'Cookie: JSESSIONID=559FECDC7ACD5444EE83BE73D8F6DA8B'
