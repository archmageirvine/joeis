package irvine.oeis.a323;

import irvine.oeis.gf.EgfSequence;

/**
 * A323296 Number of 3-uniform hypergraphs spanning n labeled vertices where no two edges have exactly one vertex in common.
 * @author Georg Fischer
 */
public class A323296 extends EgfSequence {

  /** Construct the sequence. */
  public A323296() {
    super(0, "exp(-x^2/2-x^3/3+5*x^4/24+x^2*exp(x)/2)");
  }
}
