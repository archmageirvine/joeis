package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176419 Triangle read by rows: T(n,k) = A022168(n,k)*n!/binomial(n,k) + 1 - n!.
 * @author Gregory Morse
 */
public class A176419 extends LambdaTriangle {

  /** Construct the sequence. */
  public A176419() {
    super(0, (n, k) -> Functions.FACTORIAL.z(n)
      .multiply(Binomial.gaussianBinomial(n, k, 4)).divide(Binomial.binomial(n, k))
      .add(1).subtract(Functions.FACTORIAL.z(n)));
  }
}
