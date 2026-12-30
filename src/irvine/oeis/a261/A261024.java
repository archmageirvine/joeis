package irvine.oeis.a261;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A261024 Decimal expansion of Cl_2(2*Pi/3), where Cl_2 is the Clausen function of order 2.
 * @author Gregory Morse
 */
public class A261024 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A261024() {
    // Cl_2(2 Pi/3) = 2 Cl_2(Pi/3)/3. In the arcsine series of A096418,
    // 2 sin(Pi/6) = 1, so the log vanishes and the ratio is exactly 1/4.
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int work = Math.min(0, precision) - 16;
        Z term = Z.ONE.shiftLeft(-work);
        Z sum = term;
        for (long k = 1; !term.isZero(); k += 2) {
          term = term.multiply(k).divide(4 * (k + 1));
          sum = sum.add(term.divide((k + 2) * (k + 2)));
        }
        return scale(sum.multiply2().divide(3), work - precision);
      }
    });
  }
}
