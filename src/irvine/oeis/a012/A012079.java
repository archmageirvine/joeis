package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012079 Even coefficients in expansion of e.g.f. cos(arcsin(tan(x))).
 * @author Sean A. Irvine
 */
public class A012079 extends EgfSequence {

  /** Construct the sequence. */
  public A012079() {
    super(0, 2, "cos(asin(tan(x)))");
  }
}
