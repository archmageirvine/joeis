package irvine.oeis.a306;

import irvine.oeis.gf.EgfSequence;

/**
 * A306336 Expansion of e.g.f. sec(log(1 + x)) + tan(log(1 + x)).
 *
 * E.g.f.: sec(log(1 + x)) + tan(log(1 + x))
 * @author Georg Fischer
 */
public class A306336 extends EgfSequence {

  /** Construct the sequence. */
  public A306336() {
    super(0, "sec(log((1+x)))+tan(log((1+x)))");
  }
}
