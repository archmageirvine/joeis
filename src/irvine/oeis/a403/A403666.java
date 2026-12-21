package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403666 Decimal expansion of 256/(27*Pi^2).
 * @author Gregory Morse
 */
public class A403666 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403666() {
    super(0, CR.valueOf(256).divide(CR.PI.square().multiply(27)));
  }
}
