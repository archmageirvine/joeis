package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110986 Decimal expansion of Zeta(Zeta(3)).
 * @author Gregory Morse
 */
public class A110986 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110986() {
    super(1, ETA.cr(CrFunctions.ZETA.cr(3)));
  }
}
