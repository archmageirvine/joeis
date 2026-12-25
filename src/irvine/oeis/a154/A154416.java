package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A154416 Maximal Stirling numbers of the first kind.
 * @author Gregory Morse
 */
public class A154416 extends LambdaSequence {

  /** Construct the sequence. */
  public A154416() {
    super(0, n -> A154416.entry(Math.toIntExact(n)));
  }

  private static Z entry(final int n) {
    Z result = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      result = result.max(Functions.STIRLING1.z(n, k));
    }
    return result;
  }
}
