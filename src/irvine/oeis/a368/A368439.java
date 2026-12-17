package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368439 Expansion of e.g.f. exp(x) / (4 - 3*exp(2*x)).
 * @author Georg Fischer
 */
public class A368439 extends EgfSequence {

  /** Construct the sequence. */
  public A368439() {
    super(0, "exp(x)/((4*x^0)-((3*x^0)*exp((2*x))))");
  }
}
