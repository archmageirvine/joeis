package irvine.oeis.a222;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A222471 Decimal expansion of the negative of the limit of the continued fraction 1/(1-2/(2-2/(3-2/(4-... in terms of Bessel functions.
 * @author Gregory Morse
 */
public class A222471 extends DecimalExpansionSequence {

  // Sum (-2)^k / (k! (k+m)!) for m = 0 or 1.
  private static CR series(final int m) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int guard = 8 + Integer.SIZE - Integer.numberOfLeadingZeros(Math.max(1, -precision));
        Z term = Z.ONE.shiftLeft(guard - precision);
        Z sum = term;
        for (long k = 1; !term.isZero(); ++k) {
          term = term.multiply(-2).divide(k * (k + m));
          sum = sum.add(term);
        }
        return sum.shiftRight(guard);
      }
    };
  }

  /** Construct the sequence. */
  public A222471() {
    super(1, series(1).negate().divide(series(0)));
  }
}
