package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A302233 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1 + x^(k*j))/(1 + x^j).
 * @author Gregory Morse
 */
public class A302233 extends EulerProductArray {

  /** Construct the sequence. */
  public A302233() {
    super(1, (k, j, r) -> j % k == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? 1 : -1));
  }
}
