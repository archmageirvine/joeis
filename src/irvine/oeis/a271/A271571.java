package irvine.oeis.a271;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271571 Decimal expansion of imaginary part of the first Riemann zeta zero modulo Pi.
 * @author Gregory Morse
 */
public class A271571 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271571() {
    super(1, new ZetaZero(1).mod(CR.PI));
  }
}
