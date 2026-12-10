local step, n = 2, 3
local total = 0
for i = 1, 10, step + 1 do
  total = total + i
end
for i = 10, 1, step * -1.5 do
  total = total + i
end
for i = 1, 10, step + n do
  total = total + i
end
return total
