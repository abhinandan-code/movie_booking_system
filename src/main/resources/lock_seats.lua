-- Check if any seat is already locked
for i = 1, #KEYS do
    if redis.call("exists", KEYS[i]) == 1 then
        return 0
    end
end

-- Lock all seats with TTL
for i = 1, #KEYS do
    redis.call("set", KEYS[i], ARGV[1], "EX", ARGV[2])
end

return 1
