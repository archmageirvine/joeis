package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336080 Decimal expansion of the ratio of segment areas for arclength 2 on the unit circle; see Comments.
 * @author Gregory Morse
 */
public class A336080 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A336080() {
    super(1, CR.PI.multiply(2).subtract(2).add(CR.TWO.sin()).divide(CR.TWO.subtract(CR.TWO.sin())));
  }
}
