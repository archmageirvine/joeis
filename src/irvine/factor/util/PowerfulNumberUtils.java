package irvine.factor.util;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Arithmetic of the exponents and divisors of powerful numbers.
 * @author Gregory Morse
 */
public final class PowerfulNumberUtils {

  private PowerfulNumberUtils() { }

  /**
   * Count prime exponents satisfying a predicate.
   * @param n positive integer
   * @param predicate test on an exponent
   * @return number of matching exponents
   */
  public static int countExponents(final Z n, final IntPredicate predicate) {
    final FactorSequence fs = Jaguar.factor(n);
    int count = 0;
    for (final Z p : fs.toZArray()) {
      if (predicate.test(fs.getExponent(p))) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Test all prime exponents.
   * @param n positive integer
   * @param predicate test on an exponent
   * @return true if all exponents satisfy the predicate
   */
  public static boolean allExponents(final Z n, final IntPredicate predicate) {
    return countExponents(n, predicate.negate()) == 0;
  }

  /**
   * Test whether no exponent is a proper multiple of another.
   * @param n positive integer
   * @return true if the distinct exponents are pairwise indivisible
   */
  public static boolean incomparableExponents(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Set<Integer> exponents = new HashSet<>();
    for (final Z p : fs.toZArray()) {
      exponents.add(fs.getExponent(p));
    }
    for (final int a : exponents) {
      for (final int b : exponents) {
        if (b > a && b % a == 0) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Count powerful divisors, allowing exponent zero or at least two.
   * @param n positive integer
   * @return number of powerful divisors
   */
  public static Z countDivisors(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z count = Z.ONE;
    for (final Z p : fs.toZArray()) {
      count = count.multiply(fs.getExponent(p));
    }
    return count;
  }

  /**
   * Sum powerful divisors.
   * @param n positive integer
   * @return sum of powerful divisors
   */
  public static Z sumDivisors(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z sum = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final Z geometric = p.pow((long) fs.getExponent(p) + 1).subtract(1).divide(p.subtract(1));
      sum = sum.multiply(geometric.subtract(p));
    }
    return sum;
  }

  /**
   * Test whether the exponents of different primes are not all the same.
   * @param n positive integer
   * @return true if the least and greatest exponents differ
   */
  public static boolean nonuniformExponents(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return fs.minExponent() != fs.maxExponent();
  }

  /**
   * Count factorizations into prime powers having exponents at least two.
   * @param n positive integer
   * @return number of unordered factorizations
   */
  public static Z factorizations(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z count = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      count = count.multiply(Functions.PARTITIONS.z(e).subtract(Functions.PARTITIONS.z(e - 1)));
    }
    return count;
  }

  /**
   * Find the least positive number whose square is divisible by n.
   * @param n positive integer
   * @return least such number
   */
  public static Z squareMultipleRoot(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z root = Z.ONE;
    for (final Z p : fs.toZArray()) {
      root = root.multiply(p.pow((fs.getExponent(p) + 1L) / 2));
    }
    return root;
  }
}
