package irvine.oeis.a178;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178343 Triangle T(n,m)= binomial(n, m)/Beta(m + 1, n - m + 1) read by rows.
 * @author Gregory Morse
 */
public class A178343 extends LambdaTriangle {

  /** Construct the sequence. */
  public A178343() {
    super(0, (n, k) -> Binomial.binomial(n, k).square().multiply(n + 1));
  }
}
