package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286352 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} 1/(1 + x^j)^k.
 * @author Gregory Morse
 */
public class A286352 extends EulerProductArray {

  /** Construct the sequence. */
  public A286352() {
    super(0, (k, j, r) -> Z.valueOf((r & 1) == 0 ? k : -k));
  }
}
