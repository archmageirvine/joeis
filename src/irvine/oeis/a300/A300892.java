package irvine.oeis.a300;

import irvine.math.cr.CR;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A300892 Decimal expansion of log(zeta(Pi)).
 * @author Gregory Morse
 */
public class A300892 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A300892() {
    super(0, ETA.cr(CR.PI).log());
  }
}
