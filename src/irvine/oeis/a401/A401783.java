package irvine.oeis.a401;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A401783 Numbers k such that psi(k) = phi(k) + Omega(k)^6.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A401783 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private void search(final TreeSet<Z> values, final Z k, final long psi, final long phi, final int left, final long previous, final long target) {
    final long diff = psi - phi;
    if (left == 0) {
      if (diff == target) {
        values.add(k);
      }
    } else if (left == 1) {
      // The final prime enters linearly. A lone prime has difference 2, not a solution.
      final long rem = target - psi - phi;
      if (diff > 0 && rem % diff == 0) {
        final long p = rem / diff;
        if (p > previous && k.mod(p) != 0 && mPrime.isPrime(p)) {
          values.add(k.multiply(p));
        }
      }
    } else {
      for (long p = mPrime.nextPrime(previous); ; p = mPrime.nextPrime(p)) {
        // Each subsequent prime multiplies the difference by at least p.
        long bound = target;
        for (int j = 1; j < left; ++j) {
          bound /= p;
        }
        if (diff * p + psi + phi > bound) {
          break;
        }
        if (k.mod(p) != 0) {
          search(values, k.multiply(p), psi * (p + 1), phi * (p - 1), left - 1, p, target);
        }
      }
    }
  }

  /**
   * Construct the sequence.
   * @param power exponent of Omega
   */
  protected A401783(final int power) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> values = new TreeSet<>();
    values.add(Z.ONE);
    // For k > 1, psi(k)-phi(k) is even and at least 2^s, s = Omega(k).
    // For powers 6 and 7 this gives even s <= 36. If k = c * rad(k),
    // then c divides s^power / 2, and all primes of c must divide rad(k).
    for (int s = 2; s <= 36; s += 2) {
      final long target = Z.valueOf(s).pow(power).longValueExact();
      for (final Z c : Jaguar.factor(target / 2).divisorsSorted()) {
        final Z rad = Functions.RAD.z(c);
        final int left = s - Functions.BIG_OMEGA.i(c) - Functions.OMEGA.i(rad);
        if (left >= 0) {
          search(values, c.multiply(rad), Functions.DEDEKIND_PSI.l(rad), Functions.PHI.l(rad), left, 1, target / c.longValue());
        }
      }
    }
    values.forEach(this::add);
  }

  /** Construct the sequence. */
  public A401783() {
    this(6);
  }
}
