package irvine.oeis.a353;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A353695 Indices of records in A353693.
 * @author Gregory Morse
 */
public class A353695 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mRecord = Z.ZERO;

  private Z least(final Z prefix, final Z score, final Z first, final Z bound) {
    final Z nextScore = score.multiply(prefix);
    if (nextScore.compareTo(mRecord) > 0) {
      // The score does not depend on the last prime. Use the smallest one.
      return bound.min(prefix.multiply(first));
    }
    Z best = bound;
    Z p = first;
    Z q = mPrime.nextPrime(p);
    while (prefix.multiply(p).multiply(q).compareTo(best) < 0) {
      best = least(prefix.multiply(p), nextScore, q, best);
      p = q;
      q = mPrime.nextPrime(p);
    }
    return best;
  }

  @Override
  public Z next() {
    if (mRecord.isZero()) {
      mRecord = Z.ONE;
      return Z.ONE;
    }
    // Process the primes of n in decreasing order, giving each the first
    // unused exponent at or above its current exponent. Prime i (0-based)
    // increases by at most i. The squarefree kernel attains this bound for
    // each prime, so only squarefree n can set strict records.
    Z bound = Z.ONE;
    Z score = Z.ONE;
    for (Z p = Z.TWO; score.compareTo(mRecord) <= 0; p = mPrime.nextPrime(p)) {
      score = score.multiply(bound);
      bound = bound.multiply(p);
    }
    final Z n = least(Z.ONE, Z.ONE, Z.TWO, bound);
    mRecord = A353693.multiplier(n);
    return n;
  }
}
