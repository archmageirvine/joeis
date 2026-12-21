package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A288055 Decimal expansion of m(3) = Sum_{n&gt;=0} 1/n!!!, the 3rd reciprocal multifactorial constant.
 * @author Gregory Morse
 */
public class A288055 extends DecimalExpansionSequence {

  /**
   * Construct the reciprocal multifactorial sum.
   * @param step multifactorial step
   */
  protected A288055(final int step) {
    super(1, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int guard = Integer.SIZE + 4;
        final Z unit = Z.ONE.shiftLeft(guard - precision);
        Z sum = unit;
        // In each residue class successive integer divisions give the
        // exact floors of the scaled reciprocals. After the first zero
        // the omitted tail in that class is less than two scaled units.
        for (int r = 1; r <= step; ++r) {
          Z term = unit;
          for (long j = r; !term.isZero(); j += step) {
            term = term.divide(j);
            sum = sum.add(term);
          }
        }
        return scale(sum, -guard);
      }
    });
  }

  /** Construct the sequence. */
  public A288055() {
    this(3);
  }
}
