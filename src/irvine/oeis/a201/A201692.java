package irvine.oeis.a201;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.SignedClusterAvoidanceSequence;

/**
 * A201692 Number of permutations that avoid the consecutive pattern 1423.
 * @author Gregory Morse
 */
public class A201692 extends SignedClusterAvoidanceSequence {

  @Override
  protected Z signedWeight(final int n) {
    // Signed sum of Dotsenko and Khoroshkin's chain recurrence for 1423.
    Z sum = Z.ZERO;
    for (int k = 1; 2 * k <= n - 2; ++k) {
      final Z term = Binomial.binomial(n - k - 2, k).multiply(weight(n - 2 * k - 1));
      sum = (k & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
