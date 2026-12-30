package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A161381 Triangle read by rows: T(n,k) = n!*2^k/(n-k)! (n &gt;= 0, 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A161381 extends LambdaTriangle {

  /** Construct the sequence. */
  public A161381() {
    super(0, (n, k) -> Functions.FALLING_FACTORIAL.z(n, k).shiftLeft(k));
  }
}
