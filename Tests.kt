object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        fun verify(input: IntArray) {
            val expected = input.sortedArray()
            sortValues(input)
            check(input.contentEquals(expected))
        }
        verify(intArrayOf())
        verify(intArrayOf(9))
        verify(IntArray(32) { 7 })
        verify(IntArray(32) { it })
        verify(IntArray(32) { -it })
        verify(intArrayOf(Int.MAX_VALUE, 0, Int.MIN_VALUE, -1))
        val random = kotlin.random.Random(49)
        repeat(500) { trial ->
            verify(IntArray(random.nextInt(65)) {
                if (trial % 2 == 0) random.nextInt(-4, 5) else random.nextInt()
            })
        }
        println("Tests passed")
    }
}
