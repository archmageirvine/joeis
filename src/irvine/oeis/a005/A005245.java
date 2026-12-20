package irvine.oeis.a005;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005245 The (Mahler-Popken) complexity of n: minimum number of 1's required to build n using + and *.
 * @author Sean A. Irvine
 */
public class A005245 extends CachedSequence {

  // After Alois P. Heinz

  /** Construct the sequence. */
  public A005245() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z min = a(n - 1).add(1);
    for (int k = 2; k <= n / 2; ++k) {
      min = min.min(a(k).add(a(n - k)));
    }
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z d : fs.divisors()) {
      final int dd = d.intValueExact();
      if (dd != 1 && dd != n) {
        min = min.min(a(dd).add(a(n / dd)));
      }
    }
    return min;
  }
}
