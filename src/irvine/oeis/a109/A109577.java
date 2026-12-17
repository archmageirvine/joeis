package irvine.oeis.a109;

import irvine.oeis.gf.EgfSequence;

/**
 * A109577 Expansion of e.g.f. 2*x/(1-exp(-2*x)+2*exp(-x)).
 *
 * E.g.f.: 2*x/(1-exp(-2*x)+2*exp(-x))
 * @author Georg Fischer
 */
public class A109577 extends EgfSequence {

  /** Construct the sequence. */
  public A109577() {
    super(0, "(2*x)/((1-exp((-(2*x))))+(2*exp((-x))))");
  }
}
