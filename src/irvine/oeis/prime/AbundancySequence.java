package irvine.oeis.prime;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Numbers with prescribed ratios of a multiplicative divisor sum to the number.
 * @author Gregory Morse
 */
public abstract class AbundancySequence extends Sequence1 {

  private final TreeSet<Z> mTerms = new TreeSet<>();
  private final Fast mPrime = new Fast();
  private Z mLimit = Z.ZERO;

  /**
   * Adjust the divisor sum of a prime power if necessary.
   * @param exponent exponent
   * @param sigma ordinary sum of divisors
   * @return adjusted divisor sum
   */
  protected Z adjust(final int exponent, final Z sigma) {
    return sigma;
  }

  private void extend(final Z n, final Q target, final Z limit, final Z p) {
    Z sigma = Z.ONE;
    int e = 0;
    for (Z q = p; n.multiply(q).compareTo(limit) <= 0; q = q.multiply(p)) {
      sigma = sigma.add(q);
      final Q next = target.multiply(q).divide(adjust(++e, sigma));
      if (next.compareTo(Q.ONE) >= 0) {
        search(n.multiply(q), next, limit);
      }
    }
  }

  /**
   * Record a solution in the current interval.
   * @param n solution
   */
  protected void add(final Z n) {
    if (n.compareTo(mLimit) > 0) {
      mTerms.add(n);
    }
  }

  // The unchosen part r is coprime to n, and its ratio must equal target.
  private void search(final Z n, final Q target, final Z limit) {
    if (target.equals(Q.ONE)) {
      add(n);
    } else if (target.den().isOne()) {
      // r has at most d distinct prime factors. If all exceed 2d then
      // sigma(r)/r <= (1 + 1/(2d))^d < 2, too small for an integer target.
      final int d = limit.divide(n).bitLength();
      for (long p = 2; p <= 2L * d; p = mPrime.nextPrime(p)) {
        if (n.mod(p) != 0) {
          extend(n, target, limit, Z.valueOf(p));
        }
      }
    } else if (n.multiply(target.den()).compareTo(limit) <= 0 && n.gcd(target.den()).isOne()) {
      // The reduced denominator divides r. Choose the entire power of a forced prime.
      extend(n, target, limit, Functions.LPF.z(target.den()));
    }
  }

  /**
   * Include solutions for this target in the current interval.
   * @param target desired ratio
   * @param limit upper bound
   */
  protected void include(final Q target, final Z limit) {
    search(Z.ONE, target, limit);
  }

  /**
   * Enumerate ratios to search.
   * @param limit upper bound
   */
  protected abstract void generate(Z limit);

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      final Z limit = mLimit.isZero() ? Z.ONE : mLimit.shiftLeft(4);
      generate(limit);
      mLimit = limit;
    }
    return mTerms.pollFirst();
  }
}
