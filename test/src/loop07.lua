local f, s, x = next, {1, 2}, 1
for k in f, s, nil, x do
  y = k
end
for k in f, s, nil, print("excess") do
  y = k
end
for k in f, s, nil, nil, print("excess"), 7 do
  y = k
end
for k, v in f, s, nil, nil, x + 1 do
  y = v
end
