package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346395 Expansion of e.g.f. -log(1 - x) * exp(3*x).
 *
 * E.g.f.: -log(1 - x) * exp(3*x)
 * @author Georg Fischer
 */
public class A346395 extends EgfSequence {

  /** Construct the sequence. */
  public A346395() {
    super(0, "-(log((1-x))*exp((3*x)))");
  }
}
