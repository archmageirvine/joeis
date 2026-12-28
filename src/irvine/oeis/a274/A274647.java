package irvine.oeis.a274;

import irvine.oeis.recur.RecamanWalk;

/**
 * A274647 A variation on Recam\u00e1n's sequence (A005132): to get a(n), we first try to subtract n from a(n-1): a(n) = a(n-1)-n if positive and not already in the sequence; if not then we try to add n: a(n) = a(n-1)+n if not already in the sequence; if this fails we try to subtract 2n from a(n-1), or to add 2n to a(n-1), or to subtract 3n, or to add 3n, etc., until one of these produces a positive number not already in the sequence.
 * @author Gregory Morse
 */
public class A274647 extends RecamanWalk {

  /** Construct the sequence. */
  public A274647() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    for (long d = n; ; d += n) {
      if (available(x - d)) {
        return x - d;
      }
      if (available(x + d)) {
        return x + d;
      }
    }
  }
}
