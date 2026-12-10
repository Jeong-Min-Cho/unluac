local f, s, c = next, {1, 2}, nil
local closer = setmetatable({}, {__close = function() end})
for k in f, s, c, closer do
  print(k)
end
for k, v in f, s, nil, false do
  print(k, v)
end
