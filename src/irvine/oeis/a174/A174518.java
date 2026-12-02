package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A174518 Sums of two consecutive primes and composite numbers in-between.
 * @author Gregory Morse
 */
public class A174518 extends LambdaSequence {

  /** Construct the sequence. */
  public A174518() {
    super(1, n -> {
      Z result = Z.ZERO;
      final long limit = Functions.PRIME.z((long) n + 1L).longValueExact();
      for (long k = Functions.PRIME.z((long) n).longValueExact(); k <= limit; ++k) {
        result = result.add(Z.valueOf(k));
      }
      return result;
    });
  }
}
