package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350269 Triangle read by rows, T(n, k) = (n - k)!*(n - 1)^k, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A350269 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350269() {
    super(0, (n, k) -> Functions.FACTORIAL.z(n - k).multiply(Z.valueOf(n - 1).pow(k)));
  }
}
