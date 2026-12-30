package irvine.oeis.a266;

import irvine.oeis.a002.A002487;

/**
 * A266413 a(1) = 1, after which each a(n) = A002487(n)-th number selected from those not yet in the sequence.
 * @author Gregory Morse
 */
public class A266413 extends A266411 {

  private final A002487 mStern = new A002487();

  @Override
  protected int rank(final int n) {
    if (n == 1) {
      mStern.next(); // Skip a(0).
    }
    return mStern.next().intValueExact();
  }
}
