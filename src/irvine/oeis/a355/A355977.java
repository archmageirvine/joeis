package irvine.oeis.a355;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A355977 Decimal expansion of 2*zeta(3/2)^4/(3*sqrt(2*Pi)*zeta(3)).
 * @author Gregory Morse
 */
public class A355977 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A355977() {
    super(2, ETA.cr(CR.THREE.divide(2)).pow(4).multiply(2)
      .divide(CR.PI.multiply(2).sqrt().multiply(CrFunctions.ZETA.cr(3)).multiply(3)));
  }
}
