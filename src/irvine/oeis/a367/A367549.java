package irvine.oeis.a367;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A367549 Decimal expansion of 1 - DawsonF(1/2).
 * @author Gregory Morse
 */
public class A367549 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A367549() {
    super(0, CR.ONE.subtract(new A367563().getCR().multiply(CR.PI.sqrt()).divide(CR.ONE.divide(4).exp()).divide(2)));
  }
}
