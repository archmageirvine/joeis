package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A389641 Array read by ascending antidiagonals: A(n, k) = Sum_{j=0..floor(n/k)} n!/((j!)^k*(n - j*k)!) for k &gt; 0 and A(n, 0) = 1.
 * @author Gregory Morse
 */
public class A389641 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A389641() {
    super(0, 0, 0, 1, (n, k) -> {
      Z sum = Z.ONE;
      if (k > 0) {
        for (int j = 1; j <= n / k; ++j) {
          sum = sum.add(Functions.FALLING_FACTORIAL.z(n, j * k).divide(Functions.FACTORIAL.z(j).pow(k)));
        }
      }
      return sum;
    });
  }
}
