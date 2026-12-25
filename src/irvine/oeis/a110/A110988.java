package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110988 Decimal expansion of Zeta(Zeta(5)).
 * @author Gregory Morse
 */
public class A110988 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110988() {
    super(2, ETA.cr(CrFunctions.ZETA.cr(5)));
  }
}
