package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A189820 a(3*k-2) = a(k), a(3*k-1) = a(k), a(3*k) = 1 for k &gt;= 1, starting with a(1) = 0.
 * @author Georg Fischer
 */
public class A189820 extends CachedSequence {

  /** Construct the sequence. */
  public A189820() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return Z.ZERO;
    } else if (n % 3 == 0) {
      return Z.ONE;
    } else {
      return a((n + 2) / 3);
    }
  }
}
