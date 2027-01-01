package irvine.oeis.a357;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A357167 Numbers k such that k and k+2 are both odd numbers whose prime factors are all prime-indexed primes.
 * @author Gregory Morse
 */
public class A357167 extends FilterNumberSequence {

  private static boolean is(final long n) {
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (!Predicates.PRIME.is(Functions.PRIME_PI.z(p))) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A357167() {
    super(1, 1, 2, n -> is(n) && is(n + 2));
  }
}
