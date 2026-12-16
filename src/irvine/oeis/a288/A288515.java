package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A288515 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} ((1 + x^j)/(1 - x^j))^k.
 * @author Gregory Morse
 */
public class A288515 extends EulerProductArray {

  /** Construct the sequence. */
  public A288515() {
    super(0, (k, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(2L * k));
  }
}
