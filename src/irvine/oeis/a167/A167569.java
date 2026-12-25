package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A167569 The lower left triangle of the ED2 array A167560.
 * @author Gregory Morse
 */
public class A167569 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A167569() {
    super(1, 1, 1, (n, m) -> new Q(Z.FOUR.pow(Z.valueOf(m).subtract(1)).multiply(Functions.FACTORIAL.z(Z.valueOf(m).subtract(1))).multiply(Functions.FACTORIAL.z(Z.valueOf(n).add(m).subtract(1))), Functions.FACTORIAL.z(Z.TWO.multiply(m).subtract(1))).toZ());
  }
}
