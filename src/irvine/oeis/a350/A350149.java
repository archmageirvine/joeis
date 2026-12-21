package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A350149 Triangle read by rows: T(n, k) = n^(n-k)*k!.
 * @author Gregory Morse
 */
public class A350149 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A350149() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).longValueExact())
        .multiply(Functions.FACTORIAL.z(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
