package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007989 Slowest increasing sequence with property that a(n) does not divide any term of form a(n+m*a(n)) for any m; this is the slowest increasing "non-difference-divisible" sequence.
 * @author Sean A. Irvine
 */
public class A007989 extends CachedSequence {

  private boolean isAcceptable(final int n, final Z m) {
    // We are trying to find a(n), m is the current candidate
    for (int k = 0; k < n; ++k) {
      final Z ak = a(k);
      if (Z.valueOf(n - k).mod(ak).isZero() && m.mod(ak).isZero()) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A007989() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.TWO;
    }
    Z m = a(n - 1);
    while (true) {
      m = m.add(1);
      if (isAcceptable(n, m)) {
        return m;
      }
    }
  }
}
