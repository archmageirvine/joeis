package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245854 Number of preferential arrangements of n labeled elements such that the minimum number of elements per rank equals 1.
 *
 * E.g.f.: 1/(2-exp(x))-1/(2-exp(x)+x)
 * @author Georg Fischer
 */
public class A245854 extends EgfSequence {

  /** Construct the sequence. */
  public A245854() {
    super(1, "(1/(2-exp(x)))-(1/((2-exp(x))+x))");
  }
}
