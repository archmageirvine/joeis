package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368442 Expansion of e.g.f. exp(-x) / (3 - 2*exp(2*x)).
 * @author Georg Fischer
 */
public class A368442 extends EgfSequence {

  /** Construct the sequence. */
  public A368442() {
    super(0, "exp((0-x))/(3-(2*exp((2*x))))");
  }
}
