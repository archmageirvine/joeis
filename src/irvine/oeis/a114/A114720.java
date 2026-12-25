package irvine.oeis.a114;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A114720 Decimal expansion of -(Gamma(1/4)*zeta(1/2))/(8*Pi^(1/4)).
 * @author Gregory Morse
 */
public class A114720 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A114720() {
    super(0, CrFunctions.GAMMA.cr(CR.ONE.divide(4)).multiply(ETA.cr(CR.HALF)).negate()
      .divide(CR.PI.sqrt().sqrt().multiply(8)));
  }
}
