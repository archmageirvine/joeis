package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A383843 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where column k is the expansion of 1/Product_{j=0..k} (1 - j*x)^2.
 * @author Gregory Morse
 */
public class A383843 extends EulerProductArray {

  /** Construct the sequence. */
  public A383843() {
    super(0, (k, j, r) -> j == 1 ? powerSum(k, r).multiply2() : Z.ZERO);
  }
}
