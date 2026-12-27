package irvine.oeis.a402;

import irvine.oeis.recur.RecamanWalk;

/**
 * A402296 Recaman transform of triangular numbers.
 * @author Gregory Morse
 */
public class A402296 extends RecamanWalk {

  /** Construct the sequence. */
  public A402296() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    final long t = n * (n + 1) / 2;
    if (available(x - t)) {
      return x - t;
    }
    return available(x + t) ? x + t : 0;
  }
}
