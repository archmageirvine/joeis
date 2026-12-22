package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A320905 T(n, k) = binomial(2*n - 1 - k, k - 1)*hypergeom([2, 2, 1-k], [1, 1 - 2*k + 2*n], -1), triangle read by rows, T(n, k) for n &gt;= 1 and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A320905 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A320905() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(0, Z.TWO.multiply(n).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k), Z.TWO.multiply(n).subtract(Z.TWO
        .multiply(k)).add(1).add(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(j).add(2), Z.TWO))));
  }
}
