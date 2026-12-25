package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A162995 A scaled version of triangle A162990.
 * @author Gregory Morse
 */
public class A162995 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A162995() {
    super(1, 1, 1, (n, m) -> new Q(Functions.FACTORIAL.z(Z.valueOf(n).add(1)), Functions.FACTORIAL.z(Z.valueOf(m).add(1))).toZ());
  }
}
