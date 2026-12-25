package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A323952 Regular triangle read by rows where if k &gt; 1 then T(n, k) is the number of connected subgraphs of an n-cycle with any number of vertices other than 2 through k - 1, n &gt;= 1, 1 &lt;= k &lt;= n - 1. Otherwise T(n, 1) = n.
 * @author Gregory Morse
 */
public class A323952 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A323952() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).equals(Z.ONE) ? Z.valueOf(n) : Z.valueOf(n).subtract(k).add(1).multiply(n).add(1));
  }
}
