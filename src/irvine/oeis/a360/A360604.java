package irvine.oeis.a360;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360604 Triangle read by rows. T(n, k) = 2^binomial(n - k, 2) * binomial(n - 1, k - 1).
 * @author Gregory Morse
 */
public class A360604 extends LambdaTriangle {

  /** Construct the sequence. */
  public A360604() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Binomial.binomial(n - 1, k - 1).shiftLeft((long) (n - k) * (n - k - 1) / 2));
  }
}
