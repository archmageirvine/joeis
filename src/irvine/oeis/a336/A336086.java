package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336086 Decimal expansion of the arclength on the unit circle such that the corresponding chord separates the interior into segments having 1/2 = ratio of segment areas; see Comments.
 * @author Gregory Morse
 */
public class A336086 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A336086() {
    super(1, CR.PI.multiply(2).subtract(new A336082().getCR()));
  }
}
