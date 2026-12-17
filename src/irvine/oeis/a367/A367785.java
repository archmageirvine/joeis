package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367785 Expansion of e.g.f. exp(exp(3*x) - x - 1).
 * @author Georg Fischer
 */
public class A367785 extends EgfSequence {

  /** Construct the sequence. */
  public A367785() {
    super(0, "exp(((exp((3*x))-x)-1))");
  }
}
