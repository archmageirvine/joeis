package irvine.math.z;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;

/**
 * Lunar addition and multiplication in factorial or primorial base.
 * @author Gregory Morse
 */
public final class MixedRadixLunar {

  private MixedRadixLunar() {
  }

  private static long radix(final int i, final boolean primorial) {
    return primorial ? Functions.PRIME.l(i + 1L) : i + 2L;
  }

  private static List<Long> digits(final long n, final boolean primorial) {
    long v = n;
    final List<Long> t = new ArrayList<>();
    while (v != 0) {
      final long r = radix(t.size(), primorial);
      t.add(v % r);
      v /= r;
    }
    return t;
  }

  private static Z encode(final long[] digits, final boolean primorial) {
    Z result = Z.ZERO;
    for (int i = digits.length - 1; i >= 0; --i) {
      result = result.multiply(radix(i, primorial)).add(digits[i]);
    }
    return result;
  }

  /**
   * Take the maximum at each matching digit position.
   * @param n first integer
   * @param k second integer
   * @param primorial whether to use primorial rather than factorial radix
   * @return lunar sum
   */
  public static Z add(final long n, final long k, final boolean primorial) {
    final List<Long> a = digits(n, primorial);
    final List<Long> b = digits(k, primorial);
    final long[] result = new long[Math.max(a.size(), b.size())];
    for (int i = 0; i < result.length; ++i) {
      result[i] = Math.max(i < a.size() ? a.get(i) : 0, i < b.size() ? b.get(i) : 0);
    }
    return encode(result, primorial);
  }

  /**
   * Combine the digits of all integers from zero through n by maximum.
   * @param n last summand
   * @param primorial whether to use primorial rather than factorial radix
   * @return cumulative lunar sum
   */
  public static Z prefixSum(final long n, final boolean primorial) {
    final List<Long> a = digits(n, primorial);
    final long[] result = new long[a.size()];
    for (int i = 0; i < result.length; ++i) {
      // The integer just below the highest place attains all smaller maxima.
      result[i] = i == result.length - 1 ? a.get(i) : radix(i, primorial) - 1;
    }
    return encode(result, primorial);
  }

  /**
   * Convolve the digit arrays with minimum as product and maximum as sum.
   * @param n first integer
   * @param k second integer
   * @param primorial whether to use primorial rather than factorial radix
   * @return lunar product
   */
  public static Z multiply(final long n, final long k, final boolean primorial) {
    if (n == 0 || k == 0) {
      return Z.ZERO;
    }
    final List<Long> a = digits(n, primorial);
    final List<Long> b = digits(k, primorial);
    final long[] result = new long[a.size() + b.size() - 1];
    for (int i = 0; i < a.size(); ++i) {
      for (int j = 0; j < b.size(); ++j) {
        result[i + j] = Math.max(result[i + j], Math.min(a.get(i), b.get(j)));
      }
    }
    return encode(result, primorial);
  }
}
