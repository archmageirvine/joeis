package irvine.oeis.a118;

import irvine.oeis.recur.RecamanWalk;

/**
 * A118907 a(0) = 1; a(n) = |a(n-1) - n| if n has already appeared in the sequence, otherwise a(n) = a(n-1) + n.
 * @author Gregory Morse
 */
public class A118907 extends RecamanWalk {

  /** Construct the sequence. */
  public A118907() {
    super(0, 1);
  }

  @Override
  protected long step(final long n, final long x) {
    return available(n) ? x + n : Math.abs(x - n);
  }
}
