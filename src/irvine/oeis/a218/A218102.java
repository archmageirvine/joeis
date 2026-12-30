package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A218102 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+1)^(n-1) * (n*x)^n * A(n*x)^n/n! * exp(-(n+1)*n*x*A(n*x)).
 * @author Gregory Morse
 */
public class A218102 extends ImplicitWeightedExponentialSum {

  private final int mShift;

  /** Construct the sequence. */
  public A218102() {
    this(1, 1);
  }

  /**
   * Construct the sequence.
   * @param shift shift added to the summation index
   * @param power exponent of the dilated series
   */
  protected A218102(final int shift, final int power) {
    super(power);
    mShift = shift;
  }

  @Override
  protected Z weight(final int n, final int k) {
    // Expand shift*(m+shift)^(k-1)*m^n before taking the kth finite difference.
    Z sum = Z.ZERO;
    for (int j = 0; j < k; ++j) {
      sum = sum.multiply(mShift).add(Binomial.binomial(k - 1, j).multiply(Functions.STIRLING2.z(n + j, k)));
    }
    return sum.multiply(mShift);
  }
}
