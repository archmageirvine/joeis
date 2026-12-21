package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A355006 Triangle read by rows. T(n, k) = n^(n - k) * |Stirling1(n, k)|.
 * @author Gregory Morse
 */
public class A355006 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A355006() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).longValueExact())
        .multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
