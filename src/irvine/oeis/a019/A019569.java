package irvine.oeis.a019;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A019569 Number of bar segments in a certain way of representing the integers graphically.
 * @author Sean A. Irvine
 */
public class A019569 extends CachedSequence {

  /** Construct the sequence. */
  public A019569() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n - 1);
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z sum = Z.ZERO;
    int prevPi = 0;
    for (final Z pp : fs.toZArray()) {
      final int pi = Functions.PRIME_PI.i(pp);
      sum = sum.add(a(fs.getExponent(pp))).add(a(pi - prevPi)).add(1);
      prevPi = pi;
    }
    return sum;
  }
}
