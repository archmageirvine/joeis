package irvine.math;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Divisor transforms of the normalized arithmetic derivative in primorial-base order.
 * The primorial digits give the prime exponents directly, without constructing
 * or factoring the integer that those exponents represent.
 * @author Gregory Morse
 */
public final class PrimorialDerivativeTransforms {

  /** The required transform of the normalized derivative. */
  public enum Operation {
    /** Convolution of the identity with the derivative, divided by the inherited divisor. */
    IDENTITY_CONVOLUTION,
    /** Convolution of the normalized derivative with the Mobius function. */
    MOBIUS_CONVOLUTION,
    /** Convolution of the normalized derivative with the Liouville function. */
    LIOUVILLE_CONVOLUTION,
    /** Dirichlet square of the normalized derivative. */
    SELF_CONVOLUTION,
    /** Gcd of normalized Pillai sum and normalized derivative. */
    PILLAI_DERIVATIVE_GCD,
    /** Gcd of normalized Pillai sum and normalized identity convolution. */
    PILLAI_CONVOLUTION_GCD,
    /** Gcd of normalized derivative and normalized identity convolution. */
    DERIVATIVE_CONVOLUTION_GCD
  }

  private static final class PrimePower {
    private final Z mPrime;
    private final Z mExponent;

    private PrimePower(final Z prime, final Z exponent) {
      mPrime = prime;
      mExponent = exponent;
    }
  }

  private PrimorialDerivativeTransforms() { }

  private static List<PrimePower> exponents(Z n) {
    final List<PrimePower> result = new ArrayList<>();
    for (int j = 1; !n.isZero(); ++j) {
      final Z p = Functions.PRIME.z(j);
      final Z[] qr = n.divideAndRemainder(p);
      if (!qr[1].isZero()) {
        result.add(new PrimePower(p, qr[1]));
      }
      n = qr[0];
    }
    return result;
  }

  private static Z others(final Z[] factors, final int i, final int j) {
    Z prod = Z.ONE;
    for (int k = 0; k < factors.length; ++k) {
      if (k != i && k != j) {
        prod = prod.multiply(factors[k]);
      }
    }
    return prod;
  }

  private static Z signedConvolution(final List<PrimePower> exponents, final boolean mobius) {
    final int size = exponents.size();
    final Z[] unmarked = new Z[size];
    for (int i = 0; i < size; ++i) {
      final PrimePower f = exponents.get(i);
      if (mobius) {
        unmarked[i] = f.mExponent.isOne() ? f.mPrime.subtract(1) : Z.ZERO;
      } else {
        unmarked[i] = f.mExponent.isOdd() ? f.mPrime.subtract(1) : Z.ONE;
      }
    }
    Z sum = Z.ZERO;
    for (int i = 0; i < size; ++i) {
      // Difference of the marked exponent for Mobius, alternating sum for Liouville.
      final Z marked = mobius ? Z.ONE : exponents.get(i).mExponent.add(1).divide2();
      sum = sum.add(marked.multiply(others(unmarked, i, i)));
    }
    return sum;
  }

  private static Z selfConvolution(final List<PrimePower> exponents) {
    final int size = exponents.size();
    final Z[] unmarked = new Z[size];
    final Z[] marked = new Z[size];
    final Z[] doublyMarked = new Z[size];
    for (int i = 0; i < size; ++i) {
      final PrimePower f = exponents.get(i);
      final Z p = f.mPrime;
      final Z e = f.mExponent;
      unmarked[i] = p.multiply2().add(p.square().multiply(e.subtract(1)));
      marked[i] = e.add(p.multiply(e).multiply(e.subtract(1)).divide2());
      doublyMarked[i] = e.multiply(e.square().subtract(1)).divide(6);
    }
    Z sum = Z.ZERO;
    for (int i = 0; i < size; ++i) {
      // Expand the two derivatives according to the prime marked in each factor.
      sum = sum.add(doublyMarked[i].multiply(others(unmarked, i, i)));
      for (int j = 0; j < i; ++j) {
        sum = sum.add(marked[i].multiply(marked[j]).multiply(others(unmarked, i, j)).multiply2());
      }
    }
    return sum;
  }

  /**
   * Evaluate a transform at the integer whose prime exponents are the digits of the given index.
   * @param n nonnegative index in primorial-base order
   * @param op transform
   * @return the transformed value
   */
  public static Z at(final Z n, final Operation op) {
    final List<PrimePower> powers = exponents(n);
    switch (op) {
      case MOBIUS_CONVOLUTION:
        return signedConvolution(powers, true);
      case LIOUVILLE_CONVOLUTION:
        return signedConvolution(powers, false);
      case SELF_CONVOLUTION:
        return selfConvolution(powers);
      default:
        break;
    }

    Z radical = Z.ONE;
    Z divisors = Z.ONE;
    Z pillai = Z.ONE;
    for (final PrimePower f : powers) {
      radical = radical.multiply(f.mPrime);
      divisors = divisors.multiply(f.mExponent.add(1));
      pillai = pillai.multiply(f.mPrime.multiply(f.mExponent.add(1)).subtract(f.mExponent));
    }
    Z derivative = Z.ZERO;
    for (final PrimePower f : powers) {
      derivative = derivative.add(radical.divide(f.mPrime).multiply(f.mExponent));
    }
    final Z convolution = derivative.multiply(divisors).divide2();
    switch (op) {
      case IDENTITY_CONVOLUTION:
        return convolution;
      case PILLAI_DERIVATIVE_GCD:
        return pillai.gcd(derivative);
      case PILLAI_CONVOLUTION_GCD:
        return pillai.gcd(convolution);
      case DERIVATIVE_CONVOLUTION_GCD:
        return derivative.gcd(convolution);
      default:
        throw new AssertionError(op);
    }
  }
}
