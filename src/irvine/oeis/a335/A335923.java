package irvine.oeis.a335;

import irvine.oeis.recur.RecamanWalk;

/**
 * A335923 A variation on Recam\u00e1n's sequence (A005132): a(0) = 0, a(n) = a(n-1) - n if a(n) is nonnegative and not already in the sequence, otherwise a(n) = a(n-1) + ceiling(n/2).
 * @author Gregory Morse
 */
public class A335923 extends RecamanWalk {

  /** Construct the sequence. */
  public A335923() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    return available(x - n) ? x - n : x + (n + 1) / 2;
  }
}
