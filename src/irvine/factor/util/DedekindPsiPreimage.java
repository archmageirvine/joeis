package irvine.factor.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Invert the Dedekind psi function using its prime-power factors.
 * @author Gregory Morse
 */
public final class DedekindPsiPreimage {

  private DedekindPsiPreimage() { }

  // psi(p^e) = p^(e-1)*(p+1). Every prime used is one less than a
  // divisor of the original target. Choose these primes in increasing
  // order, so every factorization is visited at most once.
  private static boolean search(final List<Z> primes, final int first, final Z target, final Z n,
                                final Predicate<Z> visitor) {
    if (target.isOne()) {
      return visitor.test(n);
    }
    for (int k = first; k < primes.size(); ++k) {
      final Z p = primes.get(k);
      final Z[] qr = target.divideAndRemainder(p.add(1));
      if (qr[1].isZero()) {
        Z q = qr[0];
        Z next = n.multiply(p);
        while (true) {
          if (search(primes, k + 1, q, next, visitor)) {
            return true;
          }
          if (!q.mod(p).isZero()) {
            break;
          }
          q = q.divide(p);
          next = next.multiply(p);
        }
      }
    }
    return false;
  }

  private static boolean visit(final Z target, final Predicate<Z> visitor) {
    if (target.signum() <= 0) {
      return false;
    }
    final Fast prime = new Fast();
    final List<Z> primes = new ArrayList<>();
    for (final Z d : Jaguar.factor(target).divisors()) {
      final Z p = d.subtract(1);
      if (prime.isPrime(p)) {
        primes.add(p);
      }
    }
    return search(primes, 0, target, Z.ONE, visitor);
  }

  /**
   * Test whether the target occurs in the range of psi.
   * @param target desired value
   * @return true if it has a preimage
   */
  public static boolean exists(final Z target) {
    return visit(target, n -> true);
  }

  /**
   * Count preimages of the target.
   * @param target desired value
   * @return number of preimages
   */
  public static Z count(final Z target) {
    final Z[] count = {Z.ZERO};
    visit(target, n -> {
      count[0] = count[0].add(1);
      return false;
    });
    return count[0];
  }

  /**
   * Find the least preimage of the target.
   * @param target desired value
   * @return the least preimage, or -1 if there is none
   */
  public static Z least(final Z target) {
    final Z[] least = {Z.NEG_ONE};
    visit(target, n -> {
      if (least[0].signum() < 0 || n.compareTo(least[0]) < 0) {
        least[0] = n;
      }
      return false;
    });
    return least[0];
  }
}
