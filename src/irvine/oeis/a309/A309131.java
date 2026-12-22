package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A309131 Triangle read by rows: T(n, k) = (n - k)*prime(1 + k), with 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A309131 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A309131() {
    super(1, 1, 0, (n, k) -> Z.valueOf(n).subtract(k).multiply(Functions.PRIME.z(Z.ONE.add(k))));
  }
}
