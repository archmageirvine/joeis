package irvine.oeis.a360;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360560 Triangle read by rows. T(n, k) = (1/2) * C(n, k) * C(3*n - 1, n) for n &gt; 0 and T(0, 0) = 1.
 * @author Gregory Morse
 */
public class A360560 extends LambdaTriangle {

  /** Construct the sequence. */
  public A360560() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Binomial.binomial(n, k).multiply(Binomial.binomial(3L * n - 1, n)).divide2());
  }
}
