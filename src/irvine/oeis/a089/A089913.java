package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A089913 Table T(n,k) = lcm(n,k)/gcd(n,k) = n*k/gcd(n,k)^2 read by antidiagonals (n &gt;= 1, k &gt;= 1).
 * @author Gregory Morse
 */
public class A089913 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A089913() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(n).multiply(k), Functions.GCD.z(Z.valueOf(n), Z.valueOf(k)).square()).toZ());
  }
}
