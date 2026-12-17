package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367981 Expansion of e.g.f. exp(-x) / (2 - exp(4*x)).
 * @author Georg Fischer
 */
public class A367981 extends EgfSequence {

  /** Construct the sequence. */
  public A367981() {
    super(0, "exp((0-x))/(2-exp((4*x)))");
  }
}
