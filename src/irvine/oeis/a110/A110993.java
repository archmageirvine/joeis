package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110993 Decimal expansion of Zeta(Zeta(10)).
 * @author Gregory Morse
 */
public class A110993 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110993() {
    super(1, ETA.cr(CrFunctions.ZETA.cr(10)));
  }
}
