package irvine.oeis.a360;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A360470 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, the k rightmost digits of a(n+1) equal the k leftmost digits of a(n) for some k &gt; 0.
 * @author Gregory Morse
 */
public class A360470 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A360470() {
    super(11);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    for (long d = 10; d / 10 <= k; d *= 10) {
      int prefix = last;
      while (prefix >= d) {
        prefix /= 10;
      }
      if (prefix >= d / 10 && k % d == prefix) {
        return true;
      }
    }
    return false;
  }
}
