package irvine.oeis.a212;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A212186 Decimal expansion of the integral over exp(x)/sqrt(1-x^2) dx between 0 and 1.
 * @author Gregory Morse
 */
public class A212186 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A212186() {
    super(1, CR.HALF_PI.multiply(CrFunctions.BESSEL_I0.cr(CR.ONE).add(CrFunctions.STRUVE_L.cr(0, CR.ONE))));
  }
}
