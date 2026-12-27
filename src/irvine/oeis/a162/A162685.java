package irvine.oeis.a162;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A162685 Positive integers that are not prime powers and are not divisible by any consecutive primes.
 * @author Gregory Morse
 */
public class A162685 extends FilterNumberSequence {

  protected A162685(final boolean squareFree) {
    super(1, 1, 1, n -> {
      final Z[] primes = Jaguar.factor(n).toZArray();
      long remaining = n;
      for (int k = 0; k < primes.length; ++k) {
        if (k > 0 && Functions.NEXT_PRIME.z(primes[k - 1]).equals(primes[k])) {
          return false;
        }
        remaining /= primes[k].longValueExact();
      }
      return squareFree ? remaining == 1 : primes.length > 1;
    });
  }

  /** Construct the sequence. */
  public A162685() {
    this(false);
  }
}
