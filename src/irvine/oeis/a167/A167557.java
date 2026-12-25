package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A167557 The lower left triangle of the ED1 array A167546.
 * @author Gregory Morse
 */
public class A167557 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A167557() {
    super(1, 1, 1, (n, m) -> new Q(Z.FOUR.pow(Z.valueOf(m).subtract(1)).multiply(Functions.FACTORIAL.z(Z.valueOf(m).subtract(1))).multiply(Functions.FACTORIAL.z(Z.valueOf(n).add(m).subtract(2))), Functions.FACTORIAL.z(Z.TWO.multiply(m).subtract(2))).toZ());
  }
}
