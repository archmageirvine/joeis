package irvine.oeis.a110;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110992 Decimal expansion of Zeta(Zeta(9)).
 * @author Gregory Morse
 */
public class A110992 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110992() {
    super(3, ETA.cr(CrFunctions.ZETA.cr(9)));
  }
}
