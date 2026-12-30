package irvine.oeis.a118;

import irvine.oeis.recur.RecamanWalk;

/**
 * A118362 a(1)=1; for n&gt;1, a(n) = "n AND a(n-1)" if that number is positive and not already in the sequence, otherwise a(n) = "n OR a(n-1)".
 * @author Gregory Morse
 */
public class A118362 extends RecamanWalk {

  /** Construct the sequence. */
  public A118362() {
    super(1, 1);
  }

  @Override
  protected long step(final long n, final long x) {
    return available(n & x) ? n & x : n | x;
  }
}
