package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379542 Second term of the n-th differences of the prime numbers.
 * @author Gregory Morse
 */
public class A379542 extends LambdaSequence {

  /** Construct the sequence. */
  public A379542() {
    super(0, n -> {
      Z result = Z.ZERO;
      final long limit = (long) n;
      for (long k = 0L; k <= limit; ++k) {
        result = result.add(Z.ONE.negate().pow((long) n - k).multiply(Binomial.binomial((long) n, k)).multiply(Functions.PRIME.z(k + 2L)));
      }
      return result;
    });
  }
}
