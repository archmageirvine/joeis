package irvine.oeis.a394;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A394440 a(n) = Sum_{k=0..n} Sum_{j=0..k} 2^(n - j) * j! * Stirling2(n, j). Row sums of A394442.
 * @author Gregory Morse
 */
public class A394440 extends LambdaSequence {

  /** Construct the sequence. */
  public A394440() {
    super(0, n -> rowSum(Math.toIntExact(n)));
  }

  private static Z rowSum(final int n) {
    Z result = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      result = result.add(Functions.STIRLING2.z(n, j).multiply(Functions.FACTORIAL.z(j)).shiftLeft(n - j).multiply(n - j + 1));
    }
    return result;
  }
}
