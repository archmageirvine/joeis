package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012989 Expansion of e.g.f. cos(arctan(x) + arcsin(x)) = ((1-x^2)^(1/2) - x^2)/(1+x^2)^(1/2), even powers only.
 * @author Sean A. Irvine
 */
public class A012989 extends EgfSequence {

  /** Construct the sequence. */
  public A012989() {
    super(0, 2, "cos((atan(x)+asin(x)))");
  }
}
