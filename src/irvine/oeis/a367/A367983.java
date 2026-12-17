package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367983 Expansion of e.g.f. exp(-3*x) / (2 - exp(4*x)).
 * @author Georg Fischer
 */
public class A367983 extends EgfSequence {

  /** Construct the sequence. */
  public A367983() {
    super(0, "exp((0-(3*x)))/(2-exp((4*x)))");
  }
}
