package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A247041 Decimal expansion of zeta(5/2).
 * @author Gregory Morse
 */
public class A247041 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A247041() {
    super(1, ETA.cr(CR.FIVE.divide(2)));
  }
}
