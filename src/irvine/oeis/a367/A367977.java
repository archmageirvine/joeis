package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367977 Expansion of e.g.f. exp(-x) / (2 - exp(2*x)).
 * @author Georg Fischer
 */
public class A367977 extends EgfSequence {

  /** Construct the sequence. */
  public A367977() {
    super(0, "exp((0-x))/(2-exp((2*x)))");
  }
}
