package irvine.oeis.a372;

import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A372143 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt; 0, the binary expansions of a(n), a(2*n) and a(2*n+1) have a common 1 bit.
 * @author Gregory Morse
 */
public class A372143 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A372143() {
    super(0, 0);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return n < 2 || (term(n / 2) & k & ((n & 1) == 0 ? -1 : term(n - 1))) != 0;
  }
}
