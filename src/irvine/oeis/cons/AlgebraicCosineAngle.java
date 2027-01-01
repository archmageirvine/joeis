package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Decimal expansion of an angle whose cosine is algebraic.
 * @author Gregory Morse
 */
public class AlgebraicCosineAngle extends DecimalExpansionSequence {

  private static final int HALVINGS = 80;

  // Reduce the argument so that high-precision cosine needs fewer Taylor terms.
  private static final UnaryCrFunction ACOS = new UnaryCrFunction() {
    @Override
    public CR execute(final CR x) {
      CR c = x.shiftRight(HALVINGS).cos();
      for (int k = 0; k < HALVINGS; ++k) {
        c = c.square().shiftLeft(1).subtract(CR.ONE);
      }
      return c;
    }
  }.inverseMonotone(CR.ZERO, CR.PI);

  /**
   * Construct the angle in radians.
   * @param offset first index
   * @param cosine cosine of the angle
   */
  protected AlgebraicCosineAngle(final int offset, final CR cosine) {
    super(offset, ACOS.execute(cosine));
  }

  /**
   * The polynomial must be monotone with a single zero in the specified interval.
   * @param offset first index
   * @param poly polynomial for the cosine
   * @param lo dyadic lower bound
   * @param hi dyadic upper bound
   */
  protected AlgebraicCosineAngle(final int offset, final Polynomial<Z> poly, final double lo, final double hi) {
    this(offset, new ZPolynomialFunction(poly).inverseMonotone(CR.valueOf(lo), CR.valueOf(hi)).execute(CR.ZERO));
  }
}
