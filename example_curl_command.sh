curl -s -u "USERNAME:API_TOKEN" \
  -X POST "https://YOUR_CONTROLLER_URL/manage/highAvailability/scriptText" \
  --data-urlencode "script=$(< hanging_jobs.groovy)"