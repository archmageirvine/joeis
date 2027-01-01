package irvine.oeis.a355;

import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A355642 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the balanced ternary expansion of n * a(n) contains as many negative trits as positive trits.
 * @author Gregory Morse
 */
public class A355642 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A355642() {
    super(0, 0);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    long v = (long) n * k;
    int sum = 0;
    while (v != 0) {
      final int trit = (int) ((v + 1) % 3) - 1;
      sum += trit;
      v = (v - trit) / 3;
    }
    return sum == 0;
  }
}
