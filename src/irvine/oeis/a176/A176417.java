package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176417 Triangle read by rows: T(n,k) = A022166(n,k)*n!/binomial(n,k) + 1 - n!.
 * @author Gregory Morse
 */
public class A176417 extends LambdaTriangle {

  /** Construct the sequence. */
  public A176417() {
    super(0, (n, k) -> Functions.FACTORIAL.z(n)
      .multiply(Binomial.gaussianBinomial(n, k, 2)).divide(Binomial.binomial(n, k))
      .add(1).subtract(Functions.FACTORIAL.z(n)));
  }
}
