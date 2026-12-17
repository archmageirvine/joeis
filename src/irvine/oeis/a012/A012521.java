package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012521 E.g.f.: arctanh(sinh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012521 extends EgfSequence {

  /** Construct the sequence. */
  public A012521() {
    super(0, "atanh((sinh(x)*exp(x)))");
  }
}
