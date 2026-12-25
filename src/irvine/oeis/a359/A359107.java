package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A359107 Triangle read by rows, T(n, k) = Sum_{j=0..k} Stirling2(n, j) = Sum_{j=0..k} A048993(n, j).
 * @author Gregory Morse
 */
public class A359107 extends LambdaTriangle {

  /** Construct the sequence. */
  public A359107() {
    super(0, A359107::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      sum = sum.add(Functions.STIRLING2.z(n, j));
    }
    return sum;
  }
}
