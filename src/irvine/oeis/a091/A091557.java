package irvine.oeis.a091;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A091557 Decimal expansion of zeta(Gamma) (negated).
 * @author Gregory Morse
 */
public class A091557 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A091557() {
    super(1, ETA.cr(CR.GAMMA).negate());
  }
}
