package irvine.math.partition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BinaryOperator;
import java.util.function.Function;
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
    MEAN_DIFFERS_FROM_MEDIAN,
    /** Coprime factors with relatively prime multiplicities. */
    COPRIME_APERIODIC,
    /** All factors equal or relatively prime. */
    CONSTANT_OR_COPRIME,
    /** Empty or having a common divisor greater than one. */
    COMMON_DIVISOR,
    /** Distinct factors with integral mean. */
    DISTINCT_INTEGRAL_MEAN,
    /** Can avoid equal neighbors. */
    SEPARABLE,
    /** Each factor divides the number of factors. */
    DIVIDE_LENGTH,
    /** Each factor is a multiple of the positive length. */
    MULTIPLES_OF_LENGTH,
    /** Twin or admitting a strictly alternating permutation. */
    TWIN_OR_ALTERNATING,
    /** Neither a twin nor admitting an alternating permutation. */
    NEITHER_TWIN_NOR_ALTERNATING,
    /** Admits a strictly alternating permutation. */
    ALTERNATING,
    /** No strictly alternating permutation. */
    NOT_ALTERNATING,
    /** Not a twin and cannot avoid equal neighbors. */
    INSEPARABLE_NONTWIN,
    /** Twin or admitting a permutation with no equal neighbors. */
    TWIN_OR_SEPARABLE,
    /** Can avoid equal neighbors but cannot alternate. */
    SEPARABLE_NOT_ALTERNATING,
    /** Unique most frequent factor. */
    UNIQUE_MODE,
    /** Mean and median equal the unique mode. */
    EQUAL_MEAN_MEDIAN_MODE,
    /** Relatively prime multiplicities. */
    APERIODIC,
    /** Multiplicities with a common divisor, or the empty partition. */
    PERIODIC,
    /** Unequal factors do not divide one another. */
    INCOMPARABLE,
    /** The largest factor is repeated, or there are no factors. */
    REPEATED_MAXIMUM,
    /** The length is the number of distinct prime divisors. */
    CO_BALANCED,
    /** The length equals the largest big omega of a factor. */
    BALANCED,
    /** The number of distinct prime divisors equals the largest big omega. */
    CROSS_BALANCED,
    /** Both balanced and co-balanced. */
    TWICE_BALANCED,
    /** The largest factor equals two raised to the length. */
    EXPONENTIAL_MAXIMUM,
    /** Unequal factors have disjoint prime signatures. */
    DISJOINT_SIGNATURES,
    /** Prime signatures intersect pairwise. */
    INTERSECTING_SIGNATURES,
    /** The graph joining noncoprime factors is connected. */
    CONNECTED,
    /** Factors can be ordered with nondecreasing prime factors. */
    SORTABLE,
    /** Factors cannot be ordered with nondecreasing prime factors. */
    UNSORTABLE,
    /** Every prime divisor occurs as a subset gcd. */
    PRIME_GCD_COVER,
    /** Mean, median and mode are all different, counting tied modes as different. */
    DIFFERENT_MEAN_MEDIAN_MODE,
    /** The geometric mean is integral but the arithmetic mean is not. */
    ONLY_GEOMETRIC_MEAN
  }

  private FactorizationProfile() {
  }

  private static Z reduce(final Z n, final Z[] divisors, final int first, final List<Z> parts,
                          final Function<List<Z>, Z> weight, final BinaryOperator<Z> op) {
    parts.add(n);
    Z total = weight.apply(parts);
    parts.remove(parts.size() - 1);
    for (int k = first; k < divisors.length; ++k) {
      final Z d = divisors[k];
      final Z[] qr = n.divideAndRemainder(d);
      if (qr[0].compareTo(d) < 0) {
        break;
      }
      if (qr[1].isZero()) {
        parts.add(d);
        total = op.apply(total, reduce(qr[0], divisors, k, parts, weight, op));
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

  private static boolean coprime(final List<Z> parts) {
    return parts.stream().reduce(Z.ZERO, Z::gcd).isOne();
  }

  private static boolean twin(final List<Z> parts) {
    return parts.size() == 2 && parts.get(0).equals(parts.get(1));
  }

  private static boolean separable(final List<Z> parts) {
    return parts.stream().allMatch(f -> Collections.frequency(parts, f) <= (parts.size() + 1) / 2);
  }

  private static boolean alternating(final List<Z> parts) {
    // Interleave the sorted halves. A strict majority must fill the odd
    // positions, so its value must be either the minimum or the maximum.
    final int k = parts.size();
    if (k == 0) {
      return true;
    }
    final Z mid = parts.get(k / 2);
    final int m = Collections.frequency(parts, mid);
    return m <= k / 2 || (2 * m == k + 1 && (mid.equals(parts.get(0)) || mid.equals(parts.get(k - 1))));
  }

  private static Z mode(final List<Z> parts) {
    Z mode = Z.ZERO;
    int max = 0;
    for (int i = 0; i < parts.size();) {
      final Z f = parts.get(i);
      final int count = Collections.frequency(parts, f);
      if (count >= max) {
        mode = count == max ? Z.ZERO : f;
        max = count;
      }
      i += count;
    }
    return mode;
  }

  private static boolean connected(final List<Z> parts) {
    if (parts.isEmpty()) {
      return false;
    }
    final List<Z> remaining = new ArrayList<>(parts);
    Z product = remaining.remove(0);
    for (int k = 0; k < remaining.size();) {
      if (product.gcd(remaining.get(k)).isOne()) {
        ++k;
      } else {
        product = product.multiply(remaining.remove(k));
        k = 0;
      }
    }
    return remaining.isEmpty();
  }

  private static boolean sortable(final List<Z> parts) {
    // The prime intervals must be orderable end to end; touching endpoints are allowed.
    for (int i = 0; i < parts.size(); ++i) {
      final Z a = parts.get(i);
      for (int j = 0; j < i; ++j) {
        final Z b = parts.get(j);
        if (Functions.GPF.z(a).compareTo(Functions.LPF.z(b)) > 0 && Functions.GPF.z(b).compareTo(Functions.LPF.z(a)) > 0) {
          return false;
        }
      }
    }
    return true;
  }

  private static boolean aperiodic(final List<Z> p) {
    return p.stream().mapToInt(f -> Collections.frequency(p, f)).reduce(0, (a, b) -> Functions.GCD.i(a, b)) == 1;
  }

  private static Set<Integer> signature(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Set<Integer> res = new TreeSet<>();
    for (final Z q : fs.toZArray()) {
      res.add(fs.getExponent(q));
    }
    return res;
  }

  private static Predicate<List<Z>> predicate(final Kind kind, final FactorSequence factors) {
    switch (kind) {
      case INDIVISIBLE:
      case NONPOWER:
      case STRICT_NONPOWER:
        return p -> incomparable(p, kind);
      case CONNECTED:
        return FactorizationProfile::connected;
      case SORTABLE:
      case UNSORTABLE:
        return p -> sortable(p) == (kind == Kind.SORTABLE);
      case PRIME_GCD_COVER:
        final Z[] primes = factors.toZArray();
        return p -> {
          for (final Z q : primes) {
            // If a subset has gcd q, so do all the factors divisible by q together.
            if (!p.stream().filter(d -> d.mod(q).isZero()).reduce(Z.ZERO, Z::gcd).equals(q)) {
              return false;
            }
          }
          return true;
        };
      case APERIODIC:
        return FactorizationProfile::aperiodic;
      case PERIODIC:
        return p -> !aperiodic(p);
      case INCOMPARABLE:
        return p -> incomparable(new ArrayList<>(new LinkedHashSet<>(p)), Kind.INDIVISIBLE);
      case REPEATED_MAXIMUM:
        return p -> p.isEmpty() || (p.size() > 1 && p.get(p.size() - 1).equals(p.get(p.size() - 2)));
      case CO_BALANCED:
        return p -> p.size() == factors.omega();
      case BALANCED:
      case CROSS_BALANCED:
      case TWICE_BALANCED:
        final Map<Z, Integer> weights = new HashMap<>();
        return p -> {
          final int max = p.stream().mapToInt(d -> weights.computeIfAbsent(d, Functions.BIG_OMEGA::i)).max().orElse(0);
          return (kind == Kind.CROSS_BALANCED || p.size() == max) && (kind == Kind.BALANCED || factors.omega() == max);
        };
      case EXPONENTIAL_MAXIMUM:
        return p -> !p.isEmpty() && p.get(p.size() - 1).equals(Z.ONE.shiftLeft(p.size()));
      case DISJOINT_SIGNATURES:
      case INTERSECTING_SIGNATURES:
        final Map<Z, Set<Integer>> signatures = new HashMap<>();
        return p -> {
          for (final Z a : p) {
            for (final Z b : p) {
              if (a.compareTo(b) < 0 && Collections.disjoint(signatures.computeIfAbsent(a, FactorizationProfile::signature),
                signatures.computeIfAbsent(b, FactorizationProfile::signature)) != (kind == Kind.DISJOINT_SIGNATURES)) {
                return false;
              }
            }
          }
          return true;
        };
      case COPRIME_APERIODIC:
        return p -> coprime(p) && aperiodic(p);
      case CONSTANT_OR_COPRIME:
        return p -> p.isEmpty() || p.get(0).equals(p.get(p.size() - 1)) || coprime(p);
      case COMMON_DIVISOR:
        return p -> !coprime(p);
      case DISTINCT_INTEGRAL_MEAN:
        return p -> !p.isEmpty() && p.stream().distinct().count() == p.size() && sum(p).mod(p.size()) == 0;
      case SEPARABLE:
        return p -> separable(p);
      case DIVIDE_LENGTH:
        return p -> p.stream().allMatch(f -> Z.valueOf(p.size()).mod(f).isZero());
      case MULTIPLES_OF_LENGTH:
        return p -> !p.isEmpty() && p.stream().allMatch(f -> f.mod(p.size()) == 0);
      case TWIN_OR_ALTERNATING:
        return p -> twin(p) || alternating(p);
      case NEITHER_TWIN_NOR_ALTERNATING:
        return p -> !twin(p) && !alternating(p);
      case ALTERNATING:
        return p -> alternating(p);
      case NOT_ALTERNATING:
        return p -> !alternating(p);
      case INSEPARABLE_NONTWIN:
        return p -> !twin(p) && !separable(p);
      case TWIN_OR_SEPARABLE:
        return p -> twin(p) || separable(p);
      case SEPARABLE_NOT_ALTERNATING:
        return p -> separable(p) && !alternating(p);
      case UNIQUE_MODE:
        return p -> !mode(p).isZero();
      case EQUAL_MEAN_MEDIAN_MODE:
        return p -> !p.isEmpty() && meanMedian(p) && sum(p).equals(mode(p).multiply(p.size()));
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
      case DIFFERENT_MEAN_MEDIAN_MODE:
        return p -> {
          final int k = p.size();
          if (k == 0 || meanMedian(p)) {
            return false;
          }
          final Z m = mode(p);
          return !sum(p).equals(m.multiply(k)) && !p.get(k / 2).add(p.get((k - 1) / 2)).equals(m.multiply2());
        };
      case ONLY_GEOMETRIC_MEAN:
      case INTEGRAL_GEOMETRIC_MEAN:
      case TWO_INTEGRAL_MEANS:
        final int g = exponentGcd(factors);
        return p -> !p.isEmpty() && g % p.size() == 0
          && (kind == Kind.INTEGRAL_GEOMETRIC_MEAN || (sum(p).mod(p.size()) == 0) == (kind == Kind.TWO_INTEGRAL_MEANS));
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
      : reduce(n, fs.divisorsSorted(), 1, new ArrayList<>(), p -> keep.test(p) ? Z.ONE : Z.ZERO, Z::add);
  }

  /**
   * Sum a weight over unordered factorizations using factors greater than one.
   * @param n positive number to factor
   * @param weight function of the nondecreasing list of factors
   * @return total weight, using the empty factorization for one
   */
  public static Z sum(final Z n, final Function<List<Z>, Z> weight) {
    return reduce(n, weight, Z::add);
  }

  /**
   * Combine weights of unordered factorizations using factors greater than one.
   * @param n positive number to factor
   * @param weight function of the nondecreasing list of factors
   * @param op associative operation combining two weights
   * @return combined weight, using the empty factorization for one
   */
  public static Z reduce(final Z n, final Function<List<Z>, Z> weight, final BinaryOperator<Z> op) {
    return n.isOne() ? weight.apply(Collections.emptyList())
      : reduce(n, Jaguar.factor(n).divisorsSorted(), 1, new ArrayList<>(), p -> weight.apply(List.copyOf(p)), op);
  }

  /**
   * Count ordered factorizations with nondecreasing keys.
   * @param n positive number to factor
   * @param key sort key for a factor
   * @return number of factorizations
   */
  public static Z ordered(final Z n, final Function<Z, Z> key) {
    final Map<Z, Z> keys = new HashMap<>();
    return sum(n, parts -> {
      // Only factors with equal keys may be permuted. Divide out identical copies.
      final Map<Z, Integer> sizes = new HashMap<>();
      Z ways = Z.ONE;
      int repeat = 0;
      Z prev = Z.ZERO;
      for (final Z d : parts) {
        repeat = d.equals(prev) ? repeat + 1 : 1;
        ways = ways.multiply(sizes.merge(keys.computeIfAbsent(d, key), 1, Integer::sum)).divide(repeat);
        prev = d;
      }
      return ways;
    });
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
