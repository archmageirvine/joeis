package irvine.math.function;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Arithmetic on primorial digit vectors.
 * @author Gregory Morse
 */
public final class PrimorialDigitArithmetic {

  private PrimorialDigitArithmetic() { }

  /**
   * Return the requested digit, counting from the right starting at zero.
   * @param n nonnegative integer
   * @param k digit index
   * @return digit, with zeros outside the expansion
   */
  public static Z digit(final Z n, final int k) {
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    return k < digits.size() ? digits.get(digits.size() - 1 - k) : Z.ZERO;
  }

  /**
   * Whether the prime product encoded by b divides the one encoded by a.
   * @param a encoded dividend
   * @param b encoded divisor
   * @return true if each digit of b is at most the corresponding digit of a
   */
  public static boolean divides(final Z a, final Z b) {
    if (a.compareTo(b) < 0) {
      return false;
    }
    if (b.isZero() || a.equals(b)) {
      return true;
    }
    final List<Z> ad = PrimorialBase.primorialBaseList(a);
    final List<Z> bd = PrimorialBase.primorialBaseList(b);
    final int shift = ad.size() - bd.size();
    for (int k = 0; k < bd.size(); ++k) {
      if (ad.get(shift + k).compareTo(bd.get(k)) < 0) {
        return false;
      }
    }
    return true;
  }

  /**
   * Check whether one primorial expansion ends in another.
   * @param a full expansion
   * @param b suffix
   * @return true if the suffix agrees, taking zero to have empty support
   */
  public static boolean hasSuffix(final Z a, final Z b) {
    return b.isZero() || a.mod(Functions.PRIMORIAL_COUNT.z(PrimorialBase.primorialBaseList(b).size())).equals(b);
  }

