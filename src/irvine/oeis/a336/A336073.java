package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336073 Decimal expansion of the ratio of segment areas for arclength 1/3 on the unit circle; see Comments.
 * @author Gregory Morse
 */
public class A336073 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A336073() {
    super(4, CR.PI.multiply(2).divide(CR.ONE_THIRD.subtract(CR.ONE_THIRD.sin())).subtract(1));
  }
}
