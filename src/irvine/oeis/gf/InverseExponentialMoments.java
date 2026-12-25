package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Recover a(k) from Sum_{k &gt;= 0} a(k)*x^k*exp(-r(k)*x)/k!.
 * @author Gregory Morse
 */
public class InverseExponentialMoments extends Sequence0 {
  private final List<Z> mValues = new ArrayList<>();
  private final List<Z> mNegativeRates = new ArrayList<>();
  private final LongFunction<Z> mRate;
  private final boolean mGeometric;

  /**
   * Construct the inverse moment sequence.
   * @param rate map from k to r(k)
   * @param geometric use 1/(1-x) rather than 1 for the right hand side
   */
  protected InverseExponentialMoments(final LongFunction<Z> rate, final boolean geometric) {
    mRate = rate;
    mGeometric = geometric;
  }

  @Override
  public Z next() {
    final int n = mValues.size();
    Z total = mGeometric ? Functions.FACTORIAL.z(n) : n == 0 ? Z.ONE : Z.ZERO;
    Z binomial = Z.ONE;
    for (int k = 0; k < n; ++k) {
      total = total.subtract(mValues.get(k).multiply(mNegativeRates.get(k).pow(n - k)).multiply(binomial));
      binomial = binomial.multiply(n - k).divide(k + 1);
    }
    mValues.add(total);
    mNegativeRates.add(mRate.apply(n).negate());
    return total;
  }
}
