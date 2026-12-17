package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346398 Expansion of e.g.f. -log(1 - x) * exp(-3*x).
 *
 * E.g.f.: -log(1 - x) * exp(-3*x)
 * @author Georg Fischer
 */
public class A346398 extends EgfSequence {

  /** Construct the sequence. */
  public A346398() {
    super(0, "-(log((1-x))*exp((-(3*x))))");
  }
}
