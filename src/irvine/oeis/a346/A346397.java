package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346397 Expansion of e.g.f. -log(1 - x) * exp(-2*x).
 *
 * E.g.f.: -log(1 - x) * exp(-2*x)
 * @author Georg Fischer
 */
public class A346397 extends EgfSequence {

  /** Construct the sequence. */
  public A346397() {
    super(0, "-(log((1-x))*exp((-(2*x))))");
  }
}
