package irvine.oeis.a342;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342757 Array read by ascending antidiagonals: T(k, n) is the minimum value of the magic constant in a perimeter-magic k-gon of order n.
 * @author Gregory Morse
 */
public class A342757 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342757() {
    super(3, 3, 3, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(1).subtract(Z.valueOf(n).mod(Z.valueOf(2))).multiply(Z.valueOf(k)
        .mod(Z.valueOf(2))).add(Z.valueOf(k).pow(2).subtract(Z.valueOf(2).multiply(k)).add(2)
        .multiply(n)).add(k), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
