package irvine.oeis.recur;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coordination sequence for a zeolite defined by a generating function.
 * See the paper "Algebraic Description of Coordination Sequences and
 * Exact Topological Densities for Zeolites".
 * @author Sean A. Irvine
 */
public class CoordinationSequence extends GeneratingFunctionSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static Polynomial<Z> buildDenominator(final int[] pl) {
    Polynomial<Z> den = RING.one();
    for (final int length : pl) {
      den = RING.multiply(den, RING.oneMinusXToTheN(length));
    }
    return den;
  }

  /**
   * Construct a new zeolite coordination sequence from the specification of its
   * generating function.
   * @param it the numerator (initial terms)
   * @param pl the denominator (period lengths)
   */
  public CoordinationSequence(final long[] it, final int[] pl) {
    super(Polynomial.create(it), buildDenominator(pl));
  }
}
