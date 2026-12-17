package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367972 Expansion of e.g.f. exp(exp(2*x) - 1)/(1 - x).
 * @author Georg Fischer
 */
public class A367972 extends EgfSequence {

  /** Construct the sequence. */
  public A367972() {
    super(0, "exp((exp((2*x))-1))/(1-x)");
  }
}
