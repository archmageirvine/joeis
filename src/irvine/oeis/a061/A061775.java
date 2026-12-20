package irvine.oeis.a061;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061775 Number of nodes in rooted tree with Matula-Goebel number n.
 * @author Sean A. Irvine
 */
public class A061775 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A061775() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    if (mPrime.isPrime(n)) {
      return a(Functions.PRIME_PI.i(n)).add(1);
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z sum = Z.ONE;
    for (final Z p : fs.toZArray()) {
      sum = sum.add(a(p.intValueExact()).subtract(1).multiply(fs.getExponent(p)));
    }
    return sum;
  }
}
