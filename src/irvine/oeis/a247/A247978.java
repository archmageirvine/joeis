package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A247978 Number of permutations of [n] that have no prime fixed points.
 * @author Gregory Morse
 */
public class A247978 extends LambdaSequence {

  /** Construct the sequence. */
  public A247978() {
    super(0, n -> {
      final long pi = Functions.PRIME_PI.l(n);
      Z sum = Z.ZERO;
      for (long j = 0; j <= pi; ++j) {
        sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(pi, j).multiply(Functions.FACTORIAL.z(n - j)));
      }
      return sum;
    });
  }
}
