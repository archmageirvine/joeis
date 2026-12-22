package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141617 Triangle read by rows: T(n, k) = binomial(n,k)*prime(k)*prime(n-k), for 1 &lt;= k &lt;= n-1, n &gt;= 1, with T(0, 0) = 1, T(n, 0) = T(n, n) = prime(n).
 * @author Gregory Morse
 */
public class A141617 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141617() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : ((Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Functions.PRIME.z(n) : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.PRIME.z(k)).multiply(Functions.PRIME.z(Z.valueOf(n).subtract(k)))));
  }
}
