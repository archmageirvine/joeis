package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FiniteSequence;

/**
 * Finite trees of primes obtained by appending or prepending a nonzero digit.
 * @author Gregory Morse
 */
public class TruncatablePrimes extends FiniteSequence {

  /** Output associated with a level of the tree. */
  public enum Output {
    /** Prime values. */
    VALUES,
    /** Base digits read as decimal digits. */
    DIGITS,
    /** Base digits of primes truncatable on both sides. */
    BOTH,
    /** Number of primes, including the first empty level. */
    COUNT,
    /** Least prime. */
    MIN,
    /** Greatest prime. */
    MAX,
    /** Primes with no prime extension. */
    LEAVES
  }

  // Sorenson and Webster, Strong pseudoprimes to twelve prime bases,
  // Theorem 1.1: least strong pseudoprime to the first thirteen prime bases.
  private static final Z LIMIT = new Z("3317044064679887385961981");
  private static final int[] BASES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};

  private static boolean isPrime(final Z n) {
    if (n.bitLength() <= 61) {
      return n.isPrime();
    }
    if (n.isEven()) {
      return false;
    }
    for (final int b : BASES) {
      if (!ZUtils.sprpTest(Z.valueOf(b), n)) {
        return false;
      }
    }
    return n.compareTo(LIMIT) < 0 || n.isPrime();
  }

  private static boolean primeSuffixes(final Z p, final int base) {
    for (Z power = Z.valueOf(base); power.compareTo(p) <= 0; power = power.multiply(base)) {
      if (!isPrime(p.mod(power))) {
        return false;
      }
    }
    return true;
  }

  private static List<Z> terms(final int base, final boolean left, final Output output) {
    final List<Z> result = new ArrayList<>();
    List<Z> level = Collections.singletonList(Z.ZERO);
    Z place = Z.ONE;
    while (!level.isEmpty()) {
      final List<Z> next = new ArrayList<>();
      for (final Z p : level) {
        final int before = next.size();
        for (int d = 1; d < base; ++d) {
          final Z candidate = left ? place.multiply(d).add(p) : p.multiply(base).add(d);
          if (isPrime(candidate)) {
            next.add(candidate);
          }
        }
        if (output == Output.LEAVES && before == next.size() && !p.isZero()) {
          result.add(p);
        }
      }
      if (left) {
        Collections.sort(next);
      }
      switch (output) {
        case COUNT:
          result.add(Z.valueOf(next.size()));
          break;
        case MIN:
        case MAX:
          if (!next.isEmpty()) {
            result.add(next.get(output == Output.MIN ? 0 : next.size() - 1));
          }
          break;
        case VALUES:
          result.addAll(next);
          break;
        case DIGITS:
        case BOTH:
          for (final Z p : next) {
            if (output == Output.DIGITS || primeSuffixes(p, base)) {
              result.add(new Z(p.toString(base)));
            }
          }
          break;
        case LEAVES:
          break;
        default:
          throw new UnsupportedOperationException();
      }
      level = next;
      place = place.multiply(base);
    }
    return result;
  }

  /**
   * Construct the sequence for a finite prime tree.
   * @param base radix
   * @param left true for left truncation
   * @param output requested statistic
   */
  public TruncatablePrimes(final int base, final boolean left, final Output output) {
    super(1, FINITE, terms(base, left, output));
  }
}
