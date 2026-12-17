package irvine.oeis.a094;

import irvine.oeis.gf.EgfSequence;

/**
 * A094730 Number of connected ordered 3-element multiantichains on a labeled n-set.
 * @author Georg Fischer
 */
public class A094730 extends EgfSequence {

  /** Construct the sequence. */
  public A094730() {
    super(0, "exp(7*x)-6*exp(5*x)+3*exp(4*x)+17*exp(3*x)-30*exp(2*x)+21*exp(x)-6");
  }
}
