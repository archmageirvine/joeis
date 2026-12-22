package irvine.oeis.a145;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A145596 Triangular array of generalized Narayana numbers: T(n, k) = 2*binomial(n + 1, k + 1)*binomial(n + 1, k - 1)/(n + 1).
 * @author Gregory Morse
 */
public class A145596 extends LambdaTriangle {

  /** Construct the sequence. */
  public A145596() {
    super(1, 1, 1, (n, k) -> Binomial.binomial(n + 1, k + 1).multiply(Binomial.binomial(n + 1, k - 1))
            .multiply(2).divide(n + 1));
  }
}
