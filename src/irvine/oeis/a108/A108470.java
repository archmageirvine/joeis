package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A108470 Table read by antidiagonals: T(n,k) = number of labeled partitions of (n,k) into pairs (i,j).
 * @author Gregory Morse
 */
public class A108470 extends LambdaTriangle {

  /** Construct the sequence. */
  public A108470() {
    super(1, 1, 1, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 1; j <= Math.min(k, n - k + 1); ++j) {
        sum = sum.add(Functions.FACTORIAL.z(j).multiply(Functions.STIRLING2.z(k, j)).multiply(Functions.STIRLING2.z(n - k + 1, j)));
      }
      return sum;
    });
  }
}
