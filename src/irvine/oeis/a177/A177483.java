package irvine.oeis.a177;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A177483 Number of permutations of n avoiding the pattern 1231'.
 * @author Gregory Morse
 */
public class A177483 extends Sequence0 {

  private final List<Z> mScaled = new ArrayList<>();
  private final List<Z> mDenominator = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mScaled.size();
    if (n == 0) {
      mScaled.add(Z.ZERO);
      mDenominator.add(Z.ONE);
      return Z.ONE;
    }
    // Substitute 2*x in the e.g.f. after removing the initial constant 1.
    // The numerator becomes 2*x*exp(x). The denominator has scaled
    // coefficients (-3)^floor(k/2) for even k, and their negatives for odd k.
    mDenominator.add(Z.valueOf(-3).pow(n / 2).multiply((n & 1) == 0 ? 1 : -1));
    Z sum = Z.valueOf(2L * n);
    Z binomial = Z.ONE;
    for (int k = 1; k < n; ++k) {
      binomial = binomial.multiply(n - k + 1).divide(k);
      sum = sum.subtract(binomial.multiply(mDenominator.get(k)).multiply(mScaled.get(n - k)));
    }
    mScaled.add(sum);
    return sum.shiftRight(n);
  }
}
