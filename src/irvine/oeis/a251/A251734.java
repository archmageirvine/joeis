package irvine.oeis.a251;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A251734 Decimal expansion of the absolute value of zeta(1/3).
 * @author Gregory Morse
 */
public class A251734 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A251734() {
    super(0, ETA.cr(CR.ONE_THIRD).abs());
  }
}
