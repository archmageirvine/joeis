package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A171881 Square array, read by antidiagonals, where T(n,k)=n^^k for n&gt;=0, k&gt;=1.
 * @author Gregory Morse
 */
public class A171881 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A171881() {
    super(0, 0, 1, 1, (n, k) -> n == 0 ? (k == 1 ? Z.ZERO : Z.ONE) : Z.valueOf(n).pow(Z.valueOf(n).pow(k - 1)));
  }
}
