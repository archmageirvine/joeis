package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A207409 Triangular array: T(n,k) = prime(n) mod prime(k), 1 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A207409 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A207409() {
    super(2, 1, 1, (n, k) -> Functions.PRIME.z(Z.valueOf(n).add(1)).mod(Functions.PRIME.z(k)));
  }
}
