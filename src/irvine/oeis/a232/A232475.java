package irvine.oeis.a232;

import irvine.oeis.gf.EgfSequence;

/**
 * A232475 Number of preferential arrangements of n labeled elements when at least k=4 elements per rank are required.
 * @author Georg Fischer
 */
public class A232475 extends EgfSequence {

  /** Construct the sequence. */
  public A232475() {
    super(0, "1/(2+x-exp(x)+x^2/2+x^3/6)");
  }
}
