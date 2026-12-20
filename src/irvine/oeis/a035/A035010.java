package irvine.oeis.a035;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A035010 Number of prime binary rooted trees with n external nodes.
 * @author Sean A. Irvine
 */
public class A035010 extends CachedSequence {

  /** Construct the sequence. */
  public A035010() {
    super(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z res = Functions.CATALAN.z(n - 1);
    for (final Z dd : Jaguar.factor(n).divisors()) {
      final int d = dd.intValue();
      if (d > 1 && d < n) {
        res = res.subtract(a(d).multiply(Functions.CATALAN.z(n / d - 1)));
      }
    }
    return res;
  }
}
