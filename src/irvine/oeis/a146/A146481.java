package irvine.oeis.a146;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A146481 Decimal expansion of Product_{n&gt;=2} (1 - 1/(n*(n-1))).
 * @author Gregory Morse
 */
public class A146481 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A146481() {
    super(0, CR.PI.multiply(CR.FIVE.sqrt()).divide(2).cos().negate().divide(CR.PI));
  }
}
