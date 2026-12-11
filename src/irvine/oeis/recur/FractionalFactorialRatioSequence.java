package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Balanced factorial ratios with a common fractional index.
 * @author Gregory Morse
 */
public class FractionalFactorialRatioSequence extends LambdaSequence {

  /**
   * Construct the ratio of products of (u*n/scale)! for the two slope lists.
   * @param scale common denominator of the fractional arguments
   * @param top numerator slopes
   * @param bottom denominator slopes
   */
  protected FractionalFactorialRatioSequence(final int scale, final long[] top, final long[] bottom) {
    super(0, n -> ratio(n, scale, top, bottom));
  }

  /**
   * Compute the exact balanced ratio when nonzero slope residues match.
   * @param n nonnegative index
   * @param scale positive common denominator
   * @param top numerator slopes
   * @param bottom denominator slopes
   * @return the integer factorial ratio
   */
  public static Z ratio(final long n, final int scale, final long[] top, final long[] bottom) {
    if (n < 0 || scale <= 0 || Arrays.stream(top).anyMatch(s -> s < 0)
      || Arrays.stream(bottom).anyMatch(s -> s < 0) || Arrays.stream(top).sum() != Arrays.stream(bottom).sum()) {
      throw new IllegalArgumentException("Expected a balanced factorial ratio");
    }
    Z numerator = Z.ONE;
    Z denominator = Z.ONE;
    // Match slopes with equal residues, padding residue zero with 0! = 1.
    // The Gamma identities leave equal numbers of scale factors upstairs and downstairs.
    for (int r = 0; r < scale; ++r) {
      final int residue = r;
      final long[] u = Arrays.stream(top).filter(s -> s % scale == residue).sorted().toArray();
      final long[] v = Arrays.stream(bottom).filter(s -> s % scale == residue).sorted().toArray();
      if (r != 0 && u.length != v.length) {
        throw new IllegalArgumentException("Unmatched fractional factorial");
      }
      final int length = Math.max(u.length, v.length);
      for (int j = 0; j < length; ++j) {
        final long a = j < u.length ? Math.multiplyExact(u[j], n) : 0;
        final long b = j < v.length ? Math.multiplyExact(v[j], n) : 0;
        if (a > b) {
          for (long x = b; x < a;) {
            x += scale;
            numerator = numerator.multiply(x);
          }
        } else {
          for (long x = a; x < b;) {
            x += scale;
            denominator = denominator.multiply(x);
          }
        }
      }
    }
    final Z[] result = numerator.divideAndRemainder(denominator);
    if (!result[1].isZero()) {
      throw new ArithmeticException("Nonintegral factorial ratio");
    }
    return result[0];
  }
}
