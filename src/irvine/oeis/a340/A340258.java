package irvine.oeis.a340;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A340258 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0, n + a(n) is digitally balanced.
 * @author Gregory Morse
 */
public class A340258 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A340258() {
    super(7);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return 2 * Long.bitCount((long) n + k) == Long.SIZE - Long.numberOfLeadingZeros((long) n + k);
  }
}
