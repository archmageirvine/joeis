package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A326728 A(n, k) = n*(k - 1)*k/2 - k, square array for n &gt;= 0 and k &gt;= 0 read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A326728 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A326728() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).subtract(1).multiply(n).multiply(k), 2).subtract(k);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
