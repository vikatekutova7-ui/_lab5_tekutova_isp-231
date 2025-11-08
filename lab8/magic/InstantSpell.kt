package lab8.magic

class InstantSpell(
    name: String,
    symbol: String,
    val power: Int
) : MagicEffect(name, symbol, duration = 0)