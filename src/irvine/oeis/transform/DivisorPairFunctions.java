package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Statistics of the divisors of an integer and their complementary divisors.
 * @author Gregory Morse
 */
public final class DivisorPairFunctions {

  private DivisorPairFunctions() { }

  /**
   * Compute a bitwise extremum or aggregate over divisor pairs.
   * @param n positive integer
   * @param mode 0 for maximum AND, 1 for minimum OR, 2 for minimum XOR, 3 for aggregate OR
   * @return value of the statistic
   */
  public static Z bitwise(final long n, final int mode) {
    final Z value = Z.valueOf(n);
    Z res = mode == 1 || mode == 2 ? Z.valueOf(Long.MAX_VALUE) : Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (mode == 3) {
        res = res.or(d);
      } else {
        final Z q = value.divide(d);
        switch (mode) {
          case 0:
            res = res.max(d.and(q));
            break;
          case 1:
            res = res.min(d.or(q));
            break;
          default:
            res = res.min(d.xor(q));
            break;
        }
      }
    }
    return res;
  }

  /**
   * Find the longest consecutive divisibility chain.
   * @param n positive integer
   * @param includeOne include the divisor 1
   * @return chain length
   */
  public static int chain(final long n, final boolean includeOne) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    int best = 0;
    int length = 0;
    for (int k = includeOne ? 0 : 1; k < d.length; ++k) {
      length = length > 0 && d[k].mod(d[k - 1]).isZero() ? length + 1 : 1;
      best = Math.max(best, length);
    }
    return best;
  }

  /**
   * Test whether no adjacent proper divisors form a divisibility chain.
   * @param n positive integer
   * @return whether the proper divisors pass the test
   */
  public static boolean noChain(final long n) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    for (int k = 2; k + 1 < d.length; ++k) {
      if (d[k].mod(d[k - 1]).isZero()) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether the consecutive-integer runs fail to decrease weakly in length.
   * @param n positive integer
   * @return whether a run is longer than its predecessor
   */
  public static boolean runIncrease(final long n) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    int prev = Integer.MAX_VALUE;
    int length = 1;
    for (int k = 1; k < d.length; ++k) {
      if (d[k].subtract(d[k - 1]).isOne()) {
        ++length;
        if (length > prev) {
          return true;
        }
      } else {
        prev = length;
        length = 1;
      }
    }
    return false;
  }

  /**
   * Find a nontrivial divisor that divides one more than its complement.
   * @param n positive integer
   * @return whether such a divisor exists
   */
  public static boolean dividesSuccessor(final long n) {
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne() && Z.valueOf(n).divide(d).add(1).mod(d).isZero()) {
        return true;
      }
    }
    return false;
  }

  /**
   * Minimize d + ((n/d)-1)/2 where n/d is odd.
   * @param n positive integer
   * @return minimizing divisor
   */
  public static Z minimizingDivisor(final long n) {
    Z best = Z.valueOf(n);
    Z arg = best;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z q = Z.valueOf(n).divide(d);
      if (q.isOdd()) {
        final Z score = d.add(q.divide2());
        if (score.compareTo(best) < 0) {
          best = score;
          arg = d;
        }
      }
    }
    return arg;
  }

  /**
   * Find the smallest bitmask distinguishing all divisors.
   * @param n positive integer
   * @return minimum bitmask
   */
  public static Z separatingMask(final long n) {
    final Z[] d = Jaguar.factor(n).divisors();
    Z mask = Z.ONE.shiftLeft(Z.valueOf(n).bitLength()).subtract(1);
    final Set<Z> seen = new HashSet<>();
    // Clearing a high bit is preferable to clearing any combination of lower bits.
    // If keeping every lower bit still does not separate, this bit is required.
    for (int k = mask.bitLength() - 1; k >= 0; --k) {
      final Z candidate = mask.subtract(Z.ONE.shiftLeft(k));
      seen.clear();
      for (final Z t : d) {
        if (!seen.add(t.and(candidate))) {
          break;
        }
      }
      if (seen.size() == d.length) {
        mask = candidate;
      }
    }
    return mask;
  }

  /**
   * Take the divisors whose products with their complements have no binary carries.
   * @param n positive integer
   * @param divisors all divisors in the requested order
   * @return filtered divisors
   */
  public static List<Z> carryFree(final long n, final Z[] divisors) {
    final Z value = Z.valueOf(n);
    final int weight = value.bitCount();
    final List<Z> res = new ArrayList<>();
    for (final Z d : divisors) {
      if (weight == (long) d.bitCount() * value.divide(d).bitCount()) {
        res.add(d);
      }
    }
    return res;
  }

  /**
   * Count complementary divisor congruences.
   * @param n positive integer
   * @param reverse swap the two operands in the exponentiation
   * @return count
   */
  public static long congruences(final long n, final boolean reverse) {
    long total = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z q = Z.valueOf(n).divide(d);
      if ((reverse ? q.modPow(d, d.add(q)) : d.modPow(q, d.add(q))).equals(d)) {
        ++total;
      }
    }
    return total;
  }

  /**
   * Find the smallest divisor with a deficient or non-abundant quotient.
   * @param n positive integer
   * @param weak include perfect quotients
   * @return smallest divisor
   */
  public static Z deficiency(final long n, final boolean weak) {
    final Z value = Z.valueOf(n);
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      final Z q = value.divide(d);
      if (Functions.SIGMA1.z(q).compareTo(q.multiply2()) < (weak ? 1 : 0)) {
        return d;
      }
    }
    throw new IllegalStateException();
  }

  /**
   * Compute a statistic over pairs with perfect-power quotient, including quotient 1.
   * @param n positive integer
   * @param mode 0 for unitary divisor sum, 1 for divisor sum, 2 for the totient sum
   * @return value of the statistic
   */
  public static Z perfectPower(final long n, final int mode) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z q = Z.valueOf(n).divide(d);
      if ((mode != 0 || d.gcd(q).isOne()) && (q.isOne() || q.isPower() != null)) {
        sum = sum.add(mode == 2 ? Functions.PHI.z(d) : d);
      }
    }
    return sum;
  }

  /**
   * Count or sum divisor pairs whose gcd has only odd prime exponents.
   * @param n positive integer
   * @param sum sum the divisors rather than counting them
   * @return value of the statistic
   */
  public static Z oddExponents(final long n, final boolean sum) {
    Z res = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z g = d.gcd(Z.valueOf(n).divide(d));
      final FactorSequence fs = Jaguar.factor(g);
      boolean odd = true;
      for (final Z p : fs.toZArray()) {
        if ((fs.getExponent(p) & 1) == 0) {
          odd = false;
          break;
        }
      }
      if (odd) {
        res = res.add(sum ? d : Z.ONE);
      }
    }
    return res;
  }

  private static boolean distinct(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Set<Integer> seen = new HashSet<>();
    for (final Z p : fs.toZArray()) {
      if (!seen.add(fs.getExponent(p))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count pairs of divisors each having distinct prime exponents.
   * @param n positive integer
   * @return number of divisors
   */
  public static long distinctExponents(final long n) {
    long count = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (distinct(d) && distinct(Z.valueOf(n).divide(d))) {
        ++count;
      }
    }
    return count;
  }
}
