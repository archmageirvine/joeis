package irvine.oeis.a343;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A343053 Table read by ascending antidiagonals: T(k, n) is the maximum vertex sum in a perimeter-magic k-gon of order n.
 * @author Gregory Morse
 */
public class A343053 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A343053() {
    super(3, 3, 3, 1, (n, k) -> {
      final Q value = new Q(Z.TWO.multiply(k).subtract(3).multiply(n).add(1).subtract(Z.valueOf(k)
        .mod(Z.TWO).multiply(Z.ONE.subtract(Z.valueOf(n).mod(Z.TWO)))).multiply(n),
        2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
