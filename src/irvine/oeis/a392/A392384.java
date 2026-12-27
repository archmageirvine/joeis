package irvine.oeis.a392;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A392384 Numbers k such that sigma(k) = psi(k) + tau(k) + omega(k)^6.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A392384 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private void append(final TreeSet<Z> values, final Z k, final long target, final int count, final long least) {
    // Each additional prime factor r contributes r+1 to sigma-psi.
    if (count == 1) {
      final long r = target - 1;
      if (r >= least && mPrime.isPrime(r) && k.mod(r) != 0) {
        values.add(k.multiply(r));
      }
    } else {
      for (final Z d : Jaguar.factor(target).divisorsSorted()) {
        final long r = d.longValue() - 1;
        if (r + 1 > target / (r + 1)) {
          break;
        }
        if (r >= least && mPrime.isPrime(r) && k.mod(r) != 0) {
          append(values, k.multiply(r), target / (r + 1), count - 1, r + 1);
        }
      }
    }
  }

  private void primePower(final TreeSet<Z> values, final int exponent, final long target, final int count) {
    // sigma(p^e)-psi(p^e) = 1+p+...+p^(e-2).
    for (long p = 2; ; p = mPrime.nextPrime(p)) {
      long factor = 1;
      for (int j = 2; j < exponent; ++j) {
        factor = factor * p + 1;
      }
      if (factor > target / (count == 1 ? 3 : count == 2 ? 12 : 72)) {
        return;
      }
      if (target % factor == 0) {
        append(values, Z.valueOf(p).pow(exponent), target / factor, count, 2);
      }
    }
  }

  private void squares(final TreeSet<Z> values, final long target, final int count) {
    // sigma(p^2*q^2)-psi(p^2*q^2) = p^2+p+q^2+q+1.
    for (final Z d : Jaguar.factor(target).divisorsSorted()) {
      final long factor = d.longValue();
      for (long p = 2; 2 * p * p < factor; p = mPrime.nextPrime(p)) {
        final long rem = factor - 1 - p * (p + 1);
        final long q = (long) Math.sqrt(rem);
        if (q > p && q * (q + 1) == rem && mPrime.isPrime(q)) {
          append(values, Z.valueOf(p * q).square(), target / factor, count, 2);
        }
      }
    }
  }

  /**
   * Construct the sequence.
   * @param power exponent of the prime factor count
   * @param big count prime factors with multiplicity
   */
  protected A392384(final int power, final boolean big) {
    super(1, FINITE, new Z[0]);
    // Alekseyev's exponent-pattern bounds for A392384-5, A393481, A393635,
    // A394658 and A394738 leave p^e (3 <= e <= 9) or p^2*q^2, together
    // with one or more distinct single primes and at most four distinct primes in total.
    final TreeSet<Z> values = new TreeSet<>();
    for (int count = 1; count <= 3; ++count) {
      for (int e = 3; e <= 9; ++e) {
        final long tau = (e + 1L) << count;
        primePower(values, e, Z.valueOf((big ? e : 1) + count).pow(power).longValueExact() + tau, count);
      }
      if (count < 3) {
        squares(values, Z.valueOf((big ? 4 : 2) + count).pow(power).longValueExact() + (9L << count), count);
      }
    }
    values.forEach(this::add);
  }

  /** Construct the sequence. */
  public A392384() {
    this(6, false);
  }
}
