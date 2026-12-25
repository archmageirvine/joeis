package irvine.oeis.a090;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A090699 Decimal expansion of the Erdos-Szekeres constant zeta(3/2)/zeta(3).
 * @author Gregory Morse
 */
public class A090699 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A090699() {
    super(1, ETA.cr(CR.THREE.divide(2)).divide(CrFunctions.ZETA.cr(3)));
  }
}
