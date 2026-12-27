package irvine.oeis.a367;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A367267 Triangle read by rows. T(n, k) = binomial(n, k) * binomial(n - 1, k - 1).
 * @author Gregory Morse
 */
public class A367267 extends LambdaTriangle {

  /** Construct the sequence. */
  public A367267() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Binomial.binomial(n, k).multiply(Binomial.binomial(n - 1, k - 1)));
  }
}
