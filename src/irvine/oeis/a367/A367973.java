package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367973 Expansion of e.g.f. exp(exp(x) - 1)/(1 - 2*x).
 * @author Georg Fischer
 */
public class A367973 extends EgfSequence {

  /** Construct the sequence. */
  public A367973() {
    super(0, "exp((exp(x)-1))/(1-(2*x))");
  }
}
