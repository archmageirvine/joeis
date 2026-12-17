package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367786 Expansion of e.g.f. exp(exp(4*x) - x - 1).
 * @author Georg Fischer
 */
public class A367786 extends EgfSequence {

  /** Construct the sequence. */
  public A367786() {
    super(0, "exp(((exp((4*x))-x)-1))");
  }
}
