package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110991 Decimal expansion of Zeta(Zeta(8)).
 * @author Gregory Morse
 */
public class A110991 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110991() {
    super(3, ETA.cr(CrFunctions.ZETA.cr(8)));
  }
}
