package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A089944 Square array, read by antidiagonals, where the n-th row is the n-th binomial transform of the natural numbers, with T(0,k) = (k+1) for k&gt;=0.
 * numbers, with T(0,k) = (k+1) for k&gt;=0.
 * @author Gregory Morse
 */
public class A089944 extends LambdaArray {

  /** Construct the sequence. */
  public A089944() {
    super(0, (n, k) -> k == 0 ? Z.ONE : Z.valueOf(n + 1L).pow(k - 1).multiply(n + k + 1L));
  }
}
