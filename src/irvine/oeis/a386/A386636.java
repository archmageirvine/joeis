package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A386636 Triangle read by rows where T(n,k) is the number of inseparable type set partitions of {1..n} into k blocks.
 * @author Gregory Morse
 */
public class A386636 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    // Choose the elements outside the unique large block.
    Z sum = Z.ZERO;
    if (k > 0) {
      for (int j = k - 1; j < n / 2; ++j) {
        sum = sum.add(Binomial.binomial(n, j).multiply(Functions.STIRLING2.z(j, k - 1)));
      }
    }
    return sum;
  }
}
