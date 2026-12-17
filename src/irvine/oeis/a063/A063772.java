package irvine.oeis.a063;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A063772 a(k^2 + i) = k + a(i) for k &gt;= 0 and 0 &lt;= i &lt;= k * 2; a(0) = 0.
 * @author Sean A. Irvine
 */
public class A063772 extends CachedSequence {

  /** Construct the sequence. */
  public A063772() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    final int k = Functions.SQRT.i(n);
    return a(n - (long) k * k).add(k);
  }
}
