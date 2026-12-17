package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012553 Expansion of e.g.f. sech(sinh(x)*tan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012553 extends EgfSequence {

  /** Construct the sequence. */
  public A012553() {
    super(0, 2, "sech((sinh(x)*tan(x)))");
  }
}
