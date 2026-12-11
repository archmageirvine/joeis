package irvine.math.partition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.math.z.Z;

/**
 * Divisor and factorization statistics for restrictions on prime indices.
 * @author Gregory Morse
 */
public final class PrimeIndexDivisors {

  /** Rules on positive divisors other than one. */
  public enum Rule {
    /** The prime indices are pairwise coprime. */
    PAIRWISE,
    /** Two or a composite with pairwise coprime prime indices. */
    PAIRWISE_OR_TWO,
    /** The prime indices have gcd one. */
    RELATIVELY_PRIME,
    /** Prime or with relatively prime prime indices. */
    PRIME_OR_RELATIVELY_PRIME,
    /** The prime indices have gcd greater than one. */
    COMMON_DIVISOR,
    /** Two or with a common divisor of the prime indices. */
    COMMON_DIVISOR_OR_TWO;

    /**
     * Test the rule on a nonempty partition.
     * @param p partition of the prime indices
     * @return true if the rule holds
     */
    public boolean accepts(final PrimeIndexPartition p) {
      switch (this) {
        case PAIRWISE:
          return p.pairs(Relation.COPRIME, false, false);
        case PAIRWISE_OR_TWO:
          return p.value().equals(Z.TWO) || p.length() > 1 && p.pairs(Relation.COPRIME, false, false);
        case RELATIVELY_PRIME:
          return p.gcd(0).isOne();
        case PRIME_OR_RELATIVELY_PRIME:
          return p.length() == 1 || p.gcd(0).isOne();
        case COMMON_DIVISOR:
          return p.gcd(0).compareTo(Z.ONE) > 0;
        default:
          return p.value().equals(Z.TWO) || p.gcd(0).compareTo(Z.ONE) > 0;
      }
    }
  }

  private PrimeIndexDivisors() {
  }

  /**
   * Count qualifying divisors.
   * @param n number to factor
   * @param rule the rule on indices
   * @param includeOne count the divisor one
   * @return divisor count
   */
  public static Z count(final Z n, final Rule rule, final boolean includeOne) {
    long count = includeOne ? 1 : 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne() && rule.accepts(new PrimeIndexPartition(d))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  /**
   * Find the greatest qualifying divisor, taking one as a fallback.
   * @param n number to factor
   * @param rule the rule on indices
   * @return divisor
   */
  public static Z maximum(final Z n, final Rule rule) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    for (int j = d.length - 1; j > 0; --j) {
      if (rule.accepts(new PrimeIndexPartition(d[j]))) {
        return d[j];
      }
    }
    return Z.ONE;
  }

  /**
   * Count divisions by the greatest qualifying divisor before reaching a fixed point.
   * @param n starting number
   * @param rule the rule on indices
   * @return number of proper divisions
   */
  public static Z steps(final Z n, final Rule rule) {
    Z current = n;
    long steps = 0;
    while (true) {
      final Z d = maximum(current, rule);
      if (d.isOne()) {
        return Z.valueOf(steps);
      }
      current = current.divide(d);
      ++steps;
    }
  }

  private static Z factorizations(final Z n, final List<Z> allowed, final int first) {
    Z sum = Collections.binarySearch(allowed, n) >= first ? Z.ONE : Z.ZERO;
    for (int j = first; j < allowed.size(); ++j) {
      final Z d = allowed.get(j);
      if (d.square().compareTo(n) > 0) {
        break;
      }
      final Z[] qr = n.divideAndRemainder(d);
      if (qr[1].isZero()) {
        sum = sum.add(factorizations(qr[0], allowed, j));
      }
    }
    return sum;
  }

  /**
   * Count unordered factorizations into qualifying factors greater than one.
   * @param n number to factor
   * @param rule the rule on indices
   * @return factorization count, including the empty factorization of one
   */
  public static Z factorizations(final Z n, final Rule rule) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final List<Z> allowed = new ArrayList<>();
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (!d.isOne() && rule.accepts(new PrimeIndexPartition(d))) {
        allowed.add(d);
      }
    }
    // At each step select the least remaining factor, allowing repetitions.
    return factorizations(n, allowed, 0);
  }
}
