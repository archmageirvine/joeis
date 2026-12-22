package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A344479 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where T(n,k) = Sum_{1 &lt;= x_1, x_2, ..., x_k &lt;= n} gcd(x_1, x_2, ..., x_k).
 * @author Gregory Morse
 */
public class A344479 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A344479() {
    super(1, 1, 1, -1, (n, k) ->
      Integers.SINGLETON.sum(1, n, j -> Functions.PHI.z(j).multiply(new Q(n, j).floor().pow(k))));
  }
}
