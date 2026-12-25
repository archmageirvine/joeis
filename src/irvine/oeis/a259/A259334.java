package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A259334 Triangle read by rows: T(n, k) = k * (n - 1)! * n^(n - k - 1) / (n - k)!.
 * @author Gregory Morse
 */
public class A259334 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A259334() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1)).multiply(k)).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact())).divide(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k))).toZ());
  }
}
