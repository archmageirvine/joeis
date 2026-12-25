package irvine.oeis.a091;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A091559 Decimal expansion of zeta(1/(1-Gamma)).
 * @author Gregory Morse
 */
public class A091559 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A091559() {
    super(1, ETA.cr(CR.ONE.subtract(CR.GAMMA).inverse()));
  }
}
