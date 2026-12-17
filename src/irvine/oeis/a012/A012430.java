package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012430 Expansion of e.g.f. sec(arctan(x)*sin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012430 extends EgfSequence {

  /** Construct the sequence. */
  public A012430() {
    super(0, 2, "sec((atan(x)*sin(x)))");
  }
}
