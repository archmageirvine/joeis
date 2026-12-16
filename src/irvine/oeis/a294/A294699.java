package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294699 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1-j^(k*j)*x^j)^j(k*j) in powers of x.
 * @author Gregory Morse
 */
public class A294699 extends EulerProductArray {

  /** Construct the sequence. */
  public A294699() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * j * (r + 1)).negate());
  }
}
