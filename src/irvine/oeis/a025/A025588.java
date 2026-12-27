package irvine.oeis.a025;

import irvine.oeis.FiniteSequence;

/**
 * A025588 Number of n-move self-avoiding knight paths on 4 X 4 board, beginning at corner.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A025588 extends FiniteSequence {

  private static void search(final long[] counts, final long[] moves, final int v, final long used, final int depth) {
    ++counts[depth];
    long next = moves[v] & ~used;
    while (next != 0) {
      final long bit = Long.lowestOneBit(next);
      search(counts, moves, Long.numberOfTrailingZeros(bit), used | bit, depth + 1);
      next ^= bit;
    }
  }

  private static long[] paths(final int n) {
    final long[] moves = new long[n * n];
    for (int i = 0; i < moves.length; ++i) {
      for (int j = 0; j < moves.length; ++j) {
        final int dx = i % n - j % n;
        final int dy = i / n - j / n;
        if (dx * dx + dy * dy == 5) {
          moves[i] |= 1L << j;
        }
      }
    }
    final long[] counts = new long[n * n];
    search(counts, moves, 0, 1, 0);
    return counts;
  }

  /**
   * Construct the sequence.
   * @param n board size
   */
  protected A025588(final int n) {
    super(0, FINITE, paths(n));
  }

  /** Construct the sequence. */
  public A025588() {
    this(4);
  }
}
