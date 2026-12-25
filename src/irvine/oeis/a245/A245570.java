package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A245570 Rectangular array A read by (upward) antidiagonals: A(n,k) = n/gcd(n,10^k), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A245570 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A245570() {
    super(1, 1, 1, 1, (n, k) -> new Q(n, Functions.GCD.z(Z.valueOf(n), Z.valueOf(10).pow(k))).toZ());
  }
}
