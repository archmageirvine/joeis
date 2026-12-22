package irvine.oeis.recur;

import irvine.math.z.Z;

/**
 * First zero modulo n in a Fibonacci-type recurrence.
 * @author Gregory Morse
 */
public final class FibonacciRecurrenceDivisibility {

  private FibonacciRecurrenceDivisibility() { }

  /**
   * First positive index of a zero for U(0)=0, U(1)=1 and U(k+2)=c*U(k+1)+U(k).
   * @param c recurrence coefficient
   * @param n positive modulus
   * @return the first positive index
   */
  public static Z firstPositiveZero(final int c, final Z n) {
    return firstZero(c, 0, n, false);
  }

  /**
   * First nonnegative index of a Lucas number divisible by n.
   * @param n positive modulus
   * @return the index, or -1 if one period contains no zero
   */
  public static Z lucasZero(final Z n) {
    return firstZero(1, 2, n, true);
  }

  private static Z firstZero(final int c, final int seed, final Z n, final boolean includeZero) {
    if (n.signum() <= 0 || c <= 0) {
      throw new IllegalArgumentException("Expected a positive modulus and coefficient");
    }
    // Both the recurrence update and a complete orbit (at most n^2 pairs)
    // fit in long arithmetic for a positive int modulus.
    if (n.bitLength() <= 31) {
      final long modulus = n.longValueExact();
      final long x = seed % modulus;
      final long y = 1 % modulus;
      if (includeZero && x == 0) {
        return Z.ZERO;
      }
      long a = x;
      long b = y;
      long k = 1;
      do {
        if (b == 0) {
          return Z.valueOf(k);
        }
        final long t = (c * b + a) % modulus;
        a = b;
        b = t;
        ++k;
      } while (a != x || b != y);
      return Z.NEG_ONE;
    }
    final Z x = Z.valueOf(seed).mod(n);
    final Z y = Z.ONE.mod(n);
    if (includeZero && x.isZero()) {
      return Z.ZERO;
    }
    Z a = x;
    Z b = y;
    Z k = Z.ONE;
    // The pair recurrence is invertible, so there is no transient prefix.
    do {
      if (b.isZero()) {
        return k;
      }
      final Z t = b.multiply(c).add(a).mod(n);
      a = b;
      b = t;
      k = k.add(1);
    } while (!a.equals(x) || !b.equals(y));
    return Z.NEG_ONE;
  }
}
