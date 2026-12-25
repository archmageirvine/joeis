package irvine.oeis.a110;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A110984 Decimal expansion of zeta(e).
 * @author Gregory Morse
 */
public class A110984 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A110984() {
    super(1, ETA.cr(CR.E));
  }
}
