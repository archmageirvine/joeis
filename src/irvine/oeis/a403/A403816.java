package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403816 Decimal expansion of 1/(4*sqrt(e)).
 * @author Gregory Morse
 */
public class A403816 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403816() {
    super(0, CR.E.sqrt().multiply(4).inverse());
  }
}
