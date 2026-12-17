package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367971 Expansion of e.g.f. exp(exp(-x) - 1)/(1 - x).
 * @author Georg Fischer
 */
public class A367971 extends EgfSequence {

  /** Construct the sequence. */
  public A367971() {
    super(0, "exp((exp((0-x))-1))/(1-x)");
  }
}
