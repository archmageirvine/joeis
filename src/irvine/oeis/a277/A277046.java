package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A277046 Triangle read by rows: T(n,k) = 2^n - n + k - 1 for n &gt;= 1, with 1 &lt;= k &lt;= 2n-1.
 * @author Gregory Morse
 */
public class A277046 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A277046() {
    super(1, 1, 1, 1, n -> Math.toIntExact(2L * n - 1), (n, k) -> Z.ONE.shiftLeft(n).subtract(n).add(k).subtract(1));
  }
}
