package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A380977 Triangle read by rows: T(n,m) (1&lt;=m&lt;=n) = number of surjections f:[n]-&gt;[m] with f(n) != f(j), j&lt;n.
 * @author Gregory Morse
 */
public class A380977 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A380977() {
    super(1, 1, 1, (n, m) -> Functions.FACTORIAL.z(m).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(1), Z.valueOf(m).subtract(1))));
  }
}
