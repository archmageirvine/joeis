package irvine.oeis.a342;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342758 Array read by ascending antidiagonals: T(k, n) is the maximum value of the magic constant in a perimeter-magic k-gon of order n.
 * @author Gregory Morse
 */
public class A342758 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342758() {
    super(3, 3, 3, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).pow(2).subtract(2).multiply(n).add(k).add(Z.valueOf(n).mod(Z.valueOf(2))
        .subtract(1).multiply(Z.valueOf(k).mod(Z.valueOf(2)))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
