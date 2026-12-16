package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286950 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1 - x^j)/(1 - x^(k*j))^k.
 * @author Gregory Morse
 */
public class A286950 extends EulerProductArray {

  /** Construct the sequence. */
  public A286950() {
    super(0, (k, j, r) -> Z.valueOf(k != 0 && j % k == 0 ? k - 1 : -1));
  }
}
