package irvine.oeis.a140;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140183 Triangle read by rows, binomial transform of an infinite lower triangular matrix with (1,2,1,2,1,2,...) in the main diagonal, (1,1,1,...) in the subdiagonal and the rest zeros.
 * in the main diagonal, (1,1,1,...) in the subdiagonal and the rest zeros.
 * @author Gregory Morse
 */
public class A140183 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140183() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(1 + (k & 1))
        .add(Binomial.binomial(n, k + 1L)));
  }
}
