package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A181670 Triangle read by rows: T(n,k) = 2^(n-1) mod prime(k), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A181670 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A181670() {
    super(1, 1, 1, (n, k) -> Z.TWO.modPow(n - 1, Functions.PRIME.z(k)));
  }
}
