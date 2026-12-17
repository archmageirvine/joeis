package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012294 Expansion of e.g.f.: sech(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012294 extends EgfSequence {

  /** Construct the sequence. */
  public A012294() {
    super(0, "sech((sin(x)*exp(x)))");
  }
}
