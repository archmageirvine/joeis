package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;

/**
 * Digit arithmetic in primorial base.
 * @author Gregory Morse
 */
public final class PrimorialDigits {
  private PrimorialDigits() { }

  /**
   * Retrieve the significant digits, most significant first.
   * @param n nonnegative integer
   * @return digit list
   */
  public static List<Z> digits(final Z n) {
    return PrimorialBase.primorialBaseList(n);
  }

  /**
   * Convert digit coefficients to an integer.
   * @param digits digit coefficients, most significant first
   * @return integer value
   */
  public static Z value(final List<Z> digits) {
    Z result = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      result = result.multiply(Functions.PRIME.z(digits.size() - k)).add(digits.get(k));
    }
    return result;
  }

  /**
   * Return the sum of all the digits.
   * @param n nonnegative integer
   * @return digit sum
   */
  public static long sum(final long n) {
    long v = n;
    long sum = 0;
    for (long r = 1; v > 0; ++r) {
      final long p = Functions.PRIME.l(r);
      sum += v % p;
      v /= p;
    }
    return sum;
  }

  /**
   * Return the sum of all the digits.
   * @param n nonnegative integer
   * @return digit sum
   */
  public static long sum(final Z n) {
    return n.bitLength() < Long.SIZE ? sum(n.longValueExact()) : digits(n).stream().mapToLong(Z::longValueExact).sum();
  }

  /**
   * Return the alternating sum of digits, with positive sign on the units digit.
   * @param n nonnegative integer
   * @return alternating sum
   */
  public static long alternatingSum(final Z n) {
    final List<Z> d = digits(n);
    long sum = 0;
    for (int k = 0; k < d.size(); ++k) {
      sum += ((d.size() - 1 - k) & 1) == 0 ? d.get(k).longValueExact() : -d.get(k).longValueExact();
    }
    return sum;
  }

  /**
   * Retrieve a digit by its zero-based position from the right.
   * @param d digit list
   * @param k position
   * @return digit, zero beyond the end
   */
  public static Z digit(final List<Z> d, final int k) {
    return k >= d.size() ? Z.ZERO : d.get(d.size() - 1 - k);
  }

  /**
   * Check whether adding two integers creates any carry in primorial base.
   * @param n first addend
   * @param k second addend
   * @return true if no carry
   */
  public static boolean carryFree(final Z n, final Z k) {
    final List<Z> a = digits(n);
    final List<Z> b = digits(k);
    for (int j = 0; j < Math.max(a.size(), b.size()); ++j) {
      if (digit(a, j).add(digit(b, j)).compareTo(Functions.PRIME.z(j + 1)) >= 0) {
        return false;
      }
    }
    return true;
  }

  /**
   * Calculate either a componentwise minimum or a carryless modular sum.
   * @param n first expansion
   * @param k second expansion
   * @param minimum true for minimum, false for modular sum
   * @return transformed integer
   */
  public static Z combine(final long n, final long k, final boolean minimum) {
    final List<Z> a = digits(Z.valueOf(n));
    final List<Z> b = digits(Z.valueOf(k));
    final List<Z> out = new ArrayList<>();
    for (int j = Math.max(a.size(), b.size()) - 1; j >= 0; --j) {
      final Z x = digit(a, j);
      final Z y = digit(b, j);
      out.add(minimum ? x.min(y) : x.add(y).mod(Functions.PRIME.z(j + 1)));
    }
    return value(out);
  }
}
