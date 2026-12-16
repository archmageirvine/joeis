package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294947 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of exp(-Sum_{j&gt;0} sigma_k(j)*x^j/j) in powers of x.
 * @author Gregory Morse
 */
public class A294947 extends EulerProductArray {

  /** Construct the sequence. */
  public A294947() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(j * r + k - 1).negate());
  }
}
