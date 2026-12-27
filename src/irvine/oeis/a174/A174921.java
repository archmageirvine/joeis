package irvine.oeis.a174;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174921 Triangle read by rows: T(n,k) = 1 + (A022168(n,k) - binomial(n,k))^2.
 * @author Gregory Morse
 */
public class A174921 extends LambdaTriangle {
  /** Construct the sequence. */
  public A174921() {
    super(0, (n, k) -> Binomial.gaussianBinomial(n, k, 4).subtract(Binomial.binomial(n, k)).square().add(1));
  }
}
