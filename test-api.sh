#!/usr/bin/env bash
# Runs the whole Lab 7 scenario against a running app and prints PASS/FAIL.
# Usage: start the app (./gradlew bootRun), then in another terminal:  bash test-api.sh
BASE="${1:-http://localhost:8080}/api/events"
J='Content-Type: application/json'
pass=0; fail=0

code() { curl -s -o /dev/null -w "%{http_code}" "$@"; }
check() { # name expected actual
  if [ "$2" = "$3" ]; then echo "PASS  $1 -> $3"; pass=$((pass+1));
  else echo "FAIL  $1 -> expected $2, got $3"; fail=$((fail+1)); fi
}

if [ "$(code "$BASE")" = "000" ]; then echo "App is not running on $BASE. Start it with ./gradlew bootRun"; exit 1; fi

check "GET all"                       200 "$(code "$BASE")"
check "GET /1"                        200 "$(code "$BASE/1")"
check "GET /999 (missing)"            404 "$(code "$BASE/999")"
check "GET ?title=quiz"               200 "$(code "$BASE?title=quiz")"
echo "      quiz search:   $(curl -s "$BASE?title=quiz")"
echo "      no-match search: $(curl -s "$BASE?title=zzzzz")"

resp=$(curl -s -w "\n%{http_code}" -X POST "$BASE" -H "$J" -d '{"title":"Web Design Workshop","location":"Room 101"}')
body=$(echo "$resp" | sed '$d'); status=$(echo "$resp" | tail -n1)
check "POST create"                   201 "$status"
id=$(echo "$body" | sed -E 's/.*"id":([0-9]+).*/\1/')
echo "      created: $body"
if [ "$status" != "201" ]; then echo; echo "POST failed, stopping. Check the application console for the error."; exit 1; fi

check "PUT update /$id"               200 "$(code -X PUT "$BASE/$id" -H "$J" -d '{"title":"Updated Workshop","location":"Room 305"}')"
echo "      after PUT: $(curl -s "$BASE/$id")"
check "DELETE /$id"                   204 "$(code -X DELETE "$BASE/$id")"
check "GET deleted /$id"              404 "$(code "$BASE/$id")"
check "PUT missing ID"                404 "$(code -X PUT "$BASE/999" -H "$J" -d '{"title":"X","location":"Y"}')"
check "DELETE missing ID"             404 "$(code -X DELETE "$BASE/999")"

before=$(curl -s "$BASE" | grep -o '"id"' | wc -l)
check "POST empty title"              400 "$(code -X POST "$BASE" -H "$J" -d '{"title":"","location":"Room 1"}')"
check "POST blank location"           400 "$(code -X POST "$BASE" -H "$J" -d '{"title":"A","location":"  "}')"
after=$(curl -s "$BASE" | grep -o '"id"' | wc -l)
check "List unchanged after bad POST" "$before" "$after"

new=$(curl -s -X POST "$BASE" -H "$J" -d '{"title":"IT Career Talk 2","location":"Main Hall"}' | sed -E 's/.*"id":([0-9]+).*/\1/')
if [ "$new" -gt "$id" ]; then echo "PASS  ID not reused (deleted $id, new $new)"; pass=$((pass+1));
else echo "FAIL  ID reused (deleted $id, new $new)"; fail=$((fail+1)); fi

echo; echo "Result: $pass passed, $fail failed"
[ "$fail" -eq 0 ]
