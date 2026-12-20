package irvine.oeis.a038;

import irvine.oeis.gf.EgfSequence;

/**
 * A038035 Number of labeled dyslexic planted planar trees with n+1 nodes.
 * @author Sean A. Irvine
 */
public class A038035 extends EgfSequence {

  /** Construct the sequence. */
  public A038035() {
    super(1, "reversion((2*x-2*x^2)/(2-x^2))");
  }
}
