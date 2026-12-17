package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012097 Even coefficients in expansion of e.g.f. sec(arcsin(arctan(x))).
 * @author Sean A. Irvine
 */
public class A012097 extends EgfSequence {

  /** Construct the sequence. */
  public A012097() {
    super(0, 2, "sec(asin(atan(x)))");
  }
}
