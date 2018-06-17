fun sortValues(a: IntArray) {
    for (end in a.lastIndex downTo 1) {
        var changed = false
        for (i in 0 until end) {
            if (a[i] > a[i + 1]) {
                val left = a[i]
                a[i] = a[i + 1]
                a[i + 1] = left
                changed = true
            }
        }
        if (!changed) return
    }
}

fun main() {
    val values = intArrayOf(5, -2, 4, 4, 0)
    sortValues(values)
    println(values.contentToString())
}
