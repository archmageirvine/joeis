package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337059 E.g.f.: 1 / (2 + x^3/6 - exp(x)).
 * @author Georg Fischer
 */
public class A337059 extends EgfSequence {

  /** Construct the sequence. */
  public A337059() {
    super(0, "1/(2+x^3/6-exp(x))");
  }
}
