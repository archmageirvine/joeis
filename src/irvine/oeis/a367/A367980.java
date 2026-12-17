package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367980 Expansion of e.g.f. exp(-2*x) / (2 - exp(3*x)).
 * @author Georg Fischer
 */
public class A367980 extends EgfSequence {

  /** Construct the sequence. */
  public A367980() {
    super(0, "exp((0-(2*x)))/(2-exp((3*x)))");
  }
}
