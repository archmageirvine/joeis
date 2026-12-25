package irvine.oeis.a110;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110985 Decimal expansion of Zeta(Phi).
 * @author Gregory Morse
 */
public class A110985 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110985() {
    super(1, ETA.cr(CR.PHI));
  }
}
