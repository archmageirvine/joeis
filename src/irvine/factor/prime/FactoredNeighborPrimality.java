package irvine.factor.prime;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Exact primality by a sufficiently large factored divisor of a neighboring integer.
 * @author Gregory Morse
 */
public final class FactoredNeighborPrimality {

  private static final Z SMALL_ODD_PRIME_PRODUCT = Z.valueOf(3234846615L); // 3*5*7*11*13*17*19*23*29

  private final Z mDivisor;
  private final List<Z> mPrimeFactors = new ArrayList<>();

  /**
   * Define the partially factored neighbor.
   * @param divisor known positive divisor of the neighbor
   * @param primes all distinct prime factors of the divisor
   */
  public FactoredNeighborPrimality(final Z divisor, final int... primes) {
    mDivisor = divisor;
    if (mDivisor.signum() <= 0) {
      throw new IllegalArgumentException("Expected a positive divisor");
    }
    Z remaining = divisor;
    for (final int factor : primes) {
      final Z p = Z.valueOf(factor);
      if (!p.isPrime() || mPrimeFactors.contains(p) || !remaining.mod(p).isZero()) {
        throw new IllegalArgumentException("Incorrect factorization");
      }
      do {
        remaining = remaining.divide(p);
      } while (remaining.mod(p).isZero());
      mPrimeFactors.add(p);
    }
    if (!remaining.isOne()) {
      throw new IllegalArgumentException("Incomplete factorization");
    }
  }

  /**
   * Return the known factored divisor.
   * @return the divisor
   */
  public Z divisor() {
    return mDivisor;
  }

  private boolean pocklington(final Z n, final Z order) {
    final List<Z> remaining = new ArrayList<>(mPrimeFactors);
    for (Z a = Z.TWO; !remaining.isEmpty(); a = a.add(1)) {
      if (!a.gcd(n).isOne()) {
        return false;
      }
      for (int j = remaining.size() - 1; j >= 0; --j) {
        final Z q = remaining.get(j);
        final Z partial = a.modPow(order.divide(q), n);
        if (!partial.modPow(q, n).isOne()) {
          return false;
        }
        final Z g = partial.subtract(1).gcd(n);
        if (g.isOne()) {
          remaining.remove(j);
        } else if (!g.equals(n)) {
          return false;
        }
      }
    }
    // For every prime p dividing n the certified orders imply mDivisor divides p-1.
    return true;
  }

  private static Z squareMinusTwo(final Z a, final Z modulus) {
    return a.square().subtract(2).mod(modulus);
  }

  // V(j) = u^j + u^(-j), where v = u + u^(-1). Work on the traces:
  // V(2*j) = V(j)^2-2, V(2*j+1) = V(j)*V(j+1)-v.
  private static Z tracePower(final Z v, final Z exponent, final Z modulus) {
    final int zeros = exponent.getLowestSetBit();
    Z lo = Z.TWO;
    Z hi = v;
    for (int bit = exponent.bitLength() - 1; bit >= zeros; --bit) {
      final Z mixed = lo.multiply(hi).subtract(v).mod(modulus);
      if (exponent.testBit(bit)) {
        hi = squareMinusTwo(hi, modulus);
        lo = mixed;
      } else {
        lo = squareMinusTwo(lo, modulus);
        hi = mixed;
      }
    }
    for (int bit = 0; bit < zeros; ++bit) {
      lo = squareMinusTwo(lo, modulus);
    }
    return lo;
  }

  private boolean quadratic(final Z n, final Z order) {
    Z d = Z.NEG_ONE;
    while (d.jacobi(n) != -1) {
      d = d.add(1);
    }
    final List<Z> remaining = new ArrayList<>(mPrimeFactors);
    for (Z t = Z.ONE; !remaining.isEmpty(); t = t.add(1)) {
      if (!t.gcd(n).isOne()) {
        return false;
      }
      final Z square = t.square();
      final Z denominator = square.subtract(d).mod(n);
      final Z g = denominator.gcd(n);
      if (g.equals(n)) {
        continue;
      }
      if (!g.isOne()) {
        return false;
      }
      // (t + sqrt(d))/(t - sqrt(d)) has norm 1. Its trace is twice
      // the constant coefficient. Over each prime residue algebra a
      // norm-one element with trace 2 is 1, since (u-1)^2=0.
      final Z inverse = denominator.modInverse(n);
      final Z trace = square.add(d).multiply2().multiply(inverse).mod(n);
      for (int j = remaining.size() - 1; j >= 0; --j) {
        final Z q = remaining.get(j);
        final Z partial = tracePower(trace, order.divide(q), n);
        if (!Z.TWO.equals(tracePower(partial, q, n))) {
          return false;
        }
        final Z factor = partial.subtract(2).gcd(n);
        if (factor.isOne()) {
          remaining.remove(j);
        } else if (!factor.equals(n)) {
          return false;
        }
      }
    }
    // Modulo each prime p dividing n, the norm-one group has order p-1 or
    // p+1 according as d splits or not. The witnesses imply mDivisor divides
    // that order, so p >= mDivisor-1, which exceeds sqrt(n) here.
    return true;
  }

  /**
   * Determine primality. A probable-prime test is only used to reject composites;
   * any candidate accepted as prime has an exact proof.
   * @param n candidate
   * @param plus true for a divisor of n-1, false for a divisor of n+1
   * @return true if n is prime
   */
  public boolean isPrime(final Z n, final boolean plus) {
    if (n.signum() <= 0) {
      return false;
    }
    // The existing exact test covers this entire range.
    if (n.bitLength() <= 61) {
      return n.isPrime();
    }
    if (n.isEven() || !n.gcd(SMALL_ODD_PRIME_PRODUCT).isOne() || !ZUtils.sprpTest(Z.TWO, n) || n.isSquare()) {
      return false;
    }
    final Z order = plus ? n.subtract(1) : n.add(1);
    final Z bound = plus ? mDivisor : mDivisor.subtract(1);
    if (bound.square().compareTo(n) > 0 && order.mod(mDivisor).isZero()) {
      return plus ? pocklington(n, order) : quadratic(n, order);
    }
    // When the known divisor is too small, use trial division rather
    // than treating a surviving probable prime as proved.
    final Z limit = n.sqrt();
    for (Z p = Z.THREE; p.compareTo(limit) <= 0; p = p.add(2)) {
      if (n.mod(p).isZero()) {
        return false;
      }
    }
    return true;
  }
}
