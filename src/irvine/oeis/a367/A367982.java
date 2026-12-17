package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367982 Expansion of e.g.f. exp(-2*x) / (2 - exp(4*x)).
 * @author Georg Fischer
 */
public class A367982 extends EgfSequence {

  /** Construct the sequence. */
  public A367982() {
    super(0, "exp((0-(2*x)))/(2-exp((4*x)))");
  }
}
