package irvine.oeis.a368;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A368108 a(1,2,3) = 1,2,3. For n &gt; 3, a(n) is the smallest of the least novel multiples of all primes which divide an earlier term but do not divide a(n-1). If the prime divisors of all prior terms also divide a(n-1), a(n) is the least novel multiple of the smallest prime which does not divide a(n-1).
 * @author Gregory Morse
 */
public class A368108 extends LeastUnusedMultipleSequence {

  private final Set<Z> mPrimes = new HashSet<>(Set.of(Z.TWO));

  /** Construct the sequence. */
  public A368108() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    Z best = null;
    for (final Z p : Jaguar.factor(j).toZArray()) {
      mPrimes.add(p);
    }
    for (final Z p : mPrimes) {
      if (!j.mod(p).isZero()) {
        final Z t = multiple(p);
        best = best == null ? t : t.min(best);
      }
    }
    return best == null ? multiple(firstMissingPrime(j)) : best;
  }
}
