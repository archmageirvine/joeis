package irvine.oeis.a336;

import irvine.oeis.gf.EgfSequence;

/**
 * A336947 Expansion of e.g.f. 1 / (exp(-2*x) - x).
 *
 * E.g.f.: 1 / (exp(-2*x) - x)
 * @author Georg Fischer
 */
public class A336947 extends EgfSequence {

  /** Construct the sequence. */
  public A336947() {
    super(0, "1/(exp((-(2*x)))-x)");
  }
}
