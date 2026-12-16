package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286180 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of (Product_{j&gt;0} (1 + x^j) * (1 - x^(2*j)))^k in powers of x.
 * @author Gregory Morse
 */
public class A286180 extends EulerProductArray {

  /** Construct the sequence. */
  public A286180() {
    super(0, (k, j, r) -> Z.valueOf(((r & 1) == 0 ? -k : k) - ((j & 1) == 0 ? k : 0)));
  }
}
