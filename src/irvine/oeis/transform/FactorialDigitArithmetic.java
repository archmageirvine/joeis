package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Divisibility, slope and prefix operations in factorial base.
 * @author Gregory Morse
 */
public final class FactorialDigitArithmetic {
  private FactorialDigitArithmetic() { }

  /**
   * Recover the integer from digits written most significant first.
   * @param digits digits, or coefficients in the factorial basis
   * @return value of the expansion
   */
  public static Z value(final List<Z> digits) {
    Z result = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      result = result.multiply(digits.size() - k + 1L).add(digits.get(k));
    }
    return result;
  }

  /**
   * Compute the factorial-base digit sum.
   * @param n nonnegative integer
   * @return digit sum
   */
  public static long sum(final Z n) {
    if (n.bitLength() < Long.SIZE) {
      return sum(n.longValueExact());
    }
    return ZUtils.factorialBaseList(n).stream().mapToLong(Z::longValueExact).sum();
  }

  /**
   * Compute the factorial-base digit sum of a machine integer.
   * @param n nonnegative integer
   * @return digit sum
   */
  public static long sum(final long n) {
    long value = n;
    long sum = 0;
    for (long r = 2; value > 0; ++r) {
      sum += value % r;
      value /= r;
    }
    return sum;
  }

  /**
   * Count occupied digit slopes, distinct nonzero digits, or hits.
   * @param n nonnegative integer
   * @return counts of nonzero digits, occupied slopes, distinct digits and hits
   */
  public static int[] slopes(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    final Set<Integer> slopes = new HashSet<>();
    final Set<Integer> values = new HashSet<>();
    int nonzero = 0;
    int hits = 0;
    for (int j = 0; j < digits.size(); ++j) {
      final int d = digits.get(j).intValueExact();
      if (d != 0) {
        final int h = digits.size() - j - d;
        ++nonzero;
        slopes.add(h);
        values.add(d);
        if (h > 0 && !digits.get(j + d).isZero()) {
          ++hits;
        }
      }
    }
    return new int[] {nonzero, slopes.size(), values.size(), hits};
  }

  /**
   * Find the least positive multiple with digits only zero or one.
   * @param n positive divisor
   * @return least multiple
   */
  public static Z binaryMultiple(final int n) {
    Z[] minima = new Z[n];
    minima[0] = Z.ZERO;
    Z factorial = Z.ONE;
    for (int k = 1; ; ++k) {
      final int residue = (int) factorial.mod(n);
      final Z complement = minima[(n - residue) % n];
      if (complement != null) {
        return factorial.add(complement);
      }
      final Z[] next = minima.clone();
      for (int j = 0; j < n; ++j) {
        final int sum = (int) ((j + (long) residue) % n);
        if (minima[j] != null && next[sum] == null) {
          // All sums using the newest factorial exceed every old sum.
          next[sum] = factorial.add(minima[j]);
        }
      }
      minima = next;
      factorial = factorial.multiply(k + 1L);
    }
  }

  /**
   * Find the least multiplier greater than one preserving the initial digits.
   * @param n nonnegative seed
   * @param zeros require all appended digits to be zero
   * @return least multiplier
   */
  public static Z prefixMultiplier(final Z n, final boolean zeros) {
    if (n.isZero()) {
      return Z.TWO;
    }
    final List<Z> digits = ZUtils.factorialBaseList(n);
    Z width = Z.ONE;
    for (int extra = 1; ; ++extra) {
      width = width.multiply(extra + 1L);
      digits.add(Z.ZERO);
      final Z lower = value(digits);
      final Z[] qr = lower.divideAndRemainder(n);
      if (qr[1].isZero()) {
        return qr[0];
      }
      if (!zeros && n.subtract(qr[1]).compareTo(width) < 0) {
        return qr[0].add(1);
      }
    }
  }

  /**
   * Find the shortest valid leading factorial digit word.
   * @param n nonnegative seed
   * @param zeros require all removed digits to be zero
   * @return shortest valid prefix
   */
  public static Z shortestPrefix(final Z n, final boolean zeros) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    int min = 1;
    for (int j = 0; j < digits.size(); ++j) {
      if (!digits.get(j).isZero()) {
        min = Math.max(min, zeros ? j + digits.get(j).intValueExact() : 1);
      }
    }
    for (int k = min; k < digits.size(); ++k) {
      boolean valid = true;
      for (int j = 0; j < k; ++j) {
        if (digits.get(j).intValueExact() > k - j) {
          valid = false;
          break;
        }
      }
      if (valid) {
        return value(digits.subList(0, k));
      }
    }
    return n;
  }

  /**
   * Compose two digit maps, with digit positions counted from the right.
   * @param n outer map
   * @param k inner map
   * @return integer representing the composition
   */
  public static Z compose(final Z n, final Z k) {
    final List<Z> outer = ZUtils.factorialBaseList(n);
    final List<Z> inner = ZUtils.factorialBaseList(k);
    final List<Z> result = new ArrayList<>();
    for (final Z d : inner) {
      final int p = outer.size() - d.intValueExact();
      result.add(p < 0 || p >= outer.size() ? Z.ZERO : outer.get(p));
    }
    return value(result);
  }

  /**
   * Test whether one expansion is a contiguous subword of another.
   * @param n expansion to search
   * @param word digits sought, most significant first
   * @return whether the word occurs
   */
  public static boolean contains(final Z n, final List<Z> word) {
    return Collections.indexOfSubList(ZUtils.factorialBaseList(n), word) >= 0;
  }
}
