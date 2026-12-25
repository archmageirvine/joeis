package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A119457 Triangle read by rows: T(n, 1) = n, T(n, 2) = 2*(n-1) for n&gt;1 and T(n, k) = T(n-1, k-1) + T(n-2, k-2) for 2 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A119457 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A119457() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).subtract(k).add(1).multiply(Functions.FIBONACCI.z(Z.valueOf(k).add(1))));
  }
}
