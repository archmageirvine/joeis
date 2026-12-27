package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A327490 T(n, k) = 1 + IFF(k - 1, n - k), where IFF is Boolean equality evaluated bitwise on the inputs, triangle read by rows, T(n, k) for n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A327490 extends LambdaTriangle {

  /** Construct the sequence. */
  public A327490() {
    super(1, 0, 0, (n, k) -> Z.valueOf(A327488.limit(k, n - k) - (k ^ (n - k))));
  }
}
