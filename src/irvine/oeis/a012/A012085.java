package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012085 Even coefficients in expansion of e.g.f. cos(x)/sqrt(cos(2*x)).
 * @author Sean A. Irvine
 */
public class A012085 extends EgfSequence {

  /** Construct the sequence. */
  public A012085() {
    super(0, 2, "cos(x)/sqrt(cos(2*x))");
  }
}
