package irvine.oeis.a064;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A064672 a(0) = 0, a(1) = 1; for a(n), n &gt;= 2, write n = x^2 + y with y &gt;= 0 as small as possible, then a(n) = a(x) + a(y).
 * @author Sean A. Irvine
 */
public class A064672 extends CachedSequence {

  /** Construct the sequence. */
  public A064672() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n);
    }
    final int s = Functions.SQRT.i(n);
    return a(s).add(a(n - (long) s * s));
  }
}
