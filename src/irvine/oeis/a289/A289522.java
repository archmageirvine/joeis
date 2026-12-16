package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A289522 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=0} ((1 + x^(2*j+1))/(1 - x^(2*j+1)))^k.
 * @author Gregory Morse
 */
public class A289522 extends EulerProductArray {

  /** Construct the sequence. */
  public A289522() {
    super(0, (k, j, r) -> (j & r & 1) == 0 ? Z.ZERO : Z.valueOf(2L * k));
  }
}
