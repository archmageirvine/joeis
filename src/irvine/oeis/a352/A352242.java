package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A352242 Regular triangle T(n,k) = (n-k)*(n^3-k^3) for n&gt;=2 and 1 &lt;= k &lt;= n-1, read by rows.
 * @author Gregory Morse
 */
public class A352242 extends LambdaTable {

  /** Construct the sequence. */
  public A352242() {
    super(2, 2, r -> new Integer[] {1, r - 1}, (n, k) ->
      Z.valueOf(n).subtract(k).multiply(Z.valueOf(n).pow(3).subtract(Z.valueOf(k).pow(3))));
  }
}
