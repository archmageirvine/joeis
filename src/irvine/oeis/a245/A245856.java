package irvine.oeis.a245;
// manually egfsi at 2021-12-02 10:07

import irvine.oeis.gf.EgfSequence;

/**
 * A245856 Number of preferential arrangements of n labeled elements such that the minimum number of elements per rank equals 3.
 * @author Georg Fischer
 */
public class A245856 extends EgfSequence {

  /** Construct the sequence. */
  public A245856() {
    super(3, "1/(2-exp(x)+x+x^2/2)-1/(2-exp(x)+x+x^2/2+x^3/6)");
  }
}
