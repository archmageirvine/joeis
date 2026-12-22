package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A120889 Triangle read by rows: T(n,k) = gcd(k,ceiling(n/k)) (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A120889 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A120889() {
    super(1, 1, 1, (n, k) -> Functions.GCD.z(Z.valueOf(k), new Q(n, k).ceiling()));
  }
}
