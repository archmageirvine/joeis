package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012091 Even coefficients in expansion of e.g.f. cos(arcsin(arctan(x))).
 * @author Sean A. Irvine
 */
public class A012091 extends EgfSequence {

  /** Construct the sequence. */
  public A012091() {
    super(0, 2, "cos(asin(atan(x)))");
  }
}
