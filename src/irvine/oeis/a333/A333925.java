package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A333925 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of Product_{j=2..k+1} 1/(1 - x^j).
 * @author Gregory Morse
 */
public class A333925 extends EulerProductArray {

  /** Construct the sequence. */
  public A333925() {
    super(0, (k, j, r) -> j > 1 && j <= k + 1L ? Z.ONE : Z.ZERO);
  }
}
