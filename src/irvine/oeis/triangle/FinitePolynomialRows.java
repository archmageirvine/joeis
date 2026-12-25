package irvine.oeis.triangle;

import java.util.Collections;
import java.util.function.IntFunction;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficient lists of finite integer polynomials.
 * @author Gregory Morse
 */
public class FinitePolynomialRows extends PolynomialNumeratorRows {

  /** Ring of integer polynomials. */
  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /**
   * Construct the sequence.
   * @param offset flat offset
   * @param start index of the first polynomial
   * @param polynomial row polynomial
   */
  protected FinitePolynomialRows(final int offset, final int start, final IntFunction<Polynomial<Z>> polynomial) {
    super(offset, start, n -> coefficients(polynomial.apply(n)));
  }

  private static Z[] coefficients(final Polynomial<Z> polynomial) {
    return polynomial.degree() < 0 ? new Z[] {Z.ZERO} : polynomial.toArray(new Z[0]);
  }

  /**
   * Raise a finite polynomial to the specified nonnegative power.
   * @param polynomial base
   * @param exponent power
   * @return the complete polynomial power
   */
  protected static Polynomial<Z> power(final Polynomial<Z> polynomial, final int exponent) {
    return RING.pow(polynomial, exponent, Math.multiplyExact(Math.max(0, polynomial.degree()), exponent));
  }

  /**
   * Return <code>1+x+...+x^(length-1)</code>.
   * @param length number of coefficients
   * @return geometric sum
   */
  protected static Polynomial<Z> geometric(final int length) {
    return RING.create(Collections.nCopies(length, Z.ONE));
  }

  /**
   * Sum polynomials over an inclusive integer range.
   * @param first lower limit
   * @param last upper limit
   * @param term summand
   * @return sum
   */
  protected static Polynomial<Z> sum(final int first, final int last, final IntFunction<Polynomial<Z>> term) {
    Polynomial<Z> result = RING.zero();
    for (int k = first; k <= last; ++k) {
      result = RING.add(result, term.apply(k));
    }
    return result;
  }

  /**
   * Multiply polynomials over an inclusive integer range.
   * @param first lower limit
   * @param last upper limit
   * @param factor factor at each index
   * @return product
   */
  protected static Polynomial<Z> product(final int first, final int last, final IntFunction<Polynomial<Z>> factor) {
    Polynomial<Z> result = RING.one();
    for (int k = first; k <= last; ++k) {
      result = RING.multiply(result, factor.apply(k));
    }
    return result;
  }
}
