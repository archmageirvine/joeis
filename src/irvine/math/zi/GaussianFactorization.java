package irvine.math.zi;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Factor a nonzero Gaussian integer using first-quadrant prime representatives.
 * @author Gregory Morse
 */
public final class GaussianFactorization {

  private static final Zi ONE_PLUS_I = new Zi(1, 1);

  private final List<Zi> mPrimes = new ArrayList<>();
  private final List<Integer> mExponents = new ArrayList<>();
  private Zi mUnit;

  /**
   * Factor a nonzero Gaussian integer.
   * @param n number to factor
   */
  public GaussianFactorization(final Zi n) {
    if (Zi.ZERO.equals(n)) {
      throw new IllegalArgumentException("Cannot factor zero");
    }
    mUnit = n;
    final FactorSequence fs = Jaguar.factor(n.abs());
    for (final Z p : fs.toZArray()) {
      if (Z.TWO.equals(p)) {
        remove(ONE_PLUS_I);
      } else if (p.testBit(1)) {
        remove(new Zi(p));
      } else {
        final Zi pi = splitPrime(p);
        remove(pi);
        remove(new Zi(pi.im(), pi.re()));
      }
    }
  }

  private void remove(final Zi p) {
    final Zi conjugate = p.conjugate();
    final Z norm = p.abs();
    int exponent = 0;
    while (true) {
      final Zi numerator = mUnit.multiply(conjugate);
      if (!numerator.re().mod(norm).isZero() || !numerator.im().mod(norm).isZero()) {
        break;
      }
      mUnit = new Zi(numerator.re().divide(norm), numerator.im().divide(norm));
      ++exponent;
    }
    if (exponent != 0) {
      mPrimes.add(p);
      mExponents.add(exponent);
    }
  }

  /**
   * Return the Gaussian prime a+bi above a rational prime p = 1 (mod 4),
   * with 0 &lt; a &lt; b.
   * @param p rational prime
   * @return Gaussian prime
   */
  public static Zi splitPrime(final Z p) {
    for (Z a = Z.ONE; a.square().multiply2().compareTo(p) < 0; a = a.add(1)) {
      final Z[] b = p.subtract(a.square()).sqrtAndRemainder();
      if (b[1].isZero()) {
        return new Zi(a, b[0]);
      }
    }
    throw new IllegalArgumentException("Not a split prime: " + p);
  }

  /**
   * Return the arithmetic derivative, taking the derivative of each
   * chosen prime to be one and the derivative of a unit to be zero.
   * @param n Gaussian integer
   * @return derivative
   */
  public static Zi derivative(final Zi n) {
    if (Zi.ZERO.equals(n)) {
      return Zi.ZERO;
    }
    final GaussianFactorization f = new GaussianFactorization(n);
    Zi sum = Zi.ZERO;
    for (int k = 0; k < f.mPrimes.size(); ++k) {
      sum = sum.add(n.divide(f.mPrimes.get(k)).multiply(f.mExponents.get(k)));
    }
    return sum;
  }

  /**
   * Return the Gaussian-valued totient, not the number of residue units.
   * @return product of (p - 1)*p^(e - 1), including the unit
   */
  public Zi totient() {
    Zi res = mUnit;
    for (int k = 0; k < mPrimes.size(); ++k) {
      final Zi p = mPrimes.get(k);
      res = res.multiply(p.subtract(Z.ONE).multiply(p.pow(mExponents.get(k) - 1)));
    }
    return res;
  }

  /**
   * Return the Spira divisor sum, identifying associate divisors.
   * @return sum of divisors
   */
  public Zi divisorSum() {
    Zi res = Zi.ONE;
    for (int k = 0; k < mPrimes.size(); ++k) {
      final Zi p = mPrimes.get(k);
      res = res.multiply(p.pow(mExponents.get(k) + 1L).subtract(Z.ONE).divide(p.subtract(Z.ONE)));
    }
    return res;
  }

  /**
   * Return the sum of the unitary divisors, identifying associates.
   * @return sum of unitary divisors
   */
  public Zi unitaryDivisorSum() {
    Zi res = Zi.ONE;
    for (int k = 0; k < mPrimes.size(); ++k) {
      res = res.multiply(mPrimes.get(k).pow(mExponents.get(k)).add(Z.ONE));
    }
    return res;
  }
}
