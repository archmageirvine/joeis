package irvine.oeis.a336;

import irvine.oeis.gf.EgfSequence;

/**
 * A336950 E.g.f.: 1 / (1 - x * exp(2*x)).
 *
 * E.g.f.: 1 / (1 - x * exp(2*x))
 * @author Georg Fischer
 */
public class A336950 extends EgfSequence {

  /** Construct the sequence. */
  public A336950() {
    super(0, "1/(1-(x*exp((2*x))))");
  }
}
