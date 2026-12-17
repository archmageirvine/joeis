package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368294 Expansion of e.g.f. exp(-x) / (1 - x*exp(2*x)).
 * @author Georg Fischer
 */
public class A368294 extends EgfSequence {

  /** Construct the sequence. */
  public A368294() {
    super(0, "exp((0-x))/(1-(x*exp((2*x))))");
  }
}
