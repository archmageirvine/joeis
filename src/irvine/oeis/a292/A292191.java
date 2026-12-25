package irvine.oeis.a292;

import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A292191 Decimal expansion of zeta(zeta(2)).
 * @author Gregory Morse
 */
public class A292191 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A292191() {
    super(1, ETA.cr(CrFunctions.ZETA.cr(2)));
  }
}
