package irvine.oeis.a050;

import irvine.math.MemoryFunction1;
import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A050276 Nonzero numerators in asymptotic expansion of the Riemann-Siegel Z-function.
 * @author Gregory Morse
 */
public class A050276 extends Sequence0 {

  // Riemann-Siegel Laurent recurrence with powers of pi removed.
  // Strip i^((3n-r)/2) from the coefficient of y^(-r) in A_n(y).
  private final MemoryFunction2<Integer, Q> mA = new MemoryFunction2<>() {
    @Override
    protected Q compute(final Integer n, final Integer r) {
      if (r > 3 * n) {
        return Q.ZERO;
      }
      if (n == 0) {
        return new Q(Z.ONE.shiftLeft(-r / 2), Functions.FACTORIAL.z(-r / 2));
      }
      return get(n - 1, r + 1).divide(2).subtract(get(n - 1, r - 3).multiply((2L - r) * (1L - r)).divide(32));
    }
  };

  // Exponential of the theta correction, in powers of -i*omega^2/pi.
  private final MemoryFunction1<Q> mPhase = new MemoryFunction1<>() {
    @Override
    protected Q compute(final int n) {
      if (n == 0) {
        return Q.ONE;
      }
      Q sum = Q.ZERO;
      for (int j = 1; j <= n; j += 2) {
        final Q b = Functions.BERNOULLI.q(j + 1).multiply(Z.ONE.shiftLeft(j).subtract(1));
        sum = sum.add(b.multiply(get(n - j)).divide(Z.valueOf(j + 1).shiftLeft(2L * j + 1)));
      }
      return sum.divide(n);
    }
  };

  private int mN = 0;
  private int mR = 0;

  protected Z select(final Q q) {
    return q.num();
  }

  @Override
  public Z next() {
    while (true) {
      if (mR > 3 * mN) {
        mR = 3 * ++mN % 4;
      }
      final int r = mR;
      mR += 4;
      Q sum = Q.ZERO;
      for (int j = 0; j <= mN / 2; ++j) {
        sum = sum.add(mPhase.get(j).multiply(mA.get(mN - 2 * j, r)));
      }
      if (!sum.isZero()) {
        final Q q = sum.divide(Functions.FACTORIAL.z(r));
        return select(((3 * mN - r) & 4) == 0 ? q : q.negate());
      }
    }
  }
}
