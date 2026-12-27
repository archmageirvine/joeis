package irvine.oeis;

import irvine.math.LongUtils;
import irvine.math.z.Z;

/**
 * Least modulus ruling out a difference of a power and a square.
 * @author Gregory Morse
 */
public class PowerSquareObstruction extends Sequence0 {

  private final int mBase;
  private final int mSign;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param base base of the powers
   * @param reverse subtract the power from the square instead
   */
  protected PowerSquareObstruction(final int base, final boolean reverse) {
    mBase = base;
    mSign = reverse ? -1 : 1;
  }

  // Remove pairs of prime factors before testing the unit part.
  private static boolean squareModPrimePower(long v, final int p, int q) {
    while (q > 1 && v % p == 0) {
      v /= p;
      q /= p;
      if (q == 1) {
        return true;
      }
      if (v % p != 0) {
        return false;
      }
      v /= p;
      q /= p;
    }
    if (q == 1) {
      return true;
    }
    return p == 2 ? Math.floorMod(v, Math.min(q, 8)) == 1
      : LongUtils.modPow(Math.floorMod(v, p), (p - 1) / 2, p) == 1;
  }

  private static boolean squareMod(final long v, int m) {
    for (int p = 2; (long) p * p <= m; p += p == 2 ? 1 : 2) {
      if (m % p == 0) {
        int q = 1;
        do {
          m /= p;
          q *= p;
        } while (m % p == 0);
        if (!squareModPrimePower(v, p, q)) {
          return false;
        }
      }
    }
    return m == 1 || squareModPrimePower(v, m, m);
  }

  private boolean soluble(final long n, final int m) {
    long x = 1;
    // The first m powers cover the entire orbit, including any preperiod.
    for (int k = 0; k < m; ++k) {
      if (squareMod(x - n, m)) {
        return true;
      }
      x = x * mBase % m;
      if (x == 1 || x == 0) {
        return x == 0 && squareMod(-n, m);
      }
    }
    return false;
  }

  @Override
  public Z next() {
    final long n = mSign * ++mN;
    Z power = Z.ONE;
    // Interleave the two searches: an integer witness settles every modulus.
    long exponent = 0;
    for (int m = 2; ; m = Math.incrementExact(m)) {
      while (exponent * exponent < m) {
        if (power.compareTo(Z.valueOf(n)) >= 0 && power.subtract(n).isSquare()) {
          return Z.ZERO;
        }
        power = power.multiply(mBase);
        ++exponent;
      }
      if (!soluble(n, m)) {
        return Z.valueOf(m);
      }
    }
  }
}
