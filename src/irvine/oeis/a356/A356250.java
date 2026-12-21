package irvine.oeis.a356;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A356250 Square array T(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = Sum_{j=1..n} (j * floor(n/j))^k.
 * @author Gregory Morse
 */
public class A356250 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A356250() {
    super(1, 1, 0, -1, (n, k) -> Integers.SINGLETON.sum(1, n, j -> new Q(n, j).floor().multiply(j).pow(k)));
  }
}
