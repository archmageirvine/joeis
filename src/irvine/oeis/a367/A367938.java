package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367938 Expansion of e.g.f. exp(exp(3*x) - 1 - 2*x).
 * @author Georg Fischer
 */
public class A367938 extends EgfSequence {

  /** Construct the sequence. */
  public A367938() {
    super(0, "exp(((exp((3*x))-1)-(2*x)))");
  }
}
