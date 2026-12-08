package irvine.oeis.transform;

import java.util.function.LongFunction;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Weighted, rational, and parity variants of the binomial transform.
 * @author Gregory Morse
 */
public final class BinomialTransformTerms {

  /** Operation to perform at the odd entries of a Pascal row. */
  public enum Parity { SUM, INVERSE, XOR }

  private BinomialTransformTerms() {
  }

  /**
   * Compute the n-th term of the transform with kernel binomial(n,k)*w^(n-k).
   * @param n term index, starting at zero
   * @param weight w
   * @param source coefficient function
   * @return the transformed term
   */
  public static Z weighted(final long n, final long weight, final LongFunction<Z> source) {
    if (weight == 0) {
      return source.apply(n);
    }
    Z total = Z.ZERO;
    Z coefficient = Z.ONE;
    for (long j = n; j >= 0; --j) {
      total = total.add(coefficient.multiply(source.apply(j)));
      if (j != 0) {
        coefficient = coefficient.multiply(j).multiply(weight).divide(n - j + 1);
      }
    }
    return total;
  }

  /**
   * Compute the forward or inverse transform of a rational sequence.
   * @param n term index, starting at zero
   * @param inverse invert the ordinary binomial transform
   * @param source coefficient function
   * @return the transformed term
   */
  public static Q rational(final long n, final boolean inverse, final LongFunction<Q> source) {
    Q total = Q.ZERO;
    Z coefficient = Z.ONE;
    for (long j = n; j >= 0; --j) {
      final Q term = source.apply(j).multiply(coefficient);
      total = inverse && ((n - j) & 1) != 0 ? total.subtract(term) : total.add(term);
      if (j != 0) {
        coefficient = coefficient.multiply(j).divide(n - j + 1);
      }
    }
    return total;
  }

  /**
   * Fold the nonzero entries of a binomial row modulo 2.
   * @param n term index, starting at zero
   * @param operation addition, signed addition, or exclusive-or
   * @param source coefficient function
   * @return the transformed term
   */
  public static Z parity(final long n, final Parity operation, final LongFunction<Z> source) {
    Z value = Z.ZERO;
    long k = n;
    while (true) {
      final Z term = source.apply(k);
      switch (operation) {
        case XOR:
          value = value.xor(term);
          break;
        case INVERSE:
          value = value.signedAdd((Long.bitCount(n ^ k) & 1) == 0, term);
          break;
        default:
          value = value.add(term);
          break;
      }
      if (k == 0) {
        return value;
      }
      // Lucas's theorem: the odd coefficients are exactly the submasks of n.
      k = (k - 1) & n;
    }
  }

  /**
   * Round a nonnegative computable real that is not a half-integer.
   * @param value value to round
   * @return its nearest integer
   */
  public static Z nearest(final CR value) {
    final CR shifted = value.add(CR.HALF);
    for (int bits = 16; ; bits = Math.multiplyExact(bits, 2)) {
      final Z a = shifted.getApprox(-bits);
      final Z low = a.subtract(1).shiftRight(bits);
      if (low.equals(a.add(1).shiftRight(bits))) {
        return low;
      }
    }
  }
}
