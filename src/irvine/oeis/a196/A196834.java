package irvine.oeis.a196;

import irvine.oeis.gf.EgfSequence;

/**
 * A196834 Row sums of Sheffer triangle A193685 (5-restricted Stirling2 numbers).
 * @author Georg Fischer
 */
public class A196834 extends EgfSequence {

  /** Construct the sequence. */
  public A196834() {
    super(0, "exp(exp(x)+5*x-1)");
  }
}
