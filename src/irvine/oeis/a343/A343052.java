package irvine.oeis.a343;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A343052 Table read by ascending antidiagonals: T(k, n) is the minimum vertex sum in a perimeter-magic k-gon of order n.
 * @author Gregory Morse
 */
public class A343052 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A343052() {
    super(3, 3, 3, 1, (n, k) -> {
      final Q value = new Q(Z.ONE.add(n).add(Z.valueOf(k).mod(Z.TWO).multiply(Z.ONE
        .subtract(Z.valueOf(n).mod(Z.TWO)))).multiply(n), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
