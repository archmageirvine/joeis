package irvine.oeis.transform;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.z.Z;

/**
 * Extract Euler product exponents for positive or reciprocal negative binomials.
 * @author Gregory Morse
 */
public class BinomialPowerInverse extends RationalInverseEulerTransform {

  private final ArrayList<Q> mExponents = new ArrayList<>();
  private final boolean mPlus;
  private final int mFactorialStride;

  /**
   * Construct the transform for a series with constant term one.
   * @param series input series
   * @param plus true for (1+x^n)^a(n), false for 1/(1-x^n)^a(n)
   * @param factorialStride return the exponent times (factorialStride*n)!
   */
  public BinomialPowerInverse(final Series<Q> series, final boolean plus, final int factorialStride) {
    super(1, new Builder().prepend("").fq(series::coeff));
    if (!Q.ONE.equals(series.coeff(0))) {
      throw new IllegalArgumentException("Expected a series with constant term 1");
    }
    mPlus = plus;
    mFactorialStride = factorialStride;
    mExponents.add(Q.ZERO);
  }

  @Override
  public Q nextQ() {
    final Q e = super.nextQ();
    if (!mPlus) {
      return e;
    }
    // (1+x^n) = (1-x^(2*n))/(1-x^n).
    final Q a = (mN & 1) == 0 ? e.add(mExponents.get(mN / 2)) : e;
    mExponents.add(a);
    return a;
  }

  @Override
  public Z next() {
    final Q a = nextQ().multiply(Functions.FACTORIAL.z((long) mFactorialStride * mN));
    if (!a.isInteger()) {
      throw new ArithmeticException("Expected an integral scaled exponent");
    }
    return a.num();
  }
}
