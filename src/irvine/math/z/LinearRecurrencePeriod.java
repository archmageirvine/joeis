package irvine.math.z;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.api.Matrix;
import irvine.math.function.Functions;
import irvine.math.group.IntegersMod;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;

/**
 * Least modular periods of reversible linear recurrences.
 * @author Gregory Morse
 */
public final class LinearRecurrencePeriod {

  private final int mDegree;
  private final Matrix<Z> mStep;
  private final int[] mCoefficients;
  private final int[] mSeed;

  /**
   * Set up a recurrence whose last-back coefficient is 1.
   * @param coefficients coefficients in oldest-to-newest order
   * @param seed an initial window in the same order
   */
  public LinearRecurrencePeriod(final int[] coefficients, final int[] seed) {
    if (coefficients.length == 0 || coefficients.length != seed.length || coefficients[0] != 1) {
      throw new IllegalArgumentException();
    }
    mDegree = seed.length;
    mCoefficients = coefficients.clone();
    mSeed = seed.clone();
    mStep = new DefaultMatrix<>(mDegree, mDegree, Z.ZERO);
    for (int j = 0; j < mDegree; ++j) {
      mStep.set(mDegree - 1, j, Z.valueOf(coefficients[j]));
      if (j > 0) {
        mStep.set(j - 1, j, Z.ONE);
      }
    }
  }

  private boolean fixes(final Matrix<Z> power, final Z modulus) {
    for (int i = 0; i < mDegree; ++i) {
      Z next = Z.ZERO;
      for (int j = 0; j < mDegree; ++j) {
        next = next.add(power.get(i, j).multiply(mSeed[j]));
      }
      if (!next.subtract(mSeed[i]).mod(modulus).isZero()) {
        return false;
      }
    }
    return true;
  }

  // Reduce a product modulo the monic characteristic polynomial.
  private static long[] multiply(final long[] a, final long[] b, final long[] c, final long modulus) {
    final int n = c.length;
    final long[] product = new long[a.length];
    for (int i = 0; i < n; ++i) {
      if (a[i] != 0) {
        for (int j = 0; j < n; ++j) {
          product[i + j] = (product[i + j] + a[i] * b[j]) % modulus;
        }
      }
    }
    for (int i = product.length - 1; i >= n; --i) {
      if (product[i] != 0) {
        for (int j = 0; j < n; ++j) {
          product[i - n + j] = (product[i - n + j] + product[i] * c[j]) % modulus;
        }
        product[i] = 0;
      }
    }
    return product;
  }

  private Predicate<Z> polynomialTest(final long modulus) {
    final int size = 2 * mDegree - 1;
    final long[] coefficients = new long[mDegree];
    final long[] terms = new long[size];
    for (int j = 0; j < mDegree; ++j) {
      coefficients[j] = Math.floorMod(mCoefficients[j], modulus);
      terms[j] = Math.floorMod(mSeed[j], modulus);
    }
    for (int k = mDegree; k < size; ++k) {
      for (int j = 0; j < mDegree; ++j) {
        terms[k] = (terms[k] + coefficients[j] * terms[k - mDegree + j]) % modulus;
      }
    }
    final long[] x = new long[size];
    x[mDegree == 1 ? 0 : 1] = mDegree == 1 ? coefficients[0] : 1;
    return exponent -> {
      long[] result = new long[size];
      result[0] = 1;
      long[] power = x;
      for (Z i = exponent; !i.isZero(); ) {
        if (i.isOdd()) {
          result = multiply(result, power, coefficients, modulus);
        }
        i = i.divide2();
        if (!i.isZero()) {
          power = multiply(power, power, coefficients, modulus);
        }
      }
      // The remainder of x^exponent represents the same shift on this window.
      for (int j = 0; j < mDegree; ++j) {
        long value = 0;
        for (int i = 0; i < mDegree; ++i) {
          value = (value + result[i] * terms[i + j]) % modulus;
        }
        if (value != terms[j]) {
          return false;
        }
      }
      return true;
    };
  }

  private Predicate<Z> returnTest(final Z modulus) {
    if (modulus.bitLength() <= Integer.SIZE - 1) {
      return polynomialTest(modulus.longValueExact());
    }
    final MatrixRing<Z> ring = new MatrixRing<>(mDegree, new IntegersMod(modulus));
    return k -> fixes(ring.pow(mStep, k), modulus);
  }

  private Z primePowerPeriod(final Z p, final int e) {
    // Each eigenvalue belongs to a field of degree at most mDegree.
    // A p-power kills the nilpotent part and lifts the identity to p^e.
    final Set<Z> factors = new LinkedHashSet<>();
    factors.add(p);
    Z bound = p.pow(e - 1);
    for (Z q = Z.ONE; q.compareTo(mDegree) < 0; q = q.multiply(p)) {
      bound = bound.multiply(p);
    }
    for (int d = 1; d <= mDegree; ++d) {
      final Z order = p.pow(d).subtract(1);
      bound = Functions.LCM.z(bound, order);
      for (final Z q : Jaguar.factor(order).toZArray()) {
        factors.add(q);
      }
    }
    final Predicate<Z> returns = returnTest(p.pow(e));
    for (final Z q : factors) {
      while (bound.mod(q).isZero()) {
        final Z next = bound.divide(q);
        if (!returns.test(next)) {
          break;
        }
        bound = next;
      }
    }
    return bound;
  }

  /**
   * Compute the period of the specified initial window.
   * @param modulus positive modulus
   * @return the least period
   */
  public Z period(final Z modulus) {
    Z period = Z.ONE;
    final FactorSequence fs = Jaguar.factor(modulus);
    for (final Z p : fs.toZArray()) {
      period = Functions.LCM.z(period, primePowerPeriod(p, fs.getExponent(p)));
    }
    return period;
  }
}
