package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A279928 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} 1/(1+x^j)^(j*k) in powers of x.
 * @author Gregory Morse
 */
public class A279928 extends EulerProductArray {

  /** Construct the sequence. */
  public A279928() {
    super(0, (k, j, r) -> Z.valueOf((r & 1) == 0 ? j * k : -j * k));
  }
}
