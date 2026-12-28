package irvine.oeis.a335;

import irvine.oeis.recur.RecamanWalk;

/**
 * A335924 A variation on Recam\u00e1n's sequence (A005132): a(0) = 0, a(n) = a(n-1) - n if nonnegative and not already in the sequence; otherwise, a(n) = a(n-1) + ceiling(n/2) if not already in the sequence and a(n) = a(n-1) + n if already in the sequence.
 * @author Gregory Morse
 */
public class A335924 extends RecamanWalk {

  /** Construct the sequence. */
  public A335924() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    if (available(x - n)) {
      return x - n;
    }
    final long t = x + (n + 1) / 2;
    return available(t) ? t : x + n;
  }
}
