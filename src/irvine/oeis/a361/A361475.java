package irvine.oeis.a361;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A361475 Array read by ascending antidiagonals:  A(n, k) = (k^n - 1)/(k - 1), with k &gt;= 2.
 * @author Gregory Morse
 */
public class A361475 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A361475() {
    super(0, 0, 2, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).pow(n).subtract(1), Z.valueOf(k).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
