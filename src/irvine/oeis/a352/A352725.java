package irvine.oeis.a352;

import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A352725 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the binary expansions of a(n) and a(n+1) have no common runs of consecutive 1's.
 * @author Gregory Morse
 */
public class A352725 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A352725() {
    this(0);
  }

  protected A352725(final int offset) {
    super(offset, offset);
  }

  protected static int commonRuns(final int x, final int y) {
    int count = 0;
    int mask = x & y;
    while (mask != 0) {
      final int start = Integer.lowestOneBit(mask);
      final int end = (mask + start) & ~mask;
      if (((x | y) & ((start >>> 1) | end)) == 0) {
        ++count;
      }
      mask &= mask + start;
    }
    return count;
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return commonRuns(n == 0 ? 0 : term(n - 1), k) == 0;
  }
}
