package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A284993 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} 1/(1+x^j)^(j^k) in powers of x.
 * @author Gregory Morse
 */
public class A284993 extends EulerProductArray {

  /** Construct the sequence. */
  public A284993() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k).multiply((r & 1) == 0 ? 1 : -1));
  }
}
