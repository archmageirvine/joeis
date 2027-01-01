package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A094263 Triangle read by rows: for 1 &lt;= k &lt;= n, a(n, k) = n^k mod k.
 * @author Gregory Morse
 */
public class A094263 extends LambdaTriangle {

  /** Construct the sequence. */
  public A094263() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).modPow(k, Z.valueOf(k)));
  }
}
