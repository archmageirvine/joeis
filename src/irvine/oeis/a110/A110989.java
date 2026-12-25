package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110989 Decimal expansion of Zeta(Zeta(6)).
 * @author Gregory Morse
 */
public class A110989 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110989() {
    super(2, ETA.cr(CrFunctions.ZETA.cr(6)));
  }
}