  /**
   * Encode the set of occupied digit positions as bits.
   * @param n nonnegative integer
   * @return support of the digit vector
   */
  public static Z support(final Z n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    Z result = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      if (!digits.get(k).isZero()) {
        result = result.setBit(digits.size() - 1 - k);
      }
    }
    return result;
  }

  /**
   * Check whether the radix primes of the nonzero digits divide another number.
   * @param n nonnegative encoded number
   * @param value value tested for divisibility
   * @return true if each occupied radix prime divides value
   */
  public static boolean supportedPrimesDivide(final Z n, final Z value) {
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    final Fast prime = new Fast();
    Z p = Z.TWO;
    for (int k = digits.size() - 1; k >= 0; --k) {
      if (!digits.get(k).isZero() && !value.mod(p).isZero()) {
        return false;
      }
      p = prime.nextPrime(p);
    }
    return true;
  }

  /**
   * Test whether n is a primorial.
   * @param n nonnegative integer
   * @param includeOne whether to include the empty primorial
   * @return true for a single leading one and all remaining digits zero
   */
  public static boolean isPrimorial(final Z n, final boolean includeOne) {
    if (!includeOne && n.isOne()) {
      return false;
    }
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    return digits.get(0).isOne() && digits.subList(1, digits.size()).stream().allMatch(Z::isZero);
  }

  /**
   * Test for a partial sum of primorials greater than one.
   * @param n nonnegative integer
   * @return true when every digit is one, with at least two digits
   */
  public static boolean isPrimorialSum(final Z n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    return digits.size() > 1 && digits.stream().allMatch(Z::isOne);
  }

  private static Z carries(final Z a, final Z b, final boolean stopAtFirst) {
    final List<Z> ad = PrimorialBase.primorialBaseList(a);
    final List<Z> bd = PrimorialBase.primorialBaseList(b);
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z result = Z.ONE;
    for (int k = 1; k <= Math.min(ad.size(), bd.size()); ++k) {
      if (ad.get(ad.size() - k).add(bd.get(bd.size() - k)).compareTo(p) >= 0) {
        if (stopAtFirst) {
          return p;
        }
        result = result.multiply(p);
      }
      p = prime.nextPrime(p);
    }
    return result;
  }

  /**
   * Product of radices for digit sums that exceed the available digit range.
   * @param a first summand
   * @param b second summand
   * @return product, without propagated carries
   */
  public static Z carryProduct(final Z a, final Z b) {
    return carries(a, b, false);
  }

  /**
   * Test addition in the primorial base.
   * @param a first summand
   * @param b second summand
   * @return true if the addition needs no carry
   */
  public static boolean carryFree(final Z a, final Z b) {
    return carries(a, b, true).isOne();
  }

  /**
   * Compare the prime product encoded by n to a bound without forming
   * prime powers that already exceed the bound.
   * @param n nonnegative integer
   * @param bound comparison bound
   * @return true if the encoded product is at most the bound
   */
  public static boolean encodedAtMost(final Z n, final Z bound) {
    if (bound.signum() <= 0) {
      return false;
    }
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z remaining = bound;
    for (int k = digits.size() - 1; k >= 0; --k) {
      final Z e = digits.get(k);
      if (!e.isZero()) {
        if (e.compareTo(Z.valueOf(remaining.bitLength())) >= 0) {
          return false;
        }
        final Z power = p.pow(e);
        if (power.compareTo(remaining) > 0) {
          return false;
        }
        remaining = remaining.divide(power);
      }
      p = prime.nextPrime(p);
    }
    return true;
  }

  /**
   * Compare the primorial logarithm to a bound without constructing
   * primorial weights beyond that bound.
   * @param factors factorization of the positive input
   * @param bound comparison bound
   * @return true if the logarithm is at most the bound
   */
  public static boolean logAtMost(final FactorSequence factors, final Z bound) {
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z weight = Z.ONE;
    Z remaining = bound;
    for (final Z q : factors.toZArray()) {
      while (p.compareTo(q) < 0 && weight.compareTo(remaining) <= 0) {
        weight = weight.multiply(p);
        p = prime.nextPrime(p);
      }
      remaining = remaining.subtract(weight.multiply(factors.getExponent(q)));
      if (remaining.signum() < 0) {
        return false;
      }
    }
    return remaining.signum() >= 0;
  }

  /**
   * Find the distance to the nearest encoding on the specified side
   * of n whose prime product is relatively prime to n's derivative.
   * @param n nonnegative integer, at least 2 for an upward search
   * @param up search direction
   * @return distance, including zero when n itself qualifies
   */
  public static Z coprimeDistance(final Z n, final boolean up) {
    final Z derivative = Functions.ARD.z(n);
    if (derivative.isZero()) {
      return n; // Downward search: only the encoding of zero qualifies.
    }
    final FactorSequence forbidden = Jaguar.factor(derivative);
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    final List<Z> radices = new ArrayList<>();
    final Fast prime = new Fast();
    int last = -1;
    Z p = Z.TWO;
    for (int k = 0; k < digits.size(); ++k) {
      radices.add(p);
      if (!digits.get(digits.size() - 1 - k).isZero() && forbidden.getExponent(p) != 0) {
        last = k;
      }
      p = prime.nextPrime(p);
    }
    if (last < 0) {
      return Z.ZERO;
    }
    if (!up) {
      Z below = n.subtract(n.mod(Functions.PRIMORIAL_COUNT.z(last + 1)));
      Z weight = Z.ONE;
      for (int k = 0; k < last; ++k) {
        final Z q = radices.get(k);
        if (forbidden.getExponent(q) == 0) {
          below = below.add(weight.multiply(q.subtract(1)));
        }
        weight = weight.multiply(q);
      }
      return n.subtract(below);
    }
    for (int k = last + 1; ; ++k) {
      final Z q;
      if (k < radices.size()) {
        q = radices.get(k);
      } else {
        q = p;
        p = prime.nextPrime(p);
      }
      final Z d = k < digits.size() ? digits.get(digits.size() - 1 - k) : Z.ZERO;
      if (forbidden.getExponent(q) == 0 && d.add(1).compareTo(q) < 0) {
        final Z weight = Functions.PRIMORIAL_COUNT.z(k);
        return weight.subtract(n.mod(weight));
      }
    }
  }
}
