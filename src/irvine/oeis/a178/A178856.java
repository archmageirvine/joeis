package irvine.oeis.a178;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A178856 Decimal expansion of zeta(3/2)^(2/3).
 * @author Gregory Morse
 */
public class A178856 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A178856() {
    super(1, ETA.cr(CR.THREE.divide(2)).pow(CR.TWO.divide(3)));
  }
}
