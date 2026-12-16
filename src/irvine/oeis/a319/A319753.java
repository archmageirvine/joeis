package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A319753 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1 - x^j)/(1 - k*x^j).
 * @author Gregory Morse
 */
public class A319753 extends EulerProductArray {

  /** Construct the sequence. */
  public A319753() {
    super(0, (k, j, r) -> Z.valueOf(k).pow(r).subtract(1));
  }
}
