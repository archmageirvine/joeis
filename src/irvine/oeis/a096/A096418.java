package irvine.oeis.a096;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A096418 Decimal expansion of Sum_{k &gt;= 1} sin(k)/k^2.
 * @author Gregory Morse
 */
public class A096418 extends DecimalExpansionSequence {

  /**
   * Clausen function of order 2, by integrating the arcsine series.
   * @param x angle in radians between 0 (exclusive) and 5 Pi/6
   * @return the Clausen sum
   */
  public static CR clausen(final CR x) {
    final CR y = x.divide(2).sin().multiply(2);
    final CR ratio = y.square().divide(4);
    final CR sum = new CR() {
      @Override
      protected Z approximate(final int precision) {
        // For ratio below 15/16, geometric decay bounds both truncation and rounding errors.
        final int work = Math.min(0, precision) - 16;
        final Z r = ratio.getApprox(work);
        Z term = Z.ONE.shiftLeft(-work);
        Z s = term;
        for (long k = 1; !term.isZero(); k += 2) {
          term = term.multiply(r).shiftRight(-work).multiply(k).divide(k + 1);
          s = s.add(term.divide((k + 2) * (k + 2)));
        }
        return scale(s, work - precision);
      }
    };
    return y.multiply(sum).subtract(x.multiply(y.log()));
  }

  /** Construct the sequence. */
  public A096418() {
    super(1, clausen(CR.ONE));
  }
}
