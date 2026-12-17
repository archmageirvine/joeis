package irvine.oeis.a302;

import irvine.oeis.gf.EgfSequence;

/**
 * A302548 Expansion of e.g.f. -log(1 + log(1 - x))/(1 + log(1 - x)).
 *
 * E.g.f.: -log(1 + log(1 - x))/(1 + log(1 - x))
 * @author Georg Fischer
 */
public class A302548 extends EgfSequence {

  /** Construct the sequence. */
  public A302548() {
    super(0, "-(log((1+log((1-x))))/(1+log((1-x))))");
  }
}
