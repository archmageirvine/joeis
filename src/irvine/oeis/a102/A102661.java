package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A102661 Triangle of partial sums of Stirling numbers of 2nd kind (A008277): T(n,k) = Sum_{i=1..k} Stirling2(n,i), 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A102661 extends LambdaTriangle {

  /** Construct the sequence. */
  public A102661() {
    super(1, 1, 1, A102661::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      sum = sum.add(Functions.STIRLING2.z(n, j));
    }
    return sum;
  }
}
