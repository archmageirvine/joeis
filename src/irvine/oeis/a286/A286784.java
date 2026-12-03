package irvine.oeis.a286;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A286784 Triangle read by rows: T(n, k) = binomial(2*n, n + k) * binomial(n + 1, k)/(n + 1).
 * @author Gregory Morse
 */
public class A286784 extends LambdaTriangle {

  /** Construct the sequence. */
  public A286784() {
    super(0, (n, k) -> Binomial.binomial(2L * n, n + (long) k).multiply(Binomial.binomial(n + 1L, k)).divide(n + 1L));
  }
}
