package irvine.oeis.a187;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A187552 Triangle a(n,k) = binomial(n,k)*binomial(n+1,k+1)*binomial(n+2,k+2) read by rows.
 * @author Gregory Morse
 */
public class A187552 extends LambdaTriangle {

  /** Construct the sequence. */
  public A187552() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Binomial.binomial(n + 1, k + 1)).multiply(Binomial.binomial(n + 2, k + 2)));
  }
}
