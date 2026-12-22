package irvine.oeis.a342;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342719 Array read by ascending antidiagonals: T(k, n) is the sum of the consecutive positive integers from 1 to (n - 1)*k placed along the perimeter of an n-th order perimeter-magic k-gon.
 * @author Gregory Morse
 */
public class A342719 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342719() {
    super(3, 3, 3, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).subtract(1).multiply(n).multiply(Z.valueOf(k).subtract(1).multiply(n).add(1)),
        2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
