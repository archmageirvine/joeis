package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A290307 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1 + x^j)/(1 + x^(k*j)).
 * @author Gregory Morse
 */
public class A290307 extends EulerProductArray {

  /** Construct the sequence. */
  public A290307() {
    super(1, (k, j, r) -> j % k == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? -1 : 1));
  }
}
