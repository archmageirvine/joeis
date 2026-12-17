package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367875 Expansion of e.g.f. exp(x * (3 + exp(x))).
 * @author Georg Fischer
 */
public class A367875 extends EgfSequence {

  /** Construct the sequence. */
  public A367875() {
    super(0, "exp((x*((3*x^0)+exp(x))))");
  }
}
