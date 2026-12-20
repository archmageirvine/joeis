package irvine.oeis.a007;

import java.io.Serializable;

import irvine.factor.factor.Jaguar;
import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007838 Number of permutations of n elements with distinct cycle lengths.
 * @author Sean A. Irvine
 */
public class A007838 extends CachedSequence {

  private static class BFunction extends MemoryFunction1<Q> implements Serializable {

    @Override
    protected Q compute(final int n) {
      if (n <= 1) {
        return Q.ONE;
      }
      Q sum = Q.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final int e = n / d.intValueExact() - 1;
        sum = sum.add(new Q(Z.ONE, d.negate().pow(e)));
      }
      return sum;
    }
  }

  private final BFunction mB = new BFunction();

  protected MemoryFunction1<Q> getB() {
    return mB;
  }

  /** Construct the sequence. */
  public A007838() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(getB().get(k).multiply(Functions.FACTORIAL.z(n - 1).divide(Functions.FACTORIAL.z(n - k)).multiply(a(n - k))).toZ());
    }
    return sum;
  }
}
