package irvine.oeis.a256;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A256593 Decimal expansion of 1/Pi*Integral_{0..Pi} x^2*log(2*cos(x/2))^2 dx, one of the log-cosine integrals related to zeta(4).
 * @author Gregory Morse
 */
public class A256593 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A256593() {
    super(1, CR.PI.pow(4).multiply(11).divide(180));
  }
}
