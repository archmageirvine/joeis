package irvine.oeis.a169;

import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Decimal digit operations with a nonstandard product or sum.
 * @author Gregory Morse
 */
final class CarrylessDigitVariants {

  private CarrylessDigitVariants() {
  }

  static int root(final int n) {
    return n == 0 ? 0 : 1 + (n - 1) % 9;
  }

  static Z doubled(long n, final IntUnaryOperator digit) {
    final StringBuilder sb = new StringBuilder();
    do {
      sb.append(digit.applyAsInt(2 * (int) (n % 10)));
      n /= 10;
    } while (n != 0);
    return new Z(sb.reverse());
  }

  static Z square(final long n, final IntBinaryOperator times, final IntBinaryOperator plus) {
    final String s = Long.toString(n);
    final int last = s.length() - 1;
    final StringBuilder sb = new StringBuilder(2 * last + 1);
    for (int k = 0; k <= 2 * last; ++k) {
      final int first = Math.max(0, k - last);
      int coefficient = times.applyAsInt(s.charAt(first) - '0', s.charAt(k - first) - '0');
      for (int j = first + 1; j <= Math.min(k, last); ++j) {
        coefficient = plus.applyAsInt(coefficient, times.applyAsInt(s.charAt(j) - '0', s.charAt(k - j) - '0'));
      }
      sb.append(coefficient);
    }
    return new Z(sb);
  }
}
