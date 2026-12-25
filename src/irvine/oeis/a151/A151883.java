package irvine.oeis.a151;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A151883 Let g be a permutation of [1..n] having say j_i cycles of length i, with Sum_i i*j_i = n; sequence gives Sum_g Sum_{i even} (j_i)^2.
 * @author Gregory Morse
 */
public class A151883 extends LambdaSequence {

  /** Construct the sequence. */
  public A151883() {
    super(1, A151883::sumCycleSquares);
  }

  private static Z sumCycleSquares(final long n) {
    final Z f = Functions.FACTORIAL.z(n);
    Z sum = Z.ZERO;
    for (long k = 2; k <= n; k += 2) {
      sum = sum.add(f.divide(k));
      if (2 * k <= n) {
        sum = sum.add(f.divide(k * k));
      }
    }
    return sum;
  }
}
