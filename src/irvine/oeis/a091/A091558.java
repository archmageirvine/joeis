package irvine.oeis.a091;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A091558 Decimal expansion of zeta(Gamma^2).
 * @author Gregory Morse
 */
public class A091558 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A091558() {
    super(0, ETA.cr(CR.GAMMA.square()).abs());
  }
}
