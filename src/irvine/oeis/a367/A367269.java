package irvine.oeis.a367;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A367269 Triangle T(n, k) read by rows and based on A042948 yields a permutation of the natural numbers.
 * @author Gregory Morse
 */
public class A367269 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A367269() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).add(1).multiply(Z.valueOf(n).add(2)), 2).add(Z.valueOf(n).mod(Z.valueOf(2))
        .multiply(n)).subtract(Z.valueOf(2).multiply(k)).add(Z.valueOf(k).mod(Z.valueOf(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
