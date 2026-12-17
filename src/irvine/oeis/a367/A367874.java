package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367874 Expansion of e.g.f. exp(x * (2 + exp(x))).
 * @author Georg Fischer
 */
public class A367874 extends EgfSequence {

  /** Construct the sequence. */
  public A367874() {
    super(0, "exp((x*((2*x^0)+exp(x))))");
  }
}
