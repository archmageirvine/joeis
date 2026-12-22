package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A350297 Triangle read by rows: T(n,k) = n!*(n-1)^k/k!.
 * @author Gregory Morse
 */
public class A350297 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A350297() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n).multiply(Z.valueOf(n).subtract(1).pow(k)), Functions.FACTORIAL.z(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
