package irvine.oeis.a181;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A181171 Decimal expansion of the base x for which the double logarithm of 2 equals the natural log of 2, that is, log_x log_x 2 = log 2.
 * @author Gregory Morse
 */
public class A181171 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A181171() {
    super(1, LambertW.principal(CR.LOG2.square()).divide(CR.LOG2).exp());
  }
}
