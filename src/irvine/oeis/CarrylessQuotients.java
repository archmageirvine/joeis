package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;

/**
 * Search for congruent products in the integers and binary polynomials.
 * @author Gregory Morse
 */
public final class CarrylessQuotients {

  private CarrylessQuotients() {
  }

  private static long quotient(final long n, final long k, final boolean polynomialDivision) {
    if (polynomialDivision) {
      long rem = n * k;
      long q = 0;
      while (rem != 0) {
        final int shift = Long.numberOfLeadingZeros(k) - Long.numberOfLeadingZeros(rem);
        if (shift < 0) {
          return 0;
        }
        q |= 1L << shift;
        rem ^= k << shift;
      }
      return q;
    }
    long prod = 0;
    for (long b = k; b != 0; b &= b - 1) {
      prod ^= n << Long.numberOfTrailingZeros(b);
    }
    return prod % k == 0 ? prod / k : 0;
  }

  private static Z quotient(final Z n, final Z k, final boolean polynomialDivision) {
    if (n.bitLength() <= Long.SIZE - 1 - k.bitLength()) {
      return Z.valueOf(quotient(n.longValueExact(), k.longValueExact(), polynomialDivision));
    }
    final Z[] qr = polynomialDivision
      ? BinaryPolynomial.divideAndRemainder(n.multiply(k), k)
      : BinaryPolynomial.multiply(n, k).divideAndRemainder(k);
    return qr[1].isZero() ? qr[0] : Z.ZERO;
  }

  /**
   * Construct a row of exact carryless quotients.
   */
  public static final class Row {
    private final Z mN;
    private final int mStep;
    private final boolean mPolynomialDivision;
    private final List<Z[]> mTerms = new ArrayList<>();
    private Z mK = Z.ONE;

    /**
     * Construct a row of exact carryless quotients.
     */
    public Row(final Z n, final int step, final boolean polynomialDivision) {
      mN = n;
      mStep = step;
      mPolynomialDivision = polynomialDivision;
    }

    /**
     * Return the indexed carryless quotient or its multiplier.
     */
    public Z term(final int rank, final boolean returnQuotient) {
      // For d >= bitlength(n), k = 2^d+1 gives the same product in
      // the integers and binary polynomials, so every rank exists.
      while (mTerms.size() < rank) {
        final Z q = quotient(mN, mK, mPolynomialDivision);
        if (!q.isZero()) {
          mTerms.add(new Z[] {mK, q});
        }
        mK = mK.add(mStep);
      }
      return mTerms.get(rank - 1)[returnQuotient ? 1 : 0];
    }
  }

  /**
   * Return the indexed carryless quotient or its multiplier.
   */
  public static Z term(final Z n, final int rank, final int step, final boolean polynomialDivision, final boolean quotient) {
    return new Row(n, step, polynomialDivision).term(rank, quotient);
  }
}
