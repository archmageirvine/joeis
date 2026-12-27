package irvine.oeis.a086;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005425;
import irvine.oeis.triangle.Triangle;

/**
 * A086364 Triangle read by rows: S_D(n,k) = "Type D" Stirling numbers of the second kind.
 * @author Gregory Morse
 */
public class A086364 extends Triangle {

  private final DirectSequence mF = DirectSequence.create(new A005425());

  @Override
  protected Z compute(final int n, final int k) {
    // Exclude the blocks {i,-i} by inclusion-exclusion from type B (A085483).
    Z sum = Z.ZERO;
    for (int j = 0; j <= k + 1; ++j) {
      final Z t = Binomial.binomial(n + 1, j).multiply(mF.a(k + 1 - j)).multiply(Functions.STIRLING2.z(n + 1 - j, k + 1 - j));
      sum = (j & 1) == 0 ? sum.add(t) : sum.subtract(t);
    }
    return sum;
  }
}
