package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A305622 Triangle read by rows: T(n,k) is the number of chiral pairs of rows of n colors with exactly k different colors.
 * @author Gregory Morse
 */
public class A305622 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A305622() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(k), 2).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k))
        .subtract(Functions.STIRLING2.z(new Q(n, 2).ceiling(), Z.valueOf(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
