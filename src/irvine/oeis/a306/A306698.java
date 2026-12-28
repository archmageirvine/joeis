package irvine.oeis.a306;

import irvine.oeis.recur.RecamanWalk;

/**
 * A306698 Recam\u00e1n-like sequence: a(0) = 0: for n &gt; 0, a(n) = a(n-1) - 2*n if positive and not already in the sequence, otherwise a(n) = a(n-1) + n.
 * @author Gregory Morse
 */
public class A306698 extends RecamanWalk {

  /** Construct the sequence. */
  public A306698() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    return available(x - 2 * n) ? x - 2 * n : x + n;
  }
}
