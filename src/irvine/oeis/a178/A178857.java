package irvine.oeis.a178;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A178857 Decimal expansion of 4*Pi/(zeta(3/2)^(2/3)).
 * @author Gregory Morse
 */
public class A178857 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A178857() {
    super(1, CR.PI.multiply(4).divide(ETA.cr(CR.THREE.divide(2)).pow(CR.TWO.divide(3))));
  }
}
