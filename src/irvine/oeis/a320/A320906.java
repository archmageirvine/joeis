package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A320906 T(n, k) = binomial(2*n - k, k - 1)*hypergeom([2, 2, 1 - k], [1, 2*(1 - k + n)], -1), triangle read by rows, T(n,k) for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A320906 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A320906() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.TWO.multiply(n).add(1).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.TWO.multiply(n).add(1).subtract(k), Z.TWO.multiply(n).add(2)
        .subtract(Z.TWO.multiply(k)).add(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(j).add(2), Z.TWO))));
  }
}
