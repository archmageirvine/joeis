package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PermutationCycleCounter;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A346085 Number T(n,k) of permutations of [n] such that k is the GCD of the cycle lengths; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A346085 extends LambdaTriangle {

  /** Construct the sequence. */
  public A346085() {
    super(0, A346085::exactGcd);
  }

  private static Z exactGcd(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (n % k != 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int d = 1; d <= n / k; ++d) {
      if (n % (k * d) == 0) {
        sum = sum.add(PermutationCycleCounter.multiples(n, k * d, true).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum;
  }
}
