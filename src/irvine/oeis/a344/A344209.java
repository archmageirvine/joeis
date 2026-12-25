package irvine.oeis.a344;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A344209 Decimal expansion of zeta(sqrt(2)).
 * @author Gregory Morse
 */
public class A344209 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A344209() {
    super(1, ETA.cr(CR.SQRT2));
  }
}
