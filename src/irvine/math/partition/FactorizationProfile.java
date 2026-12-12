package irvine.math.partition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Counts multiplicative partitions with specified statistics of the complete factor multiset.
 * @author Gregory Morse
 */
public final class FactorizationProfile {

  /** Statistic of the complete factorization. */
  public enum Kind {
    /** Distinct factors not dividing one another. */
    INDIVISIBLE,
    /** All multiplicities equal. */
    UNIFORM,
    /** The sums of prime indices are distinct. */
    DISTINCT_WEIGHT,
    /** The numbers of prime factors are equal. */
    SAME_OMEGA,
    /** The numbers of prime factors are distinct. */
    DISTINCT_OMEGA,
    /** No unequal pair of factors is related by a power. */
    NONPOWER,
    /** Distinct factors, not powers of one another. */
    STRICT_NONPOWER,
    /** The geometric mean is an integer. */
    INTEGRAL_GEOMETRIC_MEAN,
    /** The averages of prime indices are equal. */
    SAME_INDEX_MEAN,
    /** The averages of prime indices are distinct. */
    DISTINCT_INDEX_MEAN,
    /** The arithmetic mean is an integer. */
    INTEGRAL_MEAN,
    /** The arithmetic and geometric means are integers. */
    TWO_INTEGRAL_MEANS,
    /** The largest factor equals the number of factors. */
    BALANCED_MAXIMUM,
    /** The largest factor is odd. */
    ODD_MAXIMUM,
    /** The largest factor and the number of factors are odd. */
    ODD_MAXIMUM_ODD_LENGTH,
    /** The smallest factor is odd. */
    ODD_MINIMUM,
    /** The mean equals the median. */
    MEAN_EQUALS_MEDIAN,
    /** The mean equals the median and the number of factors is odd. */
    ODD_MEAN_EQUALS_MEDIAN,
    /** The mean differs from the median. */
    MEAN_DIFFERS_FROM_MEDIAN
  }

  private FactorizationProfile() {
  }

  private static Z count(final Z n, final Z[] divisors, final int first, final List<Z> parts, final Predicate<List<Z>> keep) {
    parts.add(n);
    Z total = keep.test(parts) ? Z.ONE : Z.ZERO;
    parts.remove(parts.size() - 1);
    for (int k = first; k < divisors.length; ++k) {
      final Z d = divisors[k];
      final Z[] qr = n.divideAndRemainder(d);
      if (qr[0].compareTo(d) < 0) {
        break;
      }
      if (qr[1].isZero()) {
        parts.add(d);
        total = total.add(count(qr[0], divisors, k, parts, keep));
        parts.remove(parts.size() - 1);
      }
    }
    return total;
  }

  private static boolean isPowerOf(Z n, final Z base) {
    while (true) {
      final Z[] qr = n.divideAndRemainder(base);
      if (!qr[1].isZero()) {
        return false;
      }
      if (qr[0].isOne()) {
        return true;
      }
      n = qr[0];
    }
  }

  private static boolean incomparable(final List<Z> factors, final Kind kind) {
    for (int j = 1; j < factors.size(); ++j) {
      final Z larger = factors.get(j);
      for (int k = 0; k < j; ++k) {
        final Z smaller = factors.get(k);
        if (larger.equals(smaller)) {
          if (kind != Kind.NONPOWER) {
            return false;
          }
        } else if (kind == Kind.INDIVISIBLE ? larger.mod(smaller).isZero() : isPowerOf(larger, smaller)) {
          return false;
        }
      }
    }
    return true;
  }

  private static Z sum(final List<Z> parts) {
    return parts.stream().reduce(Z.ZERO, Z::add);
  }

  private static boolean meanMedian(final List<Z> parts) {
    final int k = parts.size();
    return sum(parts).multiply2().equals(parts.get(k / 2).add(parts.get((k - 1) / 2)).multiply(k));
  }

  private static int exponentGcd(final FactorSequence factors) {
    int g = 0;
    for (final Z p : factors.toZArray()) {
      g = Functions.GCD.i(g, factors.getExponent(p));
    }
    return g;
  }

