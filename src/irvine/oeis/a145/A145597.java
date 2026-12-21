package irvine.oeis.a145;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A145597 Generalized Narayana numbers, T(n, k) = 3/(n + 1)*binomial(n + 1, k + 2)*binomial(n + 1, k - 1), triangular array read by rows.
 * @author Gregory Morse
 */
public class A145597 extends LambdaTriangle {

  /** Construct the sequence. */
  public A145597() {
    super(2, 2, 1, (n, k) -> Binomial.binomial(n + 1, k + 2).multiply(Binomial.binomial(n + 1, k - 1))
            .multiply(3).divide(n + 1));
  }
}
