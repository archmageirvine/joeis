package irvine.oeis.a174;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174127 Triangle T(n, k) = (n-k)^3 * binomial(n-1, k-1)^3 with T(n, 0) = T(n, n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A174127 extends LambdaTriangle {

  /** Construct the sequence. */
  public A174127() {
    super(0, (n, k) -> k == 0 || k.equals(n) ? Z.ONE : Binomial.binomial(n - 1, k - 1).multiply(n - k).pow(3));
  }
}