  private static Predicate<List<Z>> predicate(final Kind kind, final FactorSequence factors) {
    switch (kind) {
      case INDIVISIBLE:
      case NONPOWER:
      case STRICT_NONPOWER:
        return p -> incomparable(p, kind);
      case UNIFORM:
        return p -> p.stream().map(f -> Collections.frequency(p, f)).distinct().limit(2).count() <= 1;
      case SAME_OMEGA:
      case DISTINCT_OMEGA:
        final Map<Z, Integer> omega = new HashMap<>();
        return p -> {
          final long different = p.stream().map(f -> omega.computeIfAbsent(f, Functions.BIG_OMEGA::i)).distinct().count();
          return kind == Kind.SAME_OMEGA ? different <= 1 : different == p.size();
        };
      case DISTINCT_WEIGHT:
      case SAME_INDEX_MEAN:
      case DISTINCT_INDEX_MEAN:
        final Map<Z, Q> scores = new HashMap<>();
        return p -> {
          final long different = p.stream().map(f -> scores.computeIfAbsent(f, d -> {
            final PrimeIndexPartition indices = new PrimeIndexPartition(d);
            return kind == Kind.DISTINCT_WEIGHT ? new Q(indices.weight()) : new Q(indices.weight(), Z.valueOf(indices.length()));
          })).distinct().count();
          return kind == Kind.SAME_INDEX_MEAN ? different <= 1 : different == p.size();
        };
      case INTEGRAL_GEOMETRIC_MEAN:
      case TWO_INTEGRAL_MEANS:
        final int g = exponentGcd(factors);
        return p -> !p.isEmpty() && g % p.size() == 0
          && (kind != Kind.TWO_INTEGRAL_MEANS || sum(p).mod(p.size()) == 0);
      case INTEGRAL_MEAN:
        return p -> !p.isEmpty() && sum(p).mod(p.size()) == 0;
      case BALANCED_MAXIMUM:
        return p -> !p.isEmpty() && p.get(p.size() - 1).equals(Z.valueOf(p.size()));
      case ODD_MAXIMUM:
      case ODD_MAXIMUM_ODD_LENGTH:
        return p -> !p.isEmpty() && p.get(p.size() - 1).isOdd()
          && (kind != Kind.ODD_MAXIMUM_ODD_LENGTH || (p.size() & 1) != 0);
      case ODD_MINIMUM:
        return p -> !p.isEmpty() && p.get(0).isOdd();
      case MEAN_EQUALS_MEDIAN:
      case ODD_MEAN_EQUALS_MEDIAN:
      case MEAN_DIFFERS_FROM_MEDIAN:
        return p -> !p.isEmpty() && (kind != Kind.ODD_MEAN_EQUALS_MEDIAN || (p.size() & 1) != 0)
          && (meanMedian(p) == (kind != Kind.MEAN_DIFFERS_FROM_MEDIAN));
      default:
        throw new UnsupportedOperationException();
    }
  }

  /**
   * Count unordered factorizations using factors greater than one.
   * @param n positive number to factor
   * @param kind requested statistic
   * @return count including the empty factorization if it satisfies the statistic
   */
  public static Z count(final Z n, final Kind kind) {
    final FactorSequence fs = Jaguar.factor(n);
    final Predicate<List<Z>> keep = predicate(kind, fs);
    return n.isOne() ? (keep.test(Collections.emptyList()) ? Z.ONE : Z.ZERO)
      : count(n, fs.divisorsSorted(), 1, new ArrayList<>(), keep);
  }

  /**
   * Test whether a nonempty factorization with odd least factor exists.
   * @param n positive number to factor
   * @return whether the smallest factor can be odd
   */
  public static boolean hasOddLeastFactor(final Z n) {
    final Z odd = n.makeOdd();
    if (odd.isOne()) {
      return false;
    }
    if (n.isOdd()) {
      return true;
    }
    // The least odd prime divisor is the cheapest possible odd first factor.
    final Z p = Functions.LPF.z(odd);
    return p.square().compareTo(n) <= 0;
  }
}
