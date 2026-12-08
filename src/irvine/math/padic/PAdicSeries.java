package irvine.math.padic;

import java.util.function.Function;
import java.util.function.IntFunction;

import irvine.math.z.Z;

/**
 * Residues of p-adic exponentials and logarithms in a prime-power radix.
 * @author Gregory Morse
 */
public final class PAdicSeries {

  private final int mRadix;
  private final Z mBase;
  private final IntFunction<Z> mCompute;
  private int mDigits = 0;
  private Z mValue = Z.ZERO;
  private String mString = "";

  private PAdicSeries(final int radix, final IntFunction<Z> compute) {
    mRadix = radix;
    mBase = Z.valueOf(radix);
    mCompute = compute;
  }

  private static int prime(final int radix) {
    if (radix < 2) {
      throw new IllegalArgumentException("Invalid radix");
    }
    int p = 2;
    while (radix % p != 0) {
      ++p;
    }
    int b = radix;
    while (b % p == 0) {
      b /= p;
    }
    if (b != 1) {
      throw new IllegalArgumentException("Radix must be a prime power");
    }
    return p;
  }

  private static int valuation(int n, final int p) {
    int v = 0;
    while (n % p == 0) {
      n /= p;
      ++v;
    }
    return v;
  }

  private static Z series(final int p, final int precision, final int a, final boolean exp) {
    if (precision == 0) {
      return Z.ZERO;
    }
    if (a == 0) {
      return exp ? Z.ONE : Z.ZERO;
    }
    final Z prime = Z.valueOf(p);
    final int s = valuation(a, p);
    final long rate = (long) s * (p - 1) - 1;
    if (rate <= 0) {
      throw new IllegalArgumentException("Argument outside the supported convergence disk");
    }
    final Z modulus = prime.pow(precision);
    final Z u = Z.valueOf(a).divide(prime.pow(s));
    // Both v_p(k!) and v_p(k) are at most (k-1)/(p-1).
    // All terms at and beyond this cutoff vanish at the requested precision.
    final long limit = ((long) precision * (p - 1) + rate - 1) / rate;
    Z numerator = exp ? Z.ONE : Z.ZERO;
    Z denominator = Z.ONE;
    Z power = Z.ONE;
    Z primePower = Z.ONE;
    int v = 0;
    for (int k = 1; k < limit; ++k) {
      final int order = valuation(k, p);
      int free = k;
      for (int j = 0; j < order; ++j) {
        free /= p;
      }
      final int delta = exp ? s - order : Math.multiplyExact(s, k) - order - v;
      final Z move = prime.pow(Math.abs(delta));
      primePower = delta < 0 ? primePower.divide(move) : primePower.multiply(move);
      v += delta;
      power = power.multiply(u).mod(modulus);
      numerator = numerator.multiply(free);
      if (v < precision) {
        Z term = primePower.multiply(power);
        if (!exp) {
          term = term.multiply(denominator);
          if ((k & 1) == 0) {
            term = term.negate();
          }
        }
        numerator = numerator.add(term);
      }
      numerator = numerator.mod(modulus);
      denominator = denominator.multiply(free).mod(modulus);
    }
    return numerator.multiply(denominator.modInverse(modulus)).mod(modulus);
  }

  /**
   * Expand the exponential of an integer.
   * @param radix prime-power radix
   * @param argument argument in the p-adic convergence disk
   * @return the series
   */
  public static PAdicSeries exp(final int radix, final int argument) {
    final int p = prime(radix);
    final int e = valuation(radix, p);
    return new PAdicSeries(radix, n -> series(p, Math.multiplyExact(e, n), argument, true));
  }

  /**
   * Expand the logarithm of an integer.
   * @param radix prime-power radix
   * @param argument argument in 1 plus the p-adic convergence disk
   * @return the series
   */
  public static PAdicSeries log(final int radix, final int argument) {
    final int p = prime(radix);
    final int e = valuation(radix, p);
    return new PAdicSeries(radix, n -> series(p, Math.multiplyExact(e, n), argument - 1, false));
  }

  /**
   * Expand log(argument)/log(base), when the quotient is integral.
   * @param radix prime-power radix
   * @param argument argument of the logarithm
   * @param base logarithm base
   * @return the series
   */
  public static PAdicSeries log(final int radix, final int argument, final int base) {
    final int p = prime(radix);
    final int e = valuation(radix, p);
    if (base == 1 || (argument != 1 && valuation(argument - 1, p) < valuation(base - 1, p))) {
      throw new IllegalArgumentException("Invalid base or nonintegral logarithm");
    }
    final int s = valuation(base - 1, p);
    final Z factor = Z.valueOf(p).pow(s);
    return new PAdicSeries(radix, n -> {
      final int prec = Math.multiplyExact(e, n);
      final Z mod = Z.valueOf(p).pow(prec);
      final Z num = series(p, prec + s, argument - 1, false).divide(factor);
      final Z den = series(p, prec + s, base - 1, false).divide(factor);
      return num.multiply(den.modInverse(mod)).mod(mod);
    });
  }

  private void require(final int digits) {
    if (digits > mDigits) {
      mDigits = Math.max(digits, 2 * mDigits);
      mValue = mCompute.apply(mDigits);
      if (mRadix <= 36) {
        mString = mValue.toString(mRadix);
      }
    }
  }

  /**
   * Least nonnegative representative at the given precision.
   * @param digits number of digits
   * @return residue
   */
  public Z approximation(final int digits) {
    require(digits);
    return mValue.mod(mBase.pow(digits));
  }

  /**
   * Function giving residues modulo radix^(n+shift).
   * @param shift shift in the precision
   * @return sequence function
   */
  public Function<Long, Z> approximants(final int shift) {
    return n -> approximation(Math.toIntExact(n + shift));
  }

  /**
   * Digits in increasing order of significance.
   * @param offset index of the first digit
   * @return sequence function
   */
  public Function<Long, Z> digits(final int offset) {
    return n -> {
      final int index = Math.toIntExact(n - offset);
      require(index + 1);
      if (mRadix <= 36) {
        return Z.valueOf(index >= mString.length() ? 0
          : Character.digit(mString.charAt(mString.length() - 1 - index), mRadix));
      }
      return Z.valueOf(mValue.divide(mBase.pow(index)).mod(mRadix));
    };
  }
}
