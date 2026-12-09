package irvine.oeis.a140;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140182 Binomial transform of an infinite bidiagonal matrix with (1,3,1,3,1,3,...) in the main diagonal, (1,1,1,...) in the subdiagonal, the rest zeros.
 * (1,1,1,...) in the subdiagonal, the rest zeros.
 * @author Gregory Morse
 */
public class A140182 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140182() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(1 + 2 * (k & 1))
        .add(Binomial.binomial(n, k + 1L)));
  }
}
