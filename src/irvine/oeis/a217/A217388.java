package irvine.oeis.a217;

import irvine.oeis.gf.EgfSequence;

/**
 * A217388 Alternating sums of the ordered Bell numbers (number of preferential arrangements) A000670.
 *
 * E.g.f.: 1/(2-exp(x))-exp(-x)*log(1/(2-exp(x)))
 * @author Georg Fischer
 */
public class A217388 extends EgfSequence {

  /** Construct the sequence. */
  public A217388() {
    super(0, "(1/(2-exp(x)))-(exp((-x))*log((1/(2-exp(x)))))");
  }
}
