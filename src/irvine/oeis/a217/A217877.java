package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A217877 Triangle read by rows: minimum inversion terminator in rooted labeled trees.
 * @author Gregory Morse
 */
public class A217877 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A217877() {
    super(2, 2, 0, (n, k) -> (Z.valueOf(k).equals(Z.ZERO) ? new Q(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1))) : new Q(Functions.FACTORIAL.z(k).multiply(Z.valueOf(n).subtract(k).subtract(1))).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).subtract(2).longValueExact()))).toZ());
  }
}
