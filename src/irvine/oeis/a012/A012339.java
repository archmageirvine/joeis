package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012339 Expansion of e.g.f.: sech(arcsin(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A012339 extends EgfSequence {

  /** Construct the sequence. */
  public A012339() {
    super(0, 2, "sech((asin(x)*sin(x)))");
  }
}
