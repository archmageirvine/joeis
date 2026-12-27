package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176283 Triangle T(n,k) = 1 + A000537(n) - A000537(k) - A000537(n-k), read by rows.
 * @author Gregory Morse
 */
public class A176283 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176283() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).square().multiply(Z.valueOf(n).add(1).square()).add(4).subtract(Z.valueOf(k).square()
        .multiply(Z.valueOf(k).add(1).square())).subtract(Z.valueOf(n).subtract(k).square()
        .multiply(Z.valueOf(n).subtract(k).add(1).square())), 4);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
