package irvine.oeis.a306;

import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A306993 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0, n * a(n) is digitally balanced.
 * @author Gregory Morse
 */
public class A306993 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A306993() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    final long v = (long) n * k;
    return 2 * Long.bitCount(v) == Long.SIZE - Long.numberOfLeadingZeros(v);
  }
}
