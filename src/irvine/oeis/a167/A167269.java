package irvine.oeis.a167;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A167269 Triangle read by rows, Pascal's triangle columns interleaved with 1's.
 * @author Gregory Morse
 */
public class A167269 extends LambdaTriangle {

  /** Construct the sequence. */
  public A167269() {
    super(0, 1, 1, (n, k) -> (k & 1) == 1 ? Z.ONE : Binomial.binomial(n - k / 2, k / 2));
  }
}
