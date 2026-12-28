package irvine.oeis.a274;

import irvine.oeis.recur.RecamanWalk;

/**
 * A274648 A variation on Recam\u00e1n's sequence (A005132): a(n) is the first positive number of the form a(n-1)-n*k, k&gt;0 not already in the sequence; and if no such number exists, then a(n) is the first number of the form a(n-1)+n*k, k&gt;0 not already in the sequence.
 * @author Gregory Morse
 */
public class A274648 extends RecamanWalk {

  /** Construct the sequence. */
  public A274648() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    for (long t = x - n; t > 0; t -= n) {
      if (available(t)) {
        return t;
      }
    }
    long t = x + n;
    while (!available(t)) {
      t += n;
    }
    return t;
  }
}
