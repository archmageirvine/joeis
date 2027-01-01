package irvine.oeis.a360;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A360281 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 2, a(n) is a divisor or a multiple of a(n-1) + a(n-2).
 * @author Gregory Morse
 */
public class A360281 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A360281() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final long s = (long) older + last;
    return s % k == 0 || k % s == 0;
  }
}
