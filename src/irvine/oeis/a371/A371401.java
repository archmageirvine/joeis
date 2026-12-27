package irvine.oeis.a371;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A371401 Triangle read by rows: T(n, k) = [x^k] (n*x + 1)*Hypergeometric([-n, -n + 1], [1], x).
 * @author Gregory Morse
 */
public class A371401 extends LambdaTriangle {

  private static Z coefficient(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(Binomial.binomial(n - 1, k));
  }

  /** Construct the sequence. */
  public A371401() {
    super(0, (n, k) -> k == 0 ? Z.ONE : coefficient(n, k).add(coefficient(n, k - 1).multiply(n)));
  }
}
