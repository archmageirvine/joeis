package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A176088 Table T(n,k) = ceiling(10^n/(10^k-1)), n &gt;= 0, k &gt;= 1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A176088 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A176088() {
    super(0, 0, 1, 1, (n, k) -> new Q(Z.valueOf(10).pow(n), Z.valueOf(10).pow(k).subtract(1)).ceiling());
  }
}
