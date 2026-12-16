package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A316723 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j=1..k} (1+x^j)/(1-x^j).
 * @author Gregory Morse
 */
public class A316723 extends EulerProductArray {

  /** Construct the sequence. */
  public A316723() {
    super(0, (k, j, r) -> j <= k && (r & 1) != 0 ? Z.TWO : Z.ZERO);
  }
}
