package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A327488 T(n, k) = 1 + NAND(k - 1, n - k), where NAND is the Sheffer stroke operating bitwise on the inputs, triangle read by rows, T(n, k) for n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A327488 extends LambdaTriangle {

  // One more than the mask for the longer of the two operands.
  static long limit(final int a, final int b) {
    return a + b == 0 ? 1 : 2L * Integer.highestOneBit(a | b);
  }

  /** Construct the sequence. */
  public A327488() {
    super(1, 0, 0, (n, k) -> Z.valueOf(limit(k, n - k) - (k & (n - k))));
  }
}
