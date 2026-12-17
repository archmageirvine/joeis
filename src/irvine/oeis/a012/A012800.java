package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012800 Expansion of e.g.f. sech(sec(x)*tan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012800 extends EgfSequence {

  /** Construct the sequence. */
  public A012800() {
    super(0, 2, "sech((sec(x)*tan(x)))");
  }
}
