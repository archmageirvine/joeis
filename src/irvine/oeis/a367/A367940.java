package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367940 Expansion of e.g.f. exp(exp(4*x) - 1 - 3*x).
 * @author Georg Fischer
 */
public class A367940 extends EgfSequence {

  /** Construct the sequence. */
  public A367940() {
    super(0, "exp(((exp((4*x))-1)-(3*x)))");
  }
}
