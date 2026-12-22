package irvine.oeis.a344;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A344824 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = Sum_{j=1..n} floor(n/j) * (-k)^(j-1).
 * @author Gregory Morse
 */
public class A344824 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A344824() {
    super(1, 1, 0, -1, (n, k) ->
      Integers.SINGLETON.sum(1, n,
        j -> ((Z.valueOf(k).equals(Z.ZERO) && Z.valueOf(j).equals(Z.ONE)) ? Z.ONE : Z.valueOf(k).negate()
        .pow(Z.valueOf(j).subtract(1))).multiply(new Q(n, j).floor())));
  }
}
