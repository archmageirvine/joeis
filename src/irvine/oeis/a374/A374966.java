package irvine.oeis.a374;

import irvine.oeis.recur.RecamanWalk;

/**
 * A374966 a(n) = 0 if n has appeared in the sequence before, otherwise a(n) = a(n-1) + n. Start with a(0) = 0.
 * @author Gregory Morse
 */
public class A374966 extends RecamanWalk {

  /** Construct the sequence. */
  public A374966() {
    super(0, 0);
  }

  @Override
  protected long step(final long n, final long x) {
    return available(n) ? x + n : 0;
  }
}
