package irvine.oeis.a344;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A344725 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals downwards, where T(n,k) = Sum_{j=1..n} floor(n/j)^k.
 * @author Gregory Morse
 */
public class A344725 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A344725() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(1, n, j -> new Q(n, j).floor().pow(k)));
  }
}
