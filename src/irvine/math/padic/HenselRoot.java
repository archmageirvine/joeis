package irvine.math.padic;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Lifts a specified local root in each prime factor of a radix.
 * @author Gregory Morse
 */
public final class HenselRoot {

  @FunctionalInterface
  private interface Equation {
    Z[] evaluate(Z x, Z modulus);
  }

  private static final class Local {
    private final Z mPrime;
    private final int mExponent;
    private final Z mDerivativeFactor;
    private final int mValuation;
    private Z mRoot;
    private Z mModulus;
    private int mDigits;

    private Local(final int prime, final int exponent, final int digits, final Z seed, final Equation eq) {
      mPrime = Z.valueOf(prime);
      mExponent = exponent;
      mDigits = exponent * digits;
      mModulus = mPrime.pow(mDigits);
      mRoot = seed.mod(mModulus);
      final Z[] value = eq.evaluate(mRoot, mModulus);
      if (!value[0].isZero() || value[1].isZero()) {
        throw new IllegalArgumentException("Uncertified seed");
      }
      Z derivative = value[1];
      int valuation = 0;
      while (derivative.mod(prime) == 0) {
        derivative = derivative.divide(prime);
        ++valuation;
      }
      mValuation = valuation;
      mDerivativeFactor = mPrime.pow(valuation);
      if (!eq.evaluate(mRoot, mModulus.multiply(mDerivativeFactor))[0].isZero()) {
        throw new IllegalArgumentException("Seed does not determine a lift");
      }
    }

    private Z lift(final int digits, final Equation eq) {
      final int target = Math.multiplyExact(mExponent, digits);
      while (mDigits < target) {
        // v_p(f') is constant on the branch and smaller than mDigits.
        // A Newton increment of valuation at least mDigits may omit
        // quadratic terms modulo p^(2*mDigits).
        final int width = Math.min(mDigits - mValuation, target - mDigits);
        final Z step = mPrime.pow(width);
        final Z nextModulus = mModulus.multiply(step);
        final Z[] value = eq.evaluate(mRoot, nextModulus.multiply(mDerivativeFactor));
        final Z error = value[0].divide(mModulus.multiply(mDerivativeFactor));
        final Z unit = value[1].divide(mDerivativeFactor).mod(step);
        mRoot = mRoot.add(error.negate().multiply(unit.modInverse(step)).mod(step).multiply(mModulus));
        mModulus = nextModulus;
        mDigits += width;
      }
      return mRoot;
    }
  }

  private final int mRadix;
  private final Z mBase;
  private final List<Local> mFactors = new ArrayList<>();
  private final Equation mEquation;
  private int mDigits = 0;
  private Z mRoot = Z.ZERO;
  private String mString = "";

  private HenselRoot(final int radix, final int digits, final Z seed, final Equation eq) {
    if (radix < 2 || digits < 1) {
      throw new IllegalArgumentException("Invalid radix or seed precision");
    }
    mRadix = radix;
    mBase = Z.valueOf(radix);
    mEquation = eq;
    int b = radix;
    for (int p = 2; p <= b; ++p) {
      if (b % p == 0) {
        int exponent = 0;
        while (b % p == 0) {
          ++exponent;
          b /= p;
        }
        mFactors.add(new Local(p, exponent, digits, seed, eq));
      }
    }
  }

  /**
   * Root of denominator*x^power - numerator.
   * @param radix radix
   * @param digits number of digits specifying the branch
   * @param seed branch residue
   * @param power exponent
   * @param numerator numerator of the radicand
   * @param denominator denominator of the radicand
   * @return lifting engine
   */
  public static HenselRoot power(final int radix, final int digits, final Z seed, final int power, final Z numerator, final Z denominator) {
    return new HenselRoot(radix, digits, seed, (x, mod) -> {
      final Z scaled = x.modPow(power - 1, mod).multiply(denominator);
      return new Z[] {scaled.multiply(x).subtract(numerator).mod(mod), scaled.multiply(power).mod(mod)};
    });
  }

  /**
   * Periodic point of x -> x^power + 1.
   * @param radix radix
   * @param digits number of digits specifying the branch
   * @param seed branch residue
   * @param power exponent
   * @param period period of the orbit
   * @return lifting engine
   */
  public static HenselRoot periodic(final int radix, final int digits, final Z seed, final int power, final int period) {
    return new HenselRoot(radix, digits, seed, (x, mod) -> {
      Z y = x;
      Z derivative = Z.ONE;
      for (int j = 0; j < period; ++j) {
        final Z z = y.modPow(power - 1, mod);
        derivative = derivative.multiply(z).multiply(power).mod(mod);
        y = y.multiply(z).add(1).mod(mod);
      }
      return new Z[] {y.subtract(x).mod(mod), derivative.subtract(1).mod(mod)};
    });
  }

  /**
   * Root of an integer polynomial.
   * @param radix radix
   * @param digits number of digits specifying the branch
   * @param seed branch residue
   * @param coefficients coefficients in increasing order
   * @return lifting engine
   */
  public static HenselRoot polynomial(final int radix, final int digits, final Z seed, final long... coefficients) {
    final long[] coeff = coefficients.clone();
    return new HenselRoot(radix, digits, seed, (x, mod) -> {
      Z y = Z.ZERO;
      Z derivative = Z.ZERO;
      for (int j = coeff.length - 1; j >= 0; --j) {
        derivative = derivative.multiply(x).add(y).mod(mod);
        y = y.multiply(x).add(coeff[j]).mod(mod);
      }
      return new Z[] {y, derivative};
    });
  }

  private void require(final int digits) {
    if (digits > mDigits) {
      mDigits = Math.max(digits, 2 * mDigits);
      final Z[] residues = new Z[mFactors.size()];
      final Z[] moduli = new Z[mFactors.size()];
      for (int k = 0; k < mFactors.size(); ++k) {
        final Local local = mFactors.get(k);
        residues[k] = local.lift(mDigits, mEquation);
        moduli[k] = local.mPrime.pow(Math.multiplyExact(mDigits, local.mExponent));
      }
      mRoot = residues.length == 1 ? residues[0] : ZUtils.chineseRemainderTheorem(residues, moduli);
      if (mRadix <= 36) {
        mString = mRoot.toString(mRadix);
      }
    }
  }

  /**
   * Return the least nonnegative representative at the given precision.
   * @param digits number of radix digits
   * @return residue
   */
  public Z approximation(final int digits) {
    require(digits);
    return mRoot.mod(mBase.pow(digits));
  }

  /**
   * Return the finite approximants modulo radix^n.
   * @return function of the precision n
   */
  public Function<Long, Z> approximants() {
    return n -> approximation(Math.toIntExact(n));
  }

  /**
   * Generate digits starting with the least significant digit.
   * @param offset sequence index of the least significant digit
   * @return digit function
   */
  public Function<Long, Z> digits(final int offset) {
    return n -> {
      final int index = Math.toIntExact(n - offset);
      require(index + 1);
      if (mRadix <= 36) {
        return Z.valueOf(index >= mString.length() ? 0
          : Character.digit(mString.charAt(mString.length() - 1 - index), mRadix));
      }
      return Z.valueOf(mRoot.divide(mBase.pow(index)).mod(mRadix));
    };
  }
}
