package irvine.oeis.a156;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156052 Triangle read by rows: T(n, k) = binomial(n, k)/Beta(n+1, n-k+1) + binomial(n, n-k)/Beta(n+1, k+1).
 * @author Gregory Morse
 */
public class A156052 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156052() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Binomial.binomial(2L * n - k + 1, n + 1).add(Binomial.binomial(n + k + 1, n + 1))).multiply(n + 1));
  }
}
