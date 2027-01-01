package irvine.oeis.a222;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A222466 Decimal expansion of the limit of the continued fraction 1/(1+2/(2+2/(3+2/(4+... in terms of Bessel functions.
 * @author Gregory Morse
 */
public class A222466 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A222466() {
    super(0, CrFunctions.BESSEL_I.cr(1, CR.SQRT2.multiply(2)).divide(CR.SQRT2.multiply(CrFunctions.BESSEL_I.cr(0, CR.SQRT2.multiply(2)))));
  }
}
