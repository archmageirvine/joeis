package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245855 Number of preferential arrangements of n labeled elements such that the minimum number of elements per rank equals 2.
 * @author Georg Fischer
 */
public class A245855 extends EgfSequence {

  /** Construct the sequence. */
  public A245855() {
    super(2, "1/(2-exp(x)+x)-1/(2-exp(x)+x+x^2/2)");
  }
}
