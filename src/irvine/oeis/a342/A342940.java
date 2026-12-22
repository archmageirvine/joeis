package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A342940 Triangle read by rows: T(n, k) is the Skolem number of the parallelogram graph P_{n, k}, with 1 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A342940 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A342940() {
    super(2, 2, 2, (n, k) -> Z.valueOf(k).multiply(n).subtract(Z.TWO.multiply(k)).subtract(n).add(4));
  }
}
