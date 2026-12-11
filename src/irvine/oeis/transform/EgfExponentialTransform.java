package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Factorial-scaled coefficients of the exponential of an EGF.
 * @author Gregory Morse
 */
public class EgfExponentialTransform extends MemorySequence {

  private final Sequence mExponent;
  private final List<Z> mWeights = new ArrayList<>();

  /**
   * Construct the unit-constant exponential of a zero-constant EGF.
   * @param exponent coefficients of the exponent, scaled by factorial and beginning at degree 1
   */
  public EgfExponentialTransform(final Sequence exponent) {
    mExponent = exponent;
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n == 0) {
      return Z.ONE;
    }
    mWeights.add(mExponent.next());
    // A'(x) = B'(x)*A(x), for A(x) = exp(B(x)).
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final Z weight = mWeights.get(j - 1);
      if (!weight.isZero()) {
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(weight).multiply(a(n - j)));
      }
    }
    return sum;
  }
}
