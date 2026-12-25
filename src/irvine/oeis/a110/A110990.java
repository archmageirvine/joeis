package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110990 Decimal expansion of Zeta(Zeta(7)).
 * @author Gregory Morse
 */
public class A110990 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110990() {
    super(3, ETA.cr(CrFunctions.ZETA.cr(7)));
  }
}
