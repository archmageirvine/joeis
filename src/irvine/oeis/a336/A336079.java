package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336079 Decimal expansion of the ratio of segment areas for arclength 1 on the unit circle; see Comments.
 * @author Gregory Morse
 */
public class A336079 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A336079() {
    super(2, CR.PI.multiply(2).subtract(1).add(CR.ONE.sin()).divide(CR.ONE.subtract(CR.ONE.sin())));
  }
}
