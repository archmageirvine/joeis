package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336074 Decimal expansion of the ratio of segment areas for arclength Pi/6 on the unit circle; see Comments.
 * @author Gregory Morse
 */
public class A336074 extends DecimalExpansionSequence {

  protected A336074(final int offset, final CR s) {
    super(offset, CR.PI.multiply(2).divide(s.subtract(s.sin())).subtract(1));
  }

  /** Construct the sequence. */
  public A336074() {
    this(3, CR.PI.divide(6));
  }
}
