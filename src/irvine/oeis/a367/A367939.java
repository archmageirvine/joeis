package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367939 Expansion of e.g.f. exp(exp(4*x) - 1 - 2*x).
 * @author Georg Fischer
 */
public class A367939 extends EgfSequence {

  /** Construct the sequence. */
  public A367939() {
    super(0, "exp(((exp((4*x))-1)-(2*x)))");
  }
}
