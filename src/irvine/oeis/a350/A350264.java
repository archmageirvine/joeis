package irvine.oeis.a350;

import irvine.math.polynomial.ScaledTouchard;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350264 a(n) = Sum_{k=0..n} BellPolynomial(n, k), row sums of A350263.
 * @author Gregory Morse
 */
public class A350264 extends LambdaSequence {

  /** Construct the sequence. */
  public A350264() {
    super(0, n -> rowSum(Math.toIntExact(n)));
  }

  private static Z rowSum(final int n) {
    Z result = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      result = result.add(ScaledTouchard.value(n, k, 1));
    }
    return result;
  }
}
