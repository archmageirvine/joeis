package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346396 Expansion of e.g.f. -log(1 - x) * exp(4*x).
 *
 * E.g.f.: -log(1 - x) * exp(4*x)
 * @author Georg Fischer
 */
public class A346396 extends EgfSequence {

  /** Construct the sequence. */
  public A346396() {
    super(0, "-(log((1-x))*exp((4*x)))");
  }
}
