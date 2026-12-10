local f, s, x = next, {1, 2}, 1
for k, v in f, s, x do
  print(k, v)
end
for k in next, s do
  print(k)
end
for k in f(s), nil do
  print(k)
end
for k in f(s), nil, 3 do
  print(k)
end
