package irvine.oeis.gf;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Factorial-scaled coefficients of 2-exp(w)+Sum_{k &gt;= 1} w^k*exp(2*x^k)/k!.
 * @author Gregory Morse
 */
public class DilatedExponentialMoments extends Sequence0 {
  private final Z mWeight;
  private long mN = -1;

  /**
   * Construct the series.
   * @param weight multiplier base w
   */
  protected DilatedExponentialMoments(final int weight) {
    mWeight = Z.valueOf(weight);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z factorial = Functions.FACTORIAL.z(mN);
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      final long k = d.longValueExact();
      final long j = mN / k;
      final Z scale = factorial.divide(Functions.FACTORIAL.z(k).multiply(Functions.FACTORIAL.z(j)));
      total = total.add(scale.multiply(mWeight.pow(k)).shiftLeft(j));
    }
    return total;
  }
}
