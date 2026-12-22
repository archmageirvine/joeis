package irvine.oeis.a297;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A297898 Triangle read by rows, T(n, k) = (-1)^(n-k)*binomial(n,k)*hypergeom([k - n, n + 1], k + 1, 2), for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A297898 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A297898() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(j), Z.valueOf(j)))));
  }
}
