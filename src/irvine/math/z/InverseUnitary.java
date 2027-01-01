package irvine.math.z;

import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;

/**
 * Inverse images of the unitary totient and unitary divisor sum.
 * @author Gregory Morse
 */
public final class InverseUnitary {

  private InverseUnitary() {
  }

  private static void search(final NavigableSet<Z> res, final Z[] divisors, final int start, final Z n, final Z m, final int delta, final boolean multiples) {
    if (multiples || n.equals(Z.ONE)) {
      res.add(m);
    }
    // A prime power q contributes q - delta. Take the factors in increasing
    // order, including 1 for q = 2 in the totient case.
    for (int k = start; k < divisors.length && divisors[k].compareTo(n) <= 0; ++k) {
      final Z d = divisors[k];
      if (n.mod(d).isZero()) {
        final Z q = d.add(delta);
        if (q.compareTo(Z.ONE) > 0 && q.gcd(m).equals(Z.ONE) && Predicates.PRIME_POWER.is(q)) {
          search(res, divisors, k + 1, n.divide(d), m.multiply(q), delta, multiples);
        }
      }
    }
  }

  /**
   * Return the positive integers with unitary totient n.
   * @param n target
   * @return solutions in increasing order
   */
  public static NavigableSet<Z> phi(final Z n) {
    final NavigableSet<Z> res = new TreeSet<>();
    search(res, Jaguar.factor(n).divisorsSorted(), 0, n, Z.ONE, 1, false);
    return res;
  }

  /**
   * Return positive integers with unitary divisor sum equal to or dividing n.
   * @param n target
   * @param divides also include proper divisors of the target
   * @return solutions in increasing order
   */
  public static NavigableSet<Z> sigma(final Z n, final boolean divides) {
    final NavigableSet<Z> res = new TreeSet<>();
    search(res, Jaguar.factor(n).divisorsSorted(), 0, n, Z.ONE, -1, divides);
    return res;
  }
}
