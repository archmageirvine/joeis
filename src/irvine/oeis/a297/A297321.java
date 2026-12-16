package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A297321 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1 + j*x^j)^k.
 * @author Gregory Morse
 */
public class A297321 extends EulerProductArray {

  /** Construct the sequence. */
  public A297321() {
    super(0, (k, j, r) -> Z.valueOf(-j).pow(r).multiply(-k));
  }
}
