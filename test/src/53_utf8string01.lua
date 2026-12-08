-- Text that holds UTF-8 must come back as text, not as \ddd escapes.
local chinese = "增加积分"
local japanese = "失敗しました"
local korean = "실패했습니다"
local thai = "เพิ่มคะแนน"
local hindi = "अंक बढ़ाएँ"
local russian = "Добавить очки"
local greek = "Αποτυχία"
local arabic = "أضف النقاط"
local emoji = "🎉"
-- Not valid UTF-8: raw bytes keep the \ddd escapes.
local rawbytes = "\194-\244\128-\191"

return chinese, japanese, korean, thai, hindi, russian, greek, arabic, emoji, rawbytes
